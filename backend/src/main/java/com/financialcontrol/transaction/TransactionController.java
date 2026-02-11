package com.financialcontrol.transaction;

import com.financialcontrol.common.ApiException;
import com.financialcontrol.security.AuthUtils;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionRepository repository;

    public TransactionController(TransactionRepository repository) { this.repository = repository; }

    public record TransactionRequest(@NotNull LocalDate date, @NotBlank String description, @NotNull BigDecimal amount, @NotNull TransactionKind kind, UUID categoryId) {}

    @GetMapping
    public List<Transaction> list(@RequestParam YearMonth month,
                                  @RequestParam(required = false) TransactionKind kind,
                                  @RequestParam(required = false) UUID categoryId,
                                  @RequestParam(required = false) String q) {
        List<Transaction> all = repository.findByUserIdAndDateBetween(AuthUtils.userId(), month.atDay(1), month.atEndOfMonth());
        return all.stream().filter(t -> kind == null || t.getKind() == kind)
                .filter(t -> categoryId == null || categoryId.equals(t.getCategoryId()))
                .filter(t -> q == null || t.getDescription().toLowerCase().contains(q.toLowerCase()))
                .toList();
    }

    @PostMapping
    public Transaction create(@RequestBody @Valid TransactionRequest req) {
        Transaction t = new Transaction();
        t.setUserId(AuthUtils.userId());
        t.setDate(req.date());
        t.setDescription(req.description());
        t.setAmount(req.amount());
        t.setKind(req.kind());
        t.setCategoryId(req.categoryId());
        return repository.save(t);
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable UUID id, @RequestBody @Valid TransactionRequest req) {
        Transaction t = repository.findByIdAndUserId(id, AuthUtils.userId()).orElseThrow(() -> new ApiException("Lançamento não encontrado"));
        t.setDate(req.date()); t.setDescription(req.description()); t.setAmount(req.amount()); t.setKind(req.kind()); t.setCategoryId(req.categoryId());
        return repository.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        Transaction t = repository.findByIdAndUserId(id, AuthUtils.userId()).orElseThrow(() -> new ApiException("Lançamento não encontrado"));
        repository.delete(t);
    }
}
