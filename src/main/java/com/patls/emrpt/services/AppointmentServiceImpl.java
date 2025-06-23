package com.patls.emrpt.services;

import com.patls.emrpt.dto.AppointmentDto;
import com.patls.emrpt.entities.Appointment;
import com.patls.emrpt.entities.Appointment.AppointmentType;
import com.patls.emrpt.entities.Appointment.Status;
import com.patls.emrpt.mappers.AppointmentMapper;
import com.patls.emrpt.repositories.AppointmentRepository;
import com.patls.emrpt.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;

    @Override
    public AppointmentDto createAppointment(AppointmentDto dto) {
        Appointment appt = appointmentMapper.toEntity(dto);
        Appointment saved = appointmentRepository.save(appt);
        return appointmentMapper.toDto(saved);
    }

    @Override
    public AppointmentDto updateAppointment(UUID id, AppointmentDto dto) {
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found: " + id));
        Appointment toUpdate = appointmentMapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        Appointment updated = appointmentRepository.save(toUpdate);
        return appointmentMapper.toDto(updated);
    }

    @Override
    public void deleteAppointment(UUID id) {
        appointmentRepository.deleteById(id);
    }

    @Override
    public AppointmentDto getAppointmentById(UUID id) {
        Appointment appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found: " + id));
        return appointmentMapper.toDto(appt);
    }

    @Override
    public Page<AppointmentDto> getAllAppointments(Pageable pageable) {
        return appointmentRepository.findAll(pageable).map(appointmentMapper::toDto);
    }

    @Override
    public Page<AppointmentDto> getByEmployee(UUID employeeId, Pageable pageable) {
        return appointmentRepository.findByEmployee_Id(employeeId, pageable)
                .map(appointmentMapper::toDto);
    }

    @Override
    public Page<AppointmentDto> getByPatient(UUID patientId, Pageable pageable) {
        return appointmentRepository.findByPatientId(patientId, pageable)
                .map(appointmentMapper::toDto);
    }

    @Override
    public Page<AppointmentDto> getByStatus(Status status, Pageable pageable) {
        return appointmentRepository.findByStatus(status, pageable)
                .map(appointmentMapper::toDto);
    }

    @Override
    public Page<AppointmentDto> getByType(AppointmentType type, Pageable pageable) {
        return appointmentRepository.findByAppointmentType(type, pageable)
                .map(appointmentMapper::toDto);
    }
}

