package com.financialcontrol.fixed;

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
@RequestMapping("/fixed-bills")
public class FixedBillController {
    private final FixedBillRepository fixedBillRepository;
    private final FixedBillPaymentRepository paymentRepository;

    public FixedBillController(FixedBillRepository fixedBillRepository, FixedBillPaymentRepository paymentRepository) {
        this.fixedBillRepository = fixedBillRepository;
        this.paymentRepository = paymentRepository;
    }

    public record FixedBillRequest(@NotBlank String name, @NotNull BigDecimal amount, @NotNull Integer dueDay, @NotNull LocalDate startDate) {}
    public record PaymentStatusRequest(@NotNull PaymentStatus status) {}

    @GetMapping
    public List<FixedBill> list() { return fixedBillRepository.findByUserId(AuthUtils.userId()); }

    @PostMapping
    public FixedBill create(@RequestBody @Valid FixedBillRequest req) {
        FixedBill b = new FixedBill();
        b.setUserId(AuthUtils.userId()); b.setName(req.name()); b.setAmount(req.amount()); b.setDueDay(req.dueDay()); b.setStartDate(req.startDate());
        return fixedBillRepository.save(b);
    }

    @GetMapping("/payments")
    public List<FixedBillPayment> listPayments(@RequestParam YearMonth month) {
        return paymentRepository.findByUserIdAndMonth(AuthUtils.userId(), month);
    }

    @PatchMapping("/payments/{id}/status")
    public FixedBillPayment patchPayment(@PathVariable UUID id, @RequestBody @Valid PaymentStatusRequest req) {
        FixedBillPayment p = paymentRepository.findByIdAndUserId(id, AuthUtils.userId()).orElseThrow(() -> new ApiException("Pagamento não encontrado"));
        p.setStatus(req.status());
        if (req.status() == PaymentStatus.PAGO) p.setPaidAt(LocalDate.now());
        return paymentRepository.save(p);
    }
}
