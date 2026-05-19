package com.saucedemo.utils;

import com.github.javafaker.Faker;
import java.util.Locale;

public class TestDataGenerator {

    private static final Faker faker = new Faker(Locale.ENGLISH);

    private TestDataGenerator() {}

    public static String getFirstName() { return faker.name().firstName(); }
    public static String getLastName() { return faker.name().lastName(); }
    public static String getZipCode() { return faker.address().zipCode(); }
    public static String getEmail() { return faker.internet().emailAddress(); }
    public static int getRandomNumber(int min, int max) {
        return faker.number().numberBetween(min, max);
    }

    public static CustomerInfo generateCustomerInfo() {
        return new CustomerInfo(getFirstName(), getLastName(), getZipCode());
    }

    public static class CustomerInfo {
        private final String firstName;
        private final String lastName;
        private final String postalCode;

        public CustomerInfo(String firstName, String lastName, String postalCode) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.postalCode = postalCode;
        }

        public String firstName() {
            return firstName;
        }

        public String lastName() {
            return lastName;
        }

        public String postalCode() {
            return postalCode;
        }

        @Override
        public String toString() {
            return "CustomerInfo{firstName=\"" + firstName +
                    "\", lastName=\"" + lastName +
                    "\", postalCode=\"" + postalCode + "\"}";
        }
    }
}
