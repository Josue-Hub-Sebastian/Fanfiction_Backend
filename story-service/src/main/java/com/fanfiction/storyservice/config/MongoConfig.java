package com.fanfiction.storyservice.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.core.MongoTemplate;

// @Configuration
//ESTO NO LO NECESITAS SI ESTAS EN LOCAL PERO SI ESTAS LEVANTANDO NO ME HACKEES MI CUENTA P 
public class MongoConfig {

    private static final String URI = 
        "EMOTIZA PIDEME LA URL P";

    @Bean
    public MongoClient mongoClient() {
        ConnectionString connectionString = new ConnectionString(URI);
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connectionString)
                .build();
        return MongoClients.create(settings);
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoClient mongoClient) {
        return new MongoTemplate(mongoClient, "pideme url");
    }
}