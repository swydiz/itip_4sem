package org.example.service;

import org.example.model.entity.User;
import org.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceDeleteTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCallDeleteOnRepository() {
        // Подготовка данных
        Long userId = 1L;

        User existingUser = new User();
        existingUser.setId(userId);
        existingUser.setName("Иван");

        // Настройка mock
        when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));

        // Вызов метода
        userService.deleteUser(userId);

        // Исправлено: проверяем delete(), а не deleteById()
        verify(userRepository).delete(existingUser);
    }
}