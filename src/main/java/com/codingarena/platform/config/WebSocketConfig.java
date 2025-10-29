package com.codingarena.platform.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Simple broker for broadcasting messages to clients subscribed to "/topic"
        registry.enableSimpleBroker("/topic");
        // Prefix for messages destined for controller methods (e.g., @MessageMapping)
        registry.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // The endpoint clients use to connect to the WebSocket.
        // .withSockJS() provides fallback options for browsers that don't support WebSockets.
        registry.addEndpoint("/ws-editor").withSockJS();
    }
}