package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void should_fail_if_less_than_8_chars() {
        PasswordValidator v = new PasswordValidator();
        assertFalse(v.isValid("Ab1"));
    }
}