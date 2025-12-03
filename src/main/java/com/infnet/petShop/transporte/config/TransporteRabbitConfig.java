package com.infnet.petShop.transporte.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TransporteRabbitConfig {

    public static final String QUEUE_TRANSPORTE = "petshop.transporte.queue";

    @Bean
    public Queue transporteQueue() {
        return new Queue(QUEUE_TRANSPORTE, true);
    }
}