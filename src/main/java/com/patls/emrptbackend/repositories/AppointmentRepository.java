package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.Appointment;
import com.patls.emrptbackend.entities.Appointment.Status;
import com.patls.emrptbackend.entities.Appointment.AppointmentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
    Page<Appointment> findByEmployee_Id(UUID employeeId, Pageable pageable);
    Page<Appointment> findByPatientId(UUID patientId, Pageable pageable);
    Page<Appointment> findByStatus(Status status, Pageable pageable);
    Page<Appointment> findByAppointmentType(AppointmentType type, Pageable pageable);
}
