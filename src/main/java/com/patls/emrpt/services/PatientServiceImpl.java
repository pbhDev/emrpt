package com.patls.emrpt.services;

import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Patient;
import com.patls.emrpt.entities.Patient.Status;
import com.patls.emrpt.mappers.PatientMapper;
import com.patls.emrpt.repositories.PatientRepository;
import com.patls.emrpt.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public PatientDto createPatient(PatientDto dto) {
        Patient patient = patientMapper.toEntity(dto);
        Patient saved = patientRepository.save(patient);
        return patientMapper.toDto(saved);
    }

    @Override
    public PatientDto updatePatient(UUID id, PatientDto dto) {
        Patient existing = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + id));
        Patient toUpdate = patientMapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        Patient updated = patientRepository.save(toUpdate);
        return patientMapper.toDto(updated);
    }

    @Override
    public void deletePatient(UUID id) {
        patientRepository.deleteById(id);
    }

    @Override
    public PatientDto getPatientById(UUID id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + id));
        return patientMapper.toDto(patient);
    }

    @Override
    public Page<PatientDto> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable)
                .map(patientMapper::toDto);
    }

    @Override
    public Page<PatientDto> getPatientsByStatus(Status status, Pageable pageable) {
        return patientRepository.findByStatus(status, pageable)
                .map(patientMapper::toDto);
    }

    @Override
    public Page<PatientDto> getPatientsByCity(String city, Pageable pageable) {
        return patientRepository.findByCity(city, pageable)
                .map(patientMapper::toDto);
    }
}

