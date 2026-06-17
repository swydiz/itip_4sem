package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.RegisterRequest;
import org.example.model.entity.User;
import org.example.model.enums.UserRole;
import org.example.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Пользователь с email '" + request.getEmail() + "' уже существует");
        }

        // Создаем нового пользователя
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // Шифруем пароль перед сохранением
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Устанавливаем роль (по умолчанию обычный пользователь)
        user.setRole(UserRole.ROLE_USER);

        // Устанавливаем дату создания
        user.setCreatedAt(LocalDateTime.now());

        // Сохраняем в базу данных
        userRepository.save(user);
    }
    public void registerAdmin(RegisterRequest request) {
        // Проверка, существует ли пользователь с таким email
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Пользователь с таким email уже существует");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(UserRole.ROLE_ADMIN);  // ← Администратор
        user.setCreatedAt(LocalDateTime.now());
        userRepository.save(user);
    }
}