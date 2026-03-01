package org.example;

public class Bird implements Runnable, Flyable {
    public void run() {
        System.out.print("Bird is running");
    }
    public void fly() {
        System.out.print("Bird is flying");
    }
}