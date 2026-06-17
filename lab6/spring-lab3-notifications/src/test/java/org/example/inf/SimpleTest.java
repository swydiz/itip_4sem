package org.example.inf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SimpleTest {

    @Test
    void shouldAddNumbers() {
        // Проверяемая логика
        int result = 2 + 3;

        // Проверка: ожидаем 5, получили result
        assertEquals(5, result);
    }
}