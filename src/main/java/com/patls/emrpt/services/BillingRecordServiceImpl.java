package com.patls.emrpt.services;


import com.patls.emrpt.dto.BillingRecordDto;
import com.patls.emrpt.entities.BillingRecord;
import com.patls.emrpt.entities.BillingRecord.Status;
import com.patls.emrpt.entities.CptCode.CptCodeEnum;
import com.patls.emrpt.mappers.BillingRecordMapper;
import com.patls.emrpt.repositories.BillingRecordRepository;
import com.patls.emrpt.services.BillingRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BillingRecordServiceImpl implements BillingRecordService {

    private final BillingRecordRepository repo;
    private final BillingRecordMapper mapper;

    @Override
    public BillingRecordDto createBillingRecord(BillingRecordDto dto) {
        BillingRecord br = mapper.toEntity(dto);
        BillingRecord saved = repo.save(br);
        return mapper.toDto(saved);
    }

    @Override
    public BillingRecordDto updateBillingRecord(UUID id, BillingRecordDto dto) {
        BillingRecord existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("BillingRecord not found: " + id));
        BillingRecord toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        BillingRecord updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteBillingRecord(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public BillingRecordDto getBillingRecordById(UUID id) {
        BillingRecord br = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("BillingRecord not found: " + id));
        return mapper.toDto(br);
    }

    @Override
    public Page<BillingRecordDto> getAllBillingRecords(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<BillingRecordDto> getByPatient(UUID patientId, Pageable pageable) {
        return repo.findByPatientId(patientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<BillingRecordDto> getByTreatment(UUID treatmentId, Pageable pageable) {
        return repo.findByTreatmentId(treatmentId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<BillingRecordDto> getByCase(UUID caseId, Pageable pageable) {
        return repo.findByCaseId(caseId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<BillingRecordDto> getByAppointment(UUID appointmentId, Pageable pageable) {
        return repo.findByAppointmentId(appointmentId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<BillingRecordDto> getByCptCode(CptCodeEnum cptCode, Pageable pageable) {
        return repo.findByCptCode(cptCode, pageable).map(mapper::toDto);
    }

    @Override
    public Page<BillingRecordDto> getByInsurance(UUID insuranceId, Pageable pageable) {
        return repo.findByInsuranceId(insuranceId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<BillingRecordDto> getByStatus(Status status, Pageable pageable) {
        return repo.findByStatus(status, pageable).map(mapper::toDto);
    }
}
