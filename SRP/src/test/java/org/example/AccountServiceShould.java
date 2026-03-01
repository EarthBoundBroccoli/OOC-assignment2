package org.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.refEq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class AccountServiceShould {

    private static final int AMOUNT = 100;
    private static final LocalDate TODAY = LocalDate.of(2017, 9, 6);

    @Mock private Clock clock;
    @Mock private TransactionRepository transactionRepository;
    @Mock private StatementPrinter statementPrinter; // New Mock

    private AccountService accountService;

    @Before
    public void setUp() {
        // Updated constructor to include the printer
        accountService = new AccountService(transactionRepository, clock, statementPrinter);
        given(clock.today()).willReturn(TODAY);
    }

    @Test
    public void deposit_amount_into_the_account() {
        accountService.deposit(AMOUNT);
        verify(transactionRepository).add(refEq(new Transaction(TODAY, AMOUNT)));
    }

    @Test
    public void withdraw_amount_from_the_account() {
        accountService.withdraw(AMOUNT);
        verify(transactionRepository).add(refEq(new Transaction(TODAY, -AMOUNT)));
    }

    @Test
    public void print_statement_delegates_to_printer() {
        List<Transaction> transactions = Arrays.asList(new Transaction(TODAY, AMOUNT));
        given(transactionRepository.all()).willReturn(transactions);

        accountService.printStatement();

        // Verify AccountService passed the transactions to the printer
        verify(statementPrinter).print(transactions);
    }
}