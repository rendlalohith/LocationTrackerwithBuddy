package com.buddy.notification_time.config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration 
@EnableWebSocketMessageBroker 
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{
    
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws").setAllowedOrigins("http://localhost:8080","https://1xswwt75-8080.inc1.devtunnels.ms/").withSockJS();//here its message from client to server
    }
    public void configureMessageBroker(MessageBrokerRegistry registery){//https://1xswwt75-8080.inc1.devtunnels.ms/
        registery.setApplicationDestinationPrefixes("/lohithApp");//starting message from the client to server
        registery.enableSimpleBroker("/lohithTopic","/queue");//for the Distributed of messages to the all persons
        registery.setUserDestinationPrefix("/user");//for the specific user to send the data
        
    }
}
