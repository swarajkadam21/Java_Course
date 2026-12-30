package com.shop.hospital.controller;

import com.shop.hospital.dto.AppointmentRequest;
import com.shop.hospital.dto.AppointmentResponse;
import com.shop.hospital.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AppointmentResponse> book(@Valid @RequestBody AppointmentRequest req,
                                                    @AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.book(req, principal.getUsername()));
    }

    @GetMapping("/my")
    public ResponseEntity<List<AppointmentResponse>> mine(@AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok(service.myAppointments(principal.getUsername()));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<AppointmentResponse> cancel(@PathVariable Long id,
                                                      @AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok(service.cancel(id, principal.getUsername()));
    }

    @GetMapping("/doctor/my")
    public ResponseEntity<List<AppointmentResponse>> doctorSchedule(@AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok(service.doctorAppointments(principal.getUsername()));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<AppointmentResponse> complete(@PathVariable Long id,
                                                        @AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok(service.complete(id, principal.getUsername()));
    }
}
