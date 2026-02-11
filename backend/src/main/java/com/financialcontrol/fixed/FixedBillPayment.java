package com.financialcontrol.fixed;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

@Entity
@Table(name = "fixed_bill_payments")
public class FixedBillPayment {
    @Id private UUID id;
    @Column(name = "user_id") private UUID userId;
    @Column(name = "fixed_bill_id") private UUID fixedBillId;
    private YearMonth month;
    @Enumerated(EnumType.STRING) private PaymentStatus status;
    @Column(name = "paid_at") private LocalDate paidAt;

    @PrePersist void prePersist() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public UUID getFixedBillId() { return fixedBillId; }
    public void setFixedBillId(UUID fixedBillId) { this.fixedBillId = fixedBillId; }
    public YearMonth getMonth() { return month; }
    public void setMonth(YearMonth month) { this.month = month; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    public LocalDate getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDate paidAt) { this.paidAt = paidAt; }
}
