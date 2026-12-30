package com.shop.hospital.service;

import com.shop.hospital.dto.DoctorRequest;
import com.shop.hospital.dto.DoctorResponse;
import com.shop.hospital.entity.Doctor;
import com.shop.hospital.entity.Role;
import com.shop.hospital.entity.User;
import com.shop.hospital.exception.ConflictException;
import com.shop.hospital.repository.DoctorRepository;
import com.shop.hospital.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctors;
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public DoctorService(DoctorRepository doctors, UserRepository users, PasswordEncoder encoder) {
        this.doctors = doctors;
        this.users = users;
        this.encoder = encoder;
    }

    @Transactional
    public DoctorResponse create(DoctorRequest req) {
        String email = req.email().trim().toLowerCase();
        if (users.existsByEmail(email)) {
            throw new ConflictException("Email is already registered");
        }
        User u = new User();
        u.setFullName(req.name().trim());
        u.setEmail(email);
        u.setPassword(encoder.encode(req.password()));
        u.setRole(Role.DOCTOR);
        u = users.save(u);

        Doctor d = new Doctor();
        d.setName(req.name().trim());
        d.setSpecialization(req.specialization().trim());
        d.setConsultationFee(req.consultationFee());
        d.setActive(req.active() == null || req.active());
        d.setUser(u);
        return DoctorResponse.from(doctors.save(d));
    }

    /** ADMIN sees every doctor; everyone else sees only active doctors. */
    @Transactional(readOnly = true)
    public List<DoctorResponse> findAll(boolean isAdmin) {
        List<Doctor> list = isAdmin ? doctors.findAll() : doctors.findByActiveTrue();
        return list.stream().map(DoctorResponse::from).toList();
    }
}
