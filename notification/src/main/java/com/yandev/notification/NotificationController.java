package com.yandev.notification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user-notification")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;
    
    @GetMapping(path = "/{userId}")
    public NotificationResponse isUserNotification(@PathVariable("userId") Long userId){
        boolean isNotificationUser =  this.notificationService.isNotificationUser(userId);
        log.info("user created succefully : {}", userId);
        return new NotificationResponse(isNotificationUser);
    }
}
