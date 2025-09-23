package com.yandev.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void registerUser(UserRegistrationRequest userRegistrationRequest) {
        User user = User.builder()
                .username(userRegistrationRequest.getUsername())
                .password(userRegistrationRequest.getPassword())
                .email(userRegistrationRequest.getEmail())
                .createdAt(LocalDate.now())
                .build();
        this.userRepository.save(user);
    }
}
