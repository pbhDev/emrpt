package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.AppointmentDto;
import com.patls.emrpt.entities.Appointment.AppointmentType;
import com.patls.emrpt.entities.Appointment.Status;
import com.patls.emrpt.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable UUID id) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentDto> updateAppointment(
            @PathVariable UUID id,
            @RequestBody AppointmentDto dto
    ) {
        return ResponseEntity.ok(appointmentService.updateAppointment(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable UUID id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<AppointmentDto>> listAppointments(Pageable pageable) {
        return ResponseEntity.ok(appointmentService.getAllAppointments(pageable));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Page<AppointmentDto>> listByEmployee(
            @PathVariable UUID employeeId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByEmployee(employeeId, pageable));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<AppointmentDto>> listByPatient(
            @PathVariable UUID patientId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByPatient(patientId, pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<AppointmentDto>> listByStatus(
            @PathVariable Status status,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByStatus(status, pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<AppointmentDto>> listByType(
            @PathVariable AppointmentType type,
            Pageable pageable
    ) {
        return ResponseEntity.ok(appointmentService.getByType(type, pageable));
    }
}

