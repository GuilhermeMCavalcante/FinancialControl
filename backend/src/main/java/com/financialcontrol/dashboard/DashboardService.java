package com.financialcontrol.dashboard;

import com.financialcontrol.budget.BudgetRepository;
import com.financialcontrol.category.Category;
import com.financialcontrol.category.CategoryRepository;
import com.financialcontrol.credit.CreditCardInvoiceRepository;
import com.financialcontrol.credit.CreditCardTransactionRepository;
import com.financialcontrol.security.AuthUtils;
import com.financialcontrol.transaction.Transaction;
import com.financialcontrol.transaction.TransactionKind;
import com.financialcontrol.transaction.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.*;

@Service
public class DashboardService {
    private final TransactionRepository transactionRepository;
    private final CreditCardInvoiceRepository invoiceRepository;
    private final CreditCardTransactionRepository creditTxRepository;
    private final CategoryRepository categoryRepository;
    private final BudgetRepository budgetRepository;

    public DashboardService(TransactionRepository transactionRepository, CreditCardInvoiceRepository invoiceRepository, CreditCardTransactionRepository creditTxRepository, CategoryRepository categoryRepository, BudgetRepository budgetRepository) {
        this.transactionRepository = transactionRepository;
        this.invoiceRepository = invoiceRepository;
        this.creditTxRepository = creditTxRepository;
        this.categoryRepository = categoryRepository;
        this.budgetRepository = budgetRepository;
    }

    public DashboardResponse get(YearMonth month) {
        UUID userId = AuthUtils.userId();
        List<Transaction> tx = transactionRepository.findByUserIdAndDateBetween(userId, month.atDay(1), month.atEndOfMonth());
        BigDecimal receitas = sum(tx, TransactionKind.RECEITA);
        BigDecimal fixas = sum(tx, TransactionKind.FIXA);
        BigDecimal variaveis = sum(tx, TransactionKind.VARIAVEL);

        var invoices = invoiceRepository.findByUserIdAndMonth(userId, month);
        var ids = invoices.stream().map(i -> i.getId()).toList();
        BigDecimal cartao = creditTxRepository.findByUserIdAndInvoiceIdIn(userId, ids).stream()
                .map(t -> t.getAmount()).reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> actualByCategory = new HashMap<>();
        for (Category c : categoryRepository.findByUserId(userId)) {
            BigDecimal total = tx.stream().filter(t -> Objects.equals(t.getCategoryId(), c.getId())).map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
            actualByCategory.put(c.getName(), total);
        }

        Map<UUID, BigDecimal> planned = budgetRepository.findByUserIdAndMonth(userId, month).stream()
                .collect(HashMap::new, (m, b) -> m.put(b.getCategoryId(), b.getPlannedAmount()), HashMap::putAll);

        List<CategoryBreakdown> breakdown = categoryRepository.findByUserId(userId).stream()
                .map(c -> new CategoryBreakdown(c.getName(), planned.getOrDefault(c.getId(), BigDecimal.ZERO), actualByCategory.getOrDefault(c.getName(), BigDecimal.ZERO)))
                .toList();

        return new DashboardResponse(receitas, fixas, variaveis, cartao, receitas.subtract(fixas).subtract(variaveis).subtract(cartao), breakdown);
    }

    private BigDecimal sum(List<Transaction> tx, TransactionKind kind) {
        return tx.stream().filter(t -> t.getKind() == kind).map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public record CategoryBreakdown(String category, BigDecimal planned, BigDecimal actual) {}
    public record DashboardResponse(BigDecimal receitas, BigDecimal fixas, BigDecimal variaveis, BigDecimal cartao, BigDecimal saldo, List<CategoryBreakdown> categories) {}
}
