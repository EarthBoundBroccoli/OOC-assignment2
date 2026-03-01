package org.example;

public class AccountService {
    private final TransactionRepository repository;
    private final Clock clock;
    private final StatementPrinter printer;

    public AccountService(TransactionRepository repository, Clock clock, StatementPrinter printer) {
        this.repository = repository;
        this.clock = clock;
        this.printer = printer;
    }

    public void deposit(int amount) {
        repository.add(new Transaction(clock.today(), amount));
    }

    public void withdraw(int amount) {
        repository.add(new Transaction(clock.today(), -amount));
    }

    public void printStatement() {
        printer.print(repository.all());
    }
}