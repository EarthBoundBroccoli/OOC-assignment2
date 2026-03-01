package org.example;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.assertj.core.api.Assertions.assertThat;

class AnimalTest {

    @Test
    void dog_should_bark_and_run() {
        Dog dog = new Dog();

        assertThat(dog).isInstanceOf(Runnable.class);
        assertThat(dog).isInstanceOf(Barkable.class);
    }

    @Test
    void bird_should_fly_and_run() {
        Bird bird = new Bird();

        assertThat(bird).isInstanceOf(Flyable.class);
        assertThat(bird).isInstanceOf(Runnable.class);
    }
}