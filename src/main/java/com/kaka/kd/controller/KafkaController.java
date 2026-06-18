package com.kaka.kd.controller;

import com.kaka.kd.service.Producer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    Producer producer;

    @GetMapping("/getMessage")
    public void getMessageFromClient(@RequestParam("message") String message) {
        producer.sendMessage(message);
    }


}
