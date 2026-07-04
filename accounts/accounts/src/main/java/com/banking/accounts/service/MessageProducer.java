package com.banking.accounts.service;


import com.banking.accounts.dto.MessagingDto;
import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MessageProducer {

    private KafkaTemplate<String, MessagingDto> kafkaTemplate;

    public void publish(MessagingDto messageDto){
        kafkaTemplate.send("messages",messageDto);
    }

}
