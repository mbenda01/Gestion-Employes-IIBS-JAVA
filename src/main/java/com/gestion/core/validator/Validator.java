package com.gestion.core.validator;

import java.math.BigDecimal;
import java.util.function.Predicate;

public class Validator {

    private Validator() {}

    @FunctionalInterface
    public interface ValidationRule<T> {
        boolean validate(T value);
    }

    public static final Predicate<String> NOT_BLANK = 
        value -> value != null && !value.trim().isEmpty();

    public static final Predicate<BigDecimal> POSITIVE = 
        value -> value != null && value.compareTo(BigDecimal.ZERO) > 0;

    public static final Predicate<String> VALID_EMAIL = 
        value -> value != null && value.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");

    public static void requireNotBlank(String value, String fieldName) {
        if (!NOT_BLANK.test(value)) {
            throw new IllegalArgumentException(fieldName + " ne peut pas être vide.");
        }
    }

    public static void requirePositive(BigDecimal value, String fieldName) {
        if (!POSITIVE.test(value)) {
            throw new IllegalArgumentException(fieldName + " doit etre strictement positif.");
        }
    }

    public static void requireValidEmail(String value) {
        if (!VALID_EMAIL.test(value)) {
            throw new IllegalArgumentException("Email invalide : " + value);
        }
    }

    public static void requireNonNull(Object value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " est obligatoire.");
        }
    }
}