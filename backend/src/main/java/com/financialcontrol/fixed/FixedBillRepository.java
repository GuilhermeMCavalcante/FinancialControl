package com.financialcontrol.fixed;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FixedBillRepository extends JpaRepository<FixedBill, UUID> {
    List<FixedBill> findByUserId(UUID userId);
}
