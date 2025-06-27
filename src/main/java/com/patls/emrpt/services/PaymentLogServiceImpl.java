package com.patls.emrpt.services;



import com.patls.emrpt.dto.PaymentLogDto;
import com.patls.emrpt.entities.PaymentLog;
import com.patls.emrpt.entities.PaymentLog.PayerType;
import com.patls.emrpt.mappers.PaymentLogMapper;
import com.patls.emrpt.repositories.PaymentLogRepository;
import com.patls.emrpt.services.PaymentLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentLogServiceImpl implements PaymentLogService {

    private final PaymentLogRepository repo;
    private final PaymentLogMapper mapper;

    @Override
    public PaymentLogDto createPaymentLog(PaymentLogDto dto) {
        PaymentLog p = mapper.toEntity(dto);
        PaymentLog saved = repo.save(p);
        return mapper.toDto(saved);
    }

    @Override
    public PaymentLogDto updatePaymentLog(UUID id, PaymentLogDto dto) {
        PaymentLog existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("PaymentLog not found: " + id));
        PaymentLog toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        PaymentLog updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deletePaymentLog(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public PaymentLogDto getPaymentLogById(UUID id) {
        return repo.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("PaymentLog not found: " + id));
    }

    @Override
    public Page<PaymentLogDto> getAllPaymentLogs(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<PaymentLogDto> getByPayerType(PayerType payerType, Pageable pageable) {
        return repo.findByPayerType(payerType, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PaymentLogDto> getByReceivedBy(UUID receivedById, Pageable pageable) {
        return repo.findByReceivedBy_Id(receivedById, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PaymentLogDto> getByBillingRecord(UUID billingRecordId, Pageable pageable) {
        return repo.findByBillingRecord_Id(billingRecordId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PaymentLogDto> getByCase(UUID caseId, Pageable pageable) {
        return repo.findByCaseReference_Id(caseId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PaymentLogDto> getByAppointment(UUID appointmentId, Pageable pageable) {
        return repo.findByAppointment_Id(appointmentId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PaymentLogDto> getRefunds(Pageable pageable) {
        return repo.findByIsRefundTrue(pageable).map(mapper::toDto);
    }

    @Override
    public Page<PaymentLogDto> getByCurrency(String currency, Pageable pageable) {
        return repo.findByCurrency(currency, pageable).map(mapper::toDto);
    }
}

