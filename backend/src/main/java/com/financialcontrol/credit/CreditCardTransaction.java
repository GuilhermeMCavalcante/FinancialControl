package com.financialcontrol.credit;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "credit_card_transactions")
public class CreditCardTransaction {
    @Id private UUID id;
    @Column(name = "user_id") private UUID userId;
    @Column(name = "invoice_id") private UUID invoiceId;
    @Column(name = "category_id") private UUID categoryId;
    private LocalDate date;
    private String description;
    private BigDecimal amount;
    @Column(name = "paid_status") private boolean paidStatus;

    @PrePersist void prePersist() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public UUID getInvoiceId() { return invoiceId; }
    public void setInvoiceId(UUID invoiceId) { this.invoiceId = invoiceId; }
    public UUID getCategoryId() { return categoryId; }
    public void setCategoryId(UUID categoryId) { this.categoryId = categoryId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public boolean isPaidStatus() { return paidStatus; }
    public void setPaidStatus(boolean paidStatus) { this.paidStatus = paidStatus; }
}
