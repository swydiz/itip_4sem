package org.example.repository;

import org.example.model.entity.Notification;
import org.example.model.enums.NotificationChannel;
import org.example.model.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByStatus(NotificationStatus status);

    List<Notification> findByChannel(NotificationChannel channel);

    List<Notification> findByRecipientId(Long recipientId);

    //Запрос по нескольким параметрам
    List<Notification> findByStatusAndChannel(NotificationStatus status, NotificationChannel channel);

    //Сортировка в имени метода
    List<Notification> findByStatusOrderByCreatedAtAsc(NotificationStatus status);

    //Сортировка по дате
    List<Notification> findByStatusOrderByCreatedAtDesc(NotificationStatus status);

    //Использование @Query (JPQL)
    @Query("SELECT n FROM Notification n WHERE n.status = :status AND n.channel = :channel")
    List<Notification> findByStatusAndChannelCustom(@Param("status") NotificationStatus status,
                                                    @Param("channel") NotificationChannel channel);

    // Native SQL запрос
    @Query(value = "SELECT * FROM notifications WHERE status = :status AND channel = :channel",
            nativeQuery = true)
    List<Notification> findNativeByStatusAndChannel(@Param("status") String status,
                                                    @Param("channel") String channel);

    @Query("SELECT n FROM Notification n WHERE n.recipient.id = :recipientId AND n.status = :status")
    List<Notification> findByRecipientIdAndStatus(@Param("recipientId") Long recipientId, @Param("status") NotificationStatus status);
}