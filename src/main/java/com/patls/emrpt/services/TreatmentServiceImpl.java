package com.patls.emrpt.services;

import com.patls.emrpt.dto.TreatmentDto;
import com.patls.emrpt.entities.Treatment;
import com.patls.emrpt.entities.Treatment.Status;
import com.patls.emrpt.entities.Treatment.TreatmentType;
import com.patls.emrpt.mappers.TreatmentMapper;
import com.patls.emrpt.repositories.TreatmentRepository;
import com.patls.emrpt.services.TreatmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TreatmentServiceImpl implements TreatmentService {

    private final TreatmentRepository repo;
    private final TreatmentMapper mapper;

    @Override
    public TreatmentDto createTreatment(TreatmentDto dto) {
        Treatment t = mapper.toEntity(dto);
        Treatment saved = repo.save(t);
        return mapper.toDto(saved);
    }

    @Override
    public TreatmentDto updateTreatment(UUID id, TreatmentDto dto) {
        Treatment existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Treatment not found: " + id));
        Treatment toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        Treatment updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteTreatment(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public TreatmentDto getTreatmentById(UUID id) {
        Treatment t = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Treatment not found: " + id));
        return mapper.toDto(t);
    }

    @Override
    public Page<TreatmentDto> getAllTreatments(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<TreatmentDto> getByPatient(UUID patientId, Pageable pageable) {
        return repo.findByPatientId(patientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<TreatmentDto> getByEmployee(UUID employeeId, Pageable pageable) {
        return repo.findByEmployee_Id(employeeId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<TreatmentDto> getByCase(UUID caseId, Pageable pageable) {
        return repo.findByCaseId(caseId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<TreatmentDto> getByAppointment(UUID appointmentId, Pageable pageable) {
        return repo.findByAppointmentId(appointmentId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<TreatmentDto> getByStatus(Status status, Pageable pageable) {
        return repo.findByStatus(status, pageable).map(mapper::toDto);
    }

    @Override
    public Page<TreatmentDto> getByType(TreatmentType type, Pageable pageable) {
        return repo.findByTreatmentType(type, pageable).map(mapper::toDto);
    }
}

