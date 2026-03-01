package org.example;

public abstract class Employee {
    protected final int salary;
    protected final int bonus;

    protected Employee(int salary, int bonus) {
        this.salary = salary;
        this.bonus = bonus;
    }

    public abstract int payAmount();
}