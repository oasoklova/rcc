package io.student.rcc.utils;

import com.github.javafaker.Faker;

public class UserDataGenerator {
    private final Faker faker = new Faker();

    public String generatedUsername() {
        return faker.name().firstName() + faker.random().nextInt(1000);
    }

    public String generatedPassword() {
        return faker.internet().password(3, 6, true, true, true);
    }
}
