package com.kaka.kd.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {

    @KafkaListener(topics = "topic-example1", groupId = "group_id")
    public void listenToTopic(String message) {
        System.out.println("Consumed message: " + message);
    }
}
