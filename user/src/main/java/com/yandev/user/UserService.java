package com.yandev.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    public void registerUser(UserRegistrationRequest userRegistrationRequest) {
        User user = User.builder()
                .username(userRegistrationRequest.getUsername())
                .password(userRegistrationRequest.getPassword())
                .email(userRegistrationRequest.getEmail())
                .createdAt(LocalDate.now())
                .build();
        User userExisting = this.userRepository.saveAndFlush(user);



        NotificationResponse notificationResponse = restTemplate.getForObject(
                "http://localhost:2026/api/v1/user-notification/{userId}",
                NotificationResponse.class,
                userExisting.getId());

        if (notificationResponse.isNotificationUser())
            throw new IllegalStateException("attention");
//        todo : send notification
    }
}
