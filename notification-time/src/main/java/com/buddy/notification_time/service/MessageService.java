package com.buddy.notification_time.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import com.buddy.notification_time.dto.MessageRequest;

@Service
public class MessageService {

    @Autowired
    public SimpMessagingTemplate simpleMessageTemplate;

    public void sendMessageToUser(MessageRequest messageRequest) {

        simpleMessageTemplate.convertAndSendToUser(
            messageRequest.userName(),
            "/queue/messages",
            messageRequest.message()
        );
    }
    }
