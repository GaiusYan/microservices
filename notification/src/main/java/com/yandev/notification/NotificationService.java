package com.yandev.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;

    public boolean isNotificationUser(Long userId){
        this.notificationRepository.save(
                Notification.builder()
                        .userId(userId)
                        .dateSent(LocalDate.now())
                        .typeNotification(TypeNotification.EMAIL)
                        .message("création d'un compte utilisateur")
                        .build()
        );
        return false;
    }
}
