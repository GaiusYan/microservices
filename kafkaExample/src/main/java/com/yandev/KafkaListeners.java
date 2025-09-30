package com.yandev;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListeners {

    @KafkaListener(
            topics = "yandev",
            groupId = "yandev-group"
    )
    void listener(String data) {
        System.out.println("Received : " + data);
    }
}
