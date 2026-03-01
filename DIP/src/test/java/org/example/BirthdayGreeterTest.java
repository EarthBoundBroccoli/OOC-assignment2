package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.Collections;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BirthdayGreeterTest {

    @Mock EmployeeRepository repository;
    @Mock Clock clock;
    @Mock Sender sender;

    @Test
    void send_greeting_email_to_employee_born_today() {
        BirthdayGreeter greeter = new BirthdayGreeter(repository, clock, sender);
        MonthDay today = MonthDay.of(3, 1);
        Employee employee = new Employee("John", "Doe", LocalDate.of(1990, 3, 1), "john@doe.com");

        given(clock.monthDay()).willReturn(today);
        given(repository.findEmployeesBornOn(today)).willReturn(Collections.singletonList(employee));

        greeter.sendGreetings();

        // Verify the interaction with the sender interface
        verify(sender).send(org.mockito.ArgumentMatchers.any(Email.class));
    }
}