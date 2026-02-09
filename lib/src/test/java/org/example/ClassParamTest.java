package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedClass;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

@ParameterizedClass
@ValueSource(strings = { "first", "second", "third" })
class ClassParamTest {

    private String candidate;

    public ClassParamTest(String candidate) {
        this.candidate = candidate;
    }

    @Test
    void notEmpty() {
        assertFalse(candidate.isEmpty());
    }

    @Test
    void isLowercase() {
        assertEquals(candidate.toLowerCase(Locale.ROOT), candidate);
	}

}
