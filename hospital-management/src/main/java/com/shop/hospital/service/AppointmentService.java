package com.shop.hospital.service;

import com.shop.hospital.dto.AppointmentRequest;
import com.shop.hospital.dto.AppointmentResponse;
import com.shop.hospital.entity.Appointment;
import com.shop.hospital.entity.AppointmentStatus;
import com.shop.hospital.entity.Doctor;
import com.shop.hospital.entity.User;
import com.shop.hospital.exception.BadRequestException;
import com.shop.hospital.exception.ConflictException;
import com.shop.hospital.exception.ResourceNotFoundException;
import com.shop.hospital.repository.AppointmentRepository;
import com.shop.hospital.repository.DoctorRepository;
import com.shop.hospital.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointments;
    private final DoctorRepository doctors;
    private final UserRepository users;

    public AppointmentService(AppointmentRepository appointments, DoctorRepository doctors, UserRepository users) {
        this.appointments = appointments;
        this.doctors = doctors;
        this.users = users;
    }

    @Transactional
    public AppointmentResponse book(AppointmentRequest req, String email) {
        User patient = currentUser(email);
        // lock the doctor row so the slot check + insert is atomic
        Doctor doctor = doctors.findByIdForUpdate(req.doctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id " + req.doctorId()));

        if (!doctor.isActive()) {
            throw new BadRequestException("Doctor is not active");
        }
        if (!req.appointmentDateTime().isAfter(LocalDateTime.now())) {
            throw new BadRequestException("Appointment date/time must be in the future");
        }
        if (appointments.existsByDoctorIdAndAppointmentDateTimeAndStatus(
                doctor.getId(), req.appointmentDateTime(), AppointmentStatus.BOOKED)) {
            throw new ConflictException("Doctor is already booked for this date/time");
        }

        Appointment a = new Appointment();
        a.setPatient(patient);
        a.setDoctor(doctor);
        a.setAppointmentDateTime(req.appointmentDateTime());
        a.setReason(req.reason().trim());
        a.setStatus(AppointmentStatus.BOOKED);
        return AppointmentResponse.from(appointments.save(a));
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> myAppointments(String email) {
        User patient = currentUser(email);
        return appointments.findByPatientIdOrderByAppointmentDateTimeDesc(patient.getId())
                .stream().map(AppointmentResponse::from).toList();
    }

    @Transactional
    public AppointmentResponse cancel(Long id, String email) {
        Appointment a = find(id);
        if (!a.getPatient().getEmail().equals(email)) {
            throw new AccessDeniedException("You can only cancel your own appointments");
        }
        if (a.getStatus() != AppointmentStatus.BOOKED) {
            throw new ConflictException("Only a BOOKED appointment can be cancelled (current status: " + a.getStatus() + ")");
        }
        a.setStatus(AppointmentStatus.CANCELLED);
        return AppointmentResponse.from(a);
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> doctorAppointments(String email) {
        Doctor doctor = currentDoctor(email);
        return appointments.findByDoctorIdOrderByAppointmentDateTimeAsc(doctor.getId())
                .stream().map(AppointmentResponse::from).toList();
    }

    @Transactional
    public AppointmentResponse complete(Long id, String email) {
        Appointment a = find(id);
        if (!a.getDoctor().getUser().getEmail().equals(email)) {
            throw new AccessDeniedException("You can only complete appointments assigned to you");
        }
        if (a.getStatus() != AppointmentStatus.BOOKED) {
            throw new ConflictException("Only a BOOKED appointment can be completed (current status: " + a.getStatus() + ")");
        }
        a.setStatus(AppointmentStatus.COMPLETED);
        return AppointmentResponse.from(a);
    }

    private Appointment find(Long id) {
        return appointments.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id " + id));
    }

    private User currentUser(String email) {
        return users.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private Doctor currentDoctor(String email) {
        return doctors.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor profile not found"));
    }
}
