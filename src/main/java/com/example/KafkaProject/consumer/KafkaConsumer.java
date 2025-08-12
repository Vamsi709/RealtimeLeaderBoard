package com.example.KafkaProject.consumer;


import com.example.KafkaProject.DTo.GameDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class KafkaConsumer {

    private final Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "game_topic",  groupId = "myGroup1")
    public void consume(GameDto gameDto){
        logger.info("message consumed");
        logger.info(String.format("message -> %s",gameDto.toString()));

    }

}
