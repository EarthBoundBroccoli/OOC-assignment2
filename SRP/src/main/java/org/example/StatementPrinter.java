package org.example;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.MessageFormat;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class StatementPrinter {
    private static final String HEADER = "DATE | AMOUNT | BALANCE";
    private static final String DATE_FORMAT = "dd/MM/yyyy";
    private static final String AMOUNT_FORMAT = "#.00";

    private final Console console;

    public StatementPrinter(Console console) {
        this.console = console;
    }

    public void print(List<Transaction> transactions) {
        console.printLine(HEADER);

        final AtomicInteger balance = new AtomicInteger(0);
        LinkedList<String> lines = transactions.stream()
                .map(t -> formatLine(t, balance.addAndGet(t.amount())))
                .collect(Collectors.toCollection(LinkedList::new));

        lines.descendingIterator().forEachRemaining(console::printLine);
    }

    private String formatLine(Transaction t, int balance) {
        return MessageFormat.format("{0} | {1} | {2}",
                formatDate(t.date()),
                formatNumber(t.amount()),
                formatNumber(balance));
    }

    private String formatDate(java.time.LocalDate date) {
        return DateTimeFormatter.ofPattern(DATE_FORMAT).format(date);
    }

    private String formatNumber(int amount) {
        DecimalFormat df = new DecimalFormat(AMOUNT_FORMAT, DecimalFormatSymbols.getInstance(Locale.UK));
        return df.format(amount);
    }
}