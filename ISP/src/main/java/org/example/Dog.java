package org.example;

public class Dog implements Runnable, Barkable {
    public void run() {
        System.out.print("Dog is running");
    }
    public void bark() {
        System.out.print("Dog is barking");
    }
}