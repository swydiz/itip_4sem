package org.example.service;

import org.example.model.entity.Notification;
import org.example.model.entity.User;
import org.example.model.enums.NotificationChannel;
import org.example.model.enums.NotificationStatus;
import org.example.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceGetByIdTest {

    @Mock
    private NotificationRepository notificationRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void shouldReturnNotificationWhenIdExists() {
        // 1. Подготовка данных
        Long notificationId = 1L;

        User recipient = new User();
        recipient.setId(1L);
        recipient.setName("Иван Иванов");

        Notification mockNotification = new Notification();
        mockNotification.setId(notificationId);
        mockNotification.setTitle("Напоминание");
        mockNotification.setMessage("Завтра встреча");
        mockNotification.setChannel(NotificationChannel.EMAIL);
        mockNotification.setStatus(NotificationStatus.CREATED);
        mockNotification.setCreatedAt(LocalDateTime.now());
        mockNotification.setRecipient(recipient);

        // 2. Настройка поведения mock
        when(notificationRepository.findById(notificationId)).thenReturn(Optional.of(mockNotification));

        // 3. Вызов тестируемого метода
        Notification result = notificationService.getNotificationById(notificationId);

        // 4. Проверка результатов
        assertNotNull(result);
        assertEquals(notificationId, result.getId());
        assertEquals("Напоминание", result.getTitle());
        assertEquals("Завтра встреча", result.getMessage());
        assertEquals(NotificationChannel.EMAIL, result.getChannel());
        assertEquals(NotificationStatus.CREATED, result.getStatus());
        assertNotNull(result.getRecipient());
        assertEquals("Иван Иванов", result.getRecipient().getName());

        // 5. Проверка вызова репозитория
        verify(notificationRepository).findById(notificationId);
    }

    @Test
    void shouldThrowExceptionWhenNotificationNotFound() {
        // 1. Подготовка данных
        Long notificationId = 999L;

        // 2. Настройка поведения mock: уведомление НЕ НАЙДЕНО
        when(notificationRepository.findById(notificationId)).thenReturn(Optional.empty());

        // 3. Проверка, что метод выбрасывает исключение
        assertThrows(RuntimeException.class, () -> {
            notificationService.getNotificationById(notificationId);
        });

    }
}