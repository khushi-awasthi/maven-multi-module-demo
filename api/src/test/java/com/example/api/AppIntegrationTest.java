package com.example.api;

import com.example.core.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppIntegrationTest {

    @Test
    void apiModuleCanUseCoreModule() {
        Calculator calculator = new Calculator();
        assertEquals(10, calculator.add(4, 6));
    }
}
