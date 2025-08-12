package com.example.KafkaProject;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic GameTopic(){
        return TopicBuilder.name("game_topic").build();

    }

    @Bean
    public NewTopic LeaderBoardchangeTopic(){
        return  TopicBuilder.name("leaderBoardchangeTopic").build();
    }

    @Bean
    public NewTopic LeaderBoardTopic(){
        return TopicBuilder.name("leaderBoardTopic").build();
    }

}
