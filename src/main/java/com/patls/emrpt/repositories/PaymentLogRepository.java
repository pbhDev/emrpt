package com.patls.emrpt.repositories;

import com.patls.emrpt.entities.PaymentLog;
import com.patls.emrpt.entities.PaymentLog.PayerType;
import com.patls.emrpt.entities.PaymentLog.PaymentMethod;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentLogRepository extends JpaRepository<PaymentLog, UUID> {
    Page<PaymentLog> findByPayerType(PayerType payerType, Pageable pageable);
    Page<PaymentLog> findByReceivedBy_Id(UUID receivedById, Pageable pageable);
    Page<PaymentLog> findByBillingRecord_Id(UUID billingRecordId, Pageable pageable);
    Page<PaymentLog> findByCaseReference_Id(UUID caseId, Pageable pageable);
    Page<PaymentLog> findByAppointment_Id(UUID appointmentId, Pageable pageable);
    Page<PaymentLog> findByIsRefundTrue(Pageable pageable);
    Page<PaymentLog> findByCurrency(String currency, Pageable pageable);
}
