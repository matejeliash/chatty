package dev.matejeliash.chatty.controller;

import dev.matejeliash.chatty.model.Message;
import dev.matejeliash.chatty.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ChatController {

    private final MessageService messageService;
    private SimpMessagingTemplate messagingTemplate;

    public ChatController (MessageService messageService,SimpMessagingTemplate messagingTemplate){
        this.messagingTemplate  = messagingTemplate;
        this.messageService = messageService;
    }


    // websocket endpoint that handles message sending
    @MessageMapping("/chat")
    public void processMessage(@Payload Message message) {

        Message savedMessage = messageService.save(message);

        // this specified recipient with path /user/{username}/queue/messages
        messagingTemplate.convertAndSendToUser(
                message.getReceiverUsername(),
                "/queue/messages",
                savedMessage
        );
    }

    // REST GET, get all messages between two users
    @GetMapping("/messages/{senderUsername}/{receiverUsername}")
    public ResponseEntity<List<Message>> findChatMessage(
            @PathVariable("senderUsername") String senderUsername,
            @PathVariable("receiverUsername") String receiverUsername
    ){
        return ResponseEntity.ok(messageService.findAllMessages(senderUsername,receiverUsername));
    }

}
