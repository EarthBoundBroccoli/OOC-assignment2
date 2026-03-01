package org.example;

public class EmailSender implements Sender {
    @Override
    public void send(Email email) {
        System.out.print("To:" + email.getTo() + ", Subject: " + email.getSubject() + ", Message: " + email.getMessage());
    }
}