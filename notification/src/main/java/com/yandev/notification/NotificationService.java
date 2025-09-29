package com.yandev.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    public NotificationService(NotificationRepository notificationRepository, DiscoveryClient discoveryClient,  RestClient.Builder restClientBuilder) {
        this.notificationRepository = notificationRepository;
        this.discoveryClient = discoveryClient;
        this.restClient = restClientBuilder.build();
    }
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
