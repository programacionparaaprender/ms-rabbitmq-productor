package com.programacionpa.app.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_NAME = "eventos-deportivos";

    @Bean
    public TopicExchange deportesExchange() {
        // Durabilidad: true, Auto-delete: false
        return new TopicExchange(EXCHANGE_NAME);
    }
}