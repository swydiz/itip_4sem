package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SpyListTest {

    @Spy
    private List<String> list = new ArrayList<>();

    @Test
    void shouldVerifyAddMethodCall() {
        // 1. Вызов реального метода add() на spy-объекте
        list.add("Spring");
        list.add("Boot");

        // 2. Проверка, что метод add() был вызван с нужными аргументами
        verify(list).add("Spring");
        verify(list).add("Boot");

        // 3. Проверка, что элементы реально добавились (список сохраняет состояние)
        assertEquals(2, list.size());
        assertEquals("Spring", list.get(0));
        assertEquals("Boot", list.get(1));
    }

    @Test
    void shouldVerifyMultipleAddCalls() {
        // Вызов метода несколько раз
        list.add("Test");
        list.add("Test");
        list.add("Test");

        // Проверка, что add() был вызван 3 раза с аргументом "Test"
        verify(list, times(3)).add("Test");

        // Реальный размер списка
        assertEquals(3, list.size());
    }
}