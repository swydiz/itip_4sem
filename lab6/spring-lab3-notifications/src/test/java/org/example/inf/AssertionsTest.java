package org.example.inf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssertionsTest {

    @Test
    void shouldCheckAssertions() {
        String value = "Spring";

        // Проверка равенства
        assertEquals("Spring", value);

        // Проверка, что объект не null
        assertNotNull(value);

        // Проверка, что условие истинно
        assertTrue(value.startsWith("Sp"));

        // Проверка, что условие ложно
        assertFalse(value.isEmpty());
    }
}