package com.financialcontrol.fixed;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FixedBillPaymentRepository extends JpaRepository<FixedBillPayment, UUID> {
    List<FixedBillPayment> findByUserIdAndMonth(UUID userId, YearMonth month);
    Optional<FixedBillPayment> findByIdAndUserId(UUID id, UUID userId);
}
