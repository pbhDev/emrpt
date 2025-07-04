package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.AppointmentDto;
import com.patls.emrptbackend.entities.Appointment.AppointmentType;
import com.patls.emrptbackend.entities.Appointment.Status;
import com.patls.emrptbackend.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentDto> createAppointment(@RequestBody AppointmentDto dto) {
        return ResponseEntity.ok(appointmentService.createAppointment(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable UUID id) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<AppointmentDto> updateAppointment(
            @PathVariable UUID id,
            @RequestBody AppointmentDto dto
    ) {
        return ResponseEntity.ok(appointmentService.updateAppointment(id, dto));
    }
    // only admins can delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAppointment(@PathVariable UUID id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<AppointmentDto>> listAppointments(Pageable pageable) {
        return ResponseEntity.ok(appointmentService.getAllAppointments(pageable));
    }

    @GetMapping("/employee/{employeeId}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<AppointmentDto>> listByEmployee(
            @PathVariable UUID employeeId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByEmployee(employeeId, pageable));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<AppointmentDto>> listByPatient(
            @PathVariable UUID patientId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByPatient(patientId, pageable));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Page<AppointmentDto>> listByStatus(
            @PathVariable Status status,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByStatus(status, pageable));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<AppointmentDto>> listByType(
            @PathVariable AppointmentType type,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByType(type, pageable));
    }
}

