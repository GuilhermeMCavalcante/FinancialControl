package com.financialcontrol.budget;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.UUID;

@Entity
@Table(name = "budgets")
public class Budget {
    @Id private UUID id;
    @Column(name = "user_id") private UUID userId;
    private YearMonth month;
    @Column(name = "category_id") private UUID categoryId;
    @Column(name = "planned_amount") private BigDecimal plannedAmount;

    @PrePersist void prePersist() { if (id == null) id = UUID.randomUUID(); }
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public YearMonth getMonth() { return month; }
    public void setMonth(YearMonth month) { this.month = month; }
    public UUID getCategoryId() { return categoryId; }
    public void setCategoryId(UUID categoryId) { this.categoryId = categoryId; }
    public java.math.BigDecimal getPlannedAmount() { return plannedAmount; }
    public void setPlannedAmount(java.math.BigDecimal plannedAmount) { this.plannedAmount = plannedAmount; }
}
