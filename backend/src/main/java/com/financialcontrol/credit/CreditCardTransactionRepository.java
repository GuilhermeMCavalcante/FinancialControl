package com.financialcontrol.credit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CreditCardTransactionRepository extends JpaRepository<CreditCardTransaction, UUID> {
    List<CreditCardTransaction> findByUserIdAndInvoiceId(UUID userId, UUID invoiceId);
    List<CreditCardTransaction> findByUserIdAndInvoiceIdIn(UUID userId, List<UUID> invoiceIds);
}
