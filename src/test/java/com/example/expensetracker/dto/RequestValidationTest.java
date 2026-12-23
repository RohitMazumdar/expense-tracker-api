package com.example.expensetracker.dto;

import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RequestValidationTest {
    private static ValidatorFactory factory;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    @Test
    void acceptsValidExpense() {
        var request = new ExpenseRequest(1L, new BigDecimal("125.50"),
                "Food", LocalDate.now(), null);
        assertTrue(factory.getValidator().validate(request).isEmpty());
    }

    @Test
    void rejectsNonPositiveAmount() {
        var request = new ExpenseRequest(1L, BigDecimal.ZERO,
                "Food", LocalDate.now(), null);
        assertFalse(factory.getValidator().validate(request).isEmpty());
    }

    @Test
    void rejectsFutureExpenseDate() {
        var request = new ExpenseRequest(1L, new BigDecimal("10.00"),
                "Food", LocalDate.now().plusDays(1), null);
        assertFalse(factory.getValidator().validate(request).isEmpty());
    }

    @Test
    void rejectsInvalidEmail() {
        var request = new UserRequest("Sample User", "not-an-email");
        assertFalse(factory.getValidator().validate(request).isEmpty());
    }

    @Test
    void acceptsValidUser() {
        var request = new UserRequest("Sample User", "user@example.com");
        assertTrue(factory.getValidator().validate(request).isEmpty());
    }
}
