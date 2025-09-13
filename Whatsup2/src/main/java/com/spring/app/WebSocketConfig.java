package com.spring.app;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws").withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.setApplicationDestinationPrefixes("/app");
        registry.enableSimpleBroker("/topic");
    }
}

//@EnableWebSocketMessageBroker is used to enable our WebSocket server.
//We implement WebSocketMessageBrokerConfigurer interface and provide implementation for some of its methods to configure the websocket connection.
//WebSocket=it established communication between channels like client and server.
//STOMP=STOMP stands for Simple Text Oriented Messaging Protocol.It is a messaging protocol that defines the format and rules for data exchange.