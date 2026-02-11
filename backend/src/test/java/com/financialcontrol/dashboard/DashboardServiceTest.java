package com.financialcontrol.dashboard;

import com.financialcontrol.budget.Budget;
import com.financialcontrol.budget.BudgetRepository;
import com.financialcontrol.category.Category;
import com.financialcontrol.category.CategoryRepository;
import com.financialcontrol.credit.CreditCardInvoice;
import com.financialcontrol.credit.CreditCardInvoiceRepository;
import com.financialcontrol.credit.CreditCardTransaction;
import com.financialcontrol.credit.CreditCardTransactionRepository;
import com.financialcontrol.security.AuthenticatedUser;
import com.financialcontrol.transaction.Transaction;
import com.financialcontrol.transaction.TransactionKind;
import com.financialcontrol.transaction.TransactionRepository;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.UUID;

class DashboardServiceTest {
    private final TransactionRepository txRepo = Mockito.mock(TransactionRepository.class);
    private final CreditCardInvoiceRepository invRepo = Mockito.mock(CreditCardInvoiceRepository.class);
    private final CreditCardTransactionRepository cardRepo = Mockito.mock(CreditCardTransactionRepository.class);
    private final CategoryRepository categoryRepo = Mockito.mock(CategoryRepository.class);
    private final BudgetRepository budgetRepo = Mockito.mock(BudgetRepository.class);
    private final DashboardService service = new DashboardService(txRepo, invRepo, cardRepo, categoryRepo, budgetRepo);

    @BeforeEach void setup(){
        UUID uid = UUID.randomUUID();
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(new AuthenticatedUser(uid, "USER"), null));
    }
    @AfterEach void clear(){ SecurityContextHolder.clearContext(); }

    @Test
    void shouldAggregateTotals() {
        UUID uid = ((AuthenticatedUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).userId();
        UUID cat = UUID.randomUUID();
        Transaction r = new Transaction(); r.setKind(TransactionKind.RECEITA); r.setAmount(new BigDecimal("1000")); r.setCategoryId(cat);
        Transaction f = new Transaction(); f.setKind(TransactionKind.FIXA); f.setAmount(new BigDecimal("300")); f.setCategoryId(cat);
        Mockito.when(txRepo.findByUserIdAndDateBetween(Mockito.eq(uid), Mockito.any(), Mockito.any())).thenReturn(List.of(r, f));
        CreditCardInvoice i = new CreditCardInvoice(); i.setId(UUID.randomUUID());
        Mockito.when(invRepo.findByUserIdAndMonth(Mockito.eq(uid), Mockito.any())).thenReturn(List.of(i));
        CreditCardTransaction c = new CreditCardTransaction(); c.setAmount(new BigDecimal("100"));
        Mockito.when(cardRepo.findByUserIdAndInvoiceIdIn(Mockito.eq(uid), Mockito.anyList())).thenReturn(List.of(c));
        Category category = new Category(); category.setId(cat); category.setName("Casa");
        Mockito.when(categoryRepo.findByUserId(uid)).thenReturn(List.of(category));
        Budget b = new Budget(); b.setCategoryId(cat); b.setPlannedAmount(new BigDecimal("400"));
        Mockito.when(budgetRepo.findByUserIdAndMonth(Mockito.eq(uid), Mockito.any())).thenReturn(List.of(b));

        var result = service.get(YearMonth.now());
        Assertions.assertEquals(new BigDecimal("1000"), result.receitas());
        Assertions.assertEquals(new BigDecimal("600"), result.saldo());
        Assertions.assertEquals(1, result.categories().size());
    }
}
