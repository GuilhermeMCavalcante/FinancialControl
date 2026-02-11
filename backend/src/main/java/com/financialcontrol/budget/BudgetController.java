package com.financialcontrol.budget;

import com.financialcontrol.security.AuthUtils;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/budgets")
public class BudgetController {
    private final BudgetRepository repository;

    public BudgetController(BudgetRepository repository) { this.repository = repository; }

    public record BudgetRequest(@NotNull YearMonth month, @NotNull UUID categoryId, @NotNull BigDecimal plannedAmount) {}

    @GetMapping
    public List<Budget> list(@RequestParam YearMonth month) { return repository.findByUserIdAndMonth(AuthUtils.userId(), month); }

    @PostMapping
    public Budget create(@RequestBody @Valid BudgetRequest req) {
        Budget b = new Budget();
        b.setUserId(AuthUtils.userId()); b.setMonth(req.month()); b.setCategoryId(req.categoryId()); b.setPlannedAmount(req.plannedAmount());
        return repository.save(b);
    }
}
