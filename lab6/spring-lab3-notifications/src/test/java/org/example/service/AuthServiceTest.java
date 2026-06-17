package org.example.service;

import org.example.model.dto.RegisterRequest;
import org.example.model.entity.User;
import org.example.model.enums.UserRole;
import org.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void shouldRegisterUserSuccessfully() {
        // 1. Подготовка данных
        RegisterRequest request = new RegisterRequest();
        request.setName("Иван Иванов");
        request.setEmail("ivan@example.com");
        request.setPassword("password123");

        String encodedPassword = "encodedPassword123";

        // 2. Настройка поведения mock
        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(request.getPassword())).thenReturn(encodedPassword);
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // 3. Вызов тестируемого метода
        authService.register(request);

        // 4. Проверки
        verify(userRepository, times(1)).findByEmail(request.getEmail());
        verify(passwordEncoder, times(1)).encode(request.getPassword());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {
        // 1. Подготовка данных
        RegisterRequest request = new RegisterRequest();
        request.setName("Иван Иванов");
        request.setEmail("existing@example.com");
        request.setPassword("password123");

        User existingUser = new User();
        existingUser.setEmail(request.getEmail());

        // 2. Настройка поведения mock: email уже существует
        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.of(existingUser));

        // 3. Проверка, что метод выбрасывает исключение
        assertThrows(RuntimeException.class, () -> {
            authService.register(request);
        });

        // 4. Проверка, что save() НЕ был вызван
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldEncodePasswordBeforeSaving() {
        // 1. Подготовка данных
        RegisterRequest request = new RegisterRequest();
        request.setName("Иван Иванов");
        request.setEmail("ivan@example.com");
        request.setPassword("plainPassword");

        String encodedPassword = "$2a$10$encryptedHash";

        // 2. Настройка поведения mock
        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(request.getPassword())).thenReturn(encodedPassword);

        // 3. Вызов метода
        authService.register(request);

        // 4. Проверка, что пароль был зашифрован и сохранен с зашифрованным значением
        verify(passwordEncoder).encode("plainPassword");

        // Проверка, что в userRepository.save() был передан пользователь с зашифрованным паролем
        verify(userRepository).save(argThat(user ->
                user.getPassword().equals(encodedPassword)
        ));
    }

    @Test
    void shouldAssignUserRoleToNewUser() {
        // 1. Подготовка данных
        RegisterRequest request = new RegisterRequest();
        request.setName("Иван Иванов");
        request.setEmail("user@example.com");
        request.setPassword("password123");

        // 2. Настройка поведения mock
        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(any())).thenReturn("encoded");

        // 3. Вызов метода
        authService.register(request);

        // 4. Проверка, что роль USER
        verify(userRepository).save(argThat(user ->
                user.getRole() == UserRole.ROLE_USER
        ));
    }

    @Test
    void shouldRegisterAdminSuccessfully() {
        // 1. Подготовка данных
        RegisterRequest request = new RegisterRequest();
        request.setName("Администратор");
        request.setEmail("admin@example.com");
        request.setPassword("admin123");

        // 2. Настройка поведения mock
        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(any())).thenReturn("encodedAdminPass");

        // 3. Вызов метода
        authService.registerAdmin(request);

        // 4. Проверка, что роль ADMIN
        verify(userRepository).save(argThat(user ->
                user.getRole() == UserRole.ROLE_ADMIN
        ));
    }
}