package com.yandev.user;

import lombok.RequiredArgsConstructor;
import lombok.var;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import javax.management.Notification;
import java.time.LocalDate;

@Service

public class UserService {
    private final UserRepository userRepository;
    @LoadBalanced
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;
    private final RestTemplate restTemplate;

    public UserService(UserRepository userRepository, DiscoveryClient discoveryClient,  RestClient.Builder restClientBuilder, RestTemplate restTemplate) {
        this.userRepository = userRepository;
        this.discoveryClient = discoveryClient;
        this.restClient = restClientBuilder.build();
        this.restTemplate = restTemplate;
    }

    @Value("{app.notification.name}")
    private String appNotificationName;
    private static final String APP_NOTIFICATION_NAME ="notification";

    public void registerUser(UserRegistrationRequest userRegistrationRequest) {
        User user = User.builder()
                .username(userRegistrationRequest.getUsername())
                .password(userRegistrationRequest.getPassword())
                .email(userRegistrationRequest.getEmail())
                .createdAt(LocalDate.now())
                .build();
        this.userRepository.saveAndFlush(user);

        var instances = discoveryClient.getInstances(APP_NOTIFICATION_NAME);
        ServiceInstance serviceInstance = instances.get(0);


        NotificationResponse notificationResponse = restTemplate
                        .getForObject(
                                 "http://NOTIFICATION/api/v1/user-notification/" + user.getId(),
                                NotificationResponse.class,
                                user.getId());

        if (notificationResponse.isNotificationUser())
            throw new IllegalStateException("attention");
    }
}
