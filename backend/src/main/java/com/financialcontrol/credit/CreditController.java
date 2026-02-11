package com.financialcontrol.credit;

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
@RequestMapping("/credit/invoices")
public class CreditController {
    private final CreditCardInvoiceRepository invoiceRepository;
    private final CreditCardTransactionRepository txRepository;

    public CreditController(CreditCardInvoiceRepository invoiceRepository, CreditCardTransactionRepository txRepository) {
        this.invoiceRepository = invoiceRepository;
        this.txRepository = txRepository;
    }

    public record InvoiceRequest(@NotNull YearMonth month, @NotNull LocalDate dueDate) {}
    public record CardTxRequest(@NotNull LocalDate date, @NotBlank String description, @NotNull BigDecimal amount, UUID categoryId, boolean paidStatus) {}
    public record StatusRequest(@NotNull InvoiceStatus status) {}

    @GetMapping
    public List<CreditCardInvoice> list(@RequestParam YearMonth month) { return invoiceRepository.findByUserIdAndMonth(AuthUtils.userId(), month); }

    @PostMapping
    public CreditCardInvoice create(@RequestBody @Valid InvoiceRequest req) {
        CreditCardInvoice i = new CreditCardInvoice();
        i.setUserId(AuthUtils.userId()); i.setMonth(req.month()); i.setDueDate(req.dueDate()); i.setStatus(InvoiceStatus.ABERTA);
        return invoiceRepository.save(i);
    }

    @PostMapping("/{id}/transactions")
    public CreditCardTransaction addTransaction(@PathVariable UUID id, @RequestBody @Valid CardTxRequest req) {
        invoiceRepository.findByIdAndUserId(id, AuthUtils.userId()).orElseThrow(() -> new ApiException("Fatura não encontrada"));
        CreditCardTransaction tx = new CreditCardTransaction();
        tx.setUserId(AuthUtils.userId()); tx.setInvoiceId(id); tx.setDate(req.date()); tx.setDescription(req.description()); tx.setAmount(req.amount()); tx.setCategoryId(req.categoryId()); tx.setPaidStatus(req.paidStatus());
        return txRepository.save(tx);
    }

    @PatchMapping("/{id}/status")
    public CreditCardInvoice updateStatus(@PathVariable UUID id, @RequestBody @Valid StatusRequest req) {
        CreditCardInvoice i = invoiceRepository.findByIdAndUserId(id, AuthUtils.userId()).orElseThrow(() -> new ApiException("Fatura não encontrada"));
        i.setStatus(req.status());
        return invoiceRepository.save(i);
    }
}
