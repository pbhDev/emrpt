package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.AppointmentDto;
import com.patls.emrptbackend.entities.Appointment.AppointmentType;
import com.patls.emrptbackend.entities.Appointment.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface AppointmentService {
    AppointmentDto createAppointment(AppointmentDto appointmentDto);
    AppointmentDto updateAppointment(UUID id, AppointmentDto appointmentDto);
    void deleteAppointment(UUID id);
    AppointmentDto getAppointmentById(UUID id);
    Page<AppointmentDto> getAllAppointments(Pageable pageable);
    Page<AppointmentDto> getByEmployee(UUID employeeId, Pageable pageable);
    Page<AppointmentDto> getByPatient(UUID patientId, Pageable pageable);
    Page<AppointmentDto> getByStatus(Status status, Pageable pageable);
    Page<AppointmentDto> getByType(AppointmentType type, Pageable pageable);
}

