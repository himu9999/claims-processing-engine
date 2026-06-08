package com.claimsengine.claimsservice.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig {

    @Bean
    public MongoClient mongoClient() {
        // We explicitly tell the MongoDB driver exactly where to go.
        // Spring Boot is physically incapable of ignoring this Bean.
        return MongoClients.create("mongodb://admin:admin_password@localhost:27018/claims_db?authSource=admin");
    }

    @Bean
    public MongoTemplate mongoTemplate() {
        // We bind the connection specifically to our claims_db
        return new MongoTemplate(mongoClient(), "claims_db");
    }
}