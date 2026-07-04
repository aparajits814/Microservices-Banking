package com.banking.message.consumer;

import com.banking.message.dto.MessagingDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {

    @KafkaListener(topics = "messages")
    public void consume(MessagingDto dto) {

        System.out.println("Successfully consumed");
        System.out.println(dto);
    }

}
