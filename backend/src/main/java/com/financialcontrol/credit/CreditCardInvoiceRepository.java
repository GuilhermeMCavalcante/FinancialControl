package com.financialcontrol.credit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CreditCardInvoiceRepository extends JpaRepository<CreditCardInvoice, UUID> {
    List<CreditCardInvoice> findByUserIdAndMonth(UUID userId, YearMonth month);
    List<CreditCardInvoice> findByUserIdAndMonthBetween(UUID userId, YearMonth start, YearMonth end);
    Optional<CreditCardInvoice> findByIdAndUserId(UUID id, UUID userId);
}
