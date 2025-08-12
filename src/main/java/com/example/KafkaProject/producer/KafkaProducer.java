package com.example.KafkaProject.producer;


import com.example.KafkaProject.DTo.GameDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;


@Service
public class KafkaProducer {

    private final Logger logger  = LoggerFactory.getLogger(KafkaProducer.class);

    private final KafkaTemplate<String,GameDto> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, GameDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedRate = 1)
    public void RandomGameScore(){
        int batch = 1;
        for(int i =0;i<batch;i++){
            publishGame();
        }

    }

    public void publishGame(){
        GameDto gameDto = createGameBuilder();
        sendtoTopic(gameDto);

    }

    private GameDto createGameBuilder(){
        Random random =  new Random();
        return new GameDto(random.nextDouble(1000)+1,random.nextLong(100000)+1, LocalDateTime.now());
    }

    public void sendtoTopic(GameDto gameDto){
        logger.info(String.format("Message sent"));
        kafkaTemplate.send("game_topic",gameDto);
    }


}
