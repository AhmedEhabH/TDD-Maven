package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void shouldReturnFalseIfLengthIsLessThanEight() {
        PasswordValidator validator = new PasswordValidator();

        boolean result = validator.isValid("12345");

        assertFalse(result, "Password shorter than 8 should be invalid");
    }

    @Test
    void shouldReturnTrueIfLengthIsEightOrMoreAndHasNumber() {
        PasswordValidator validator = new PasswordValidator();

        boolean result = validator.isValid("12345678");

        assertTrue(result, "Password with at least 8 chars and a number should be valid");
    }

    @Test
    void shouldReturnFalseIfNoNumberIsPresent() {
        PasswordValidator validator = new PasswordValidator();

        boolean result = validator.isValid("abcdefgh");

        assertFalse(result, "Password without number should be invalid");
    }

    @Test
    void shouldThrowExceptionForNullPassword() {
        PasswordValidator validator = new PasswordValidator();

        assertThrows(IllegalArgumentException.class, () -> {
            validator.isValid(null);
        });
    }

    @Test
    void shouldThrowExceptionForEmptyPassword() {
        PasswordValidator validator = new PasswordValidator();

        assertThrows(IllegalArgumentException.class, () -> {
            validator.isValid("");
        });
    }
}