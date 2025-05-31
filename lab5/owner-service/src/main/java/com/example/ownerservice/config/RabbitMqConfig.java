package com.example.ownerservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    public static final String OWNER_QUEUE = "owner.queue";
    public static final String OWNER_EXCHANGE = "owner.exchange";
    public static final String OWNER_ROUTING_KEY = "owner.routingKey";

    @Bean
    public Queue ownerQueue() {
        return new Queue(OWNER_QUEUE);
    }

    @Bean
    public DirectExchange ownerExchange() {
        return new DirectExchange(OWNER_EXCHANGE);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(ownerQueue()).to(ownerExchange()).with(OWNER_ROUTING_KEY);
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
