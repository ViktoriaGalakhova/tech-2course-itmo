package com.example.petservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    public static final String PET_QUEUE = "pet.queue";
    public static final String PET_EXCHANGE = "pet.exchange";
    public static final String PET_ROUTING_KEY = "pet.routingKey";

    @Bean
    public Queue petQueue() {
        return new Queue(PET_QUEUE);
    }

    @Bean
    public DirectExchange petExchange() {
        return new DirectExchange(PET_EXCHANGE);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(petQueue()).to(petExchange()).with(PET_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter());
        return template;
    }
}
