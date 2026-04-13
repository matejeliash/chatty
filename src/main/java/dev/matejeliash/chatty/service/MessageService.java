package dev.matejeliash.chatty.service;

import dev.matejeliash.chatty.model.Message;
import dev.matejeliash.chatty.repository.ChatRoomRepository;
import dev.matejeliash.chatty.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MessageService {

    private final ChatRoomService chatRoomService;
    private final MessageRepository messageRepository;

    public MessageService(ChatRoomService chatRoomService, MessageRepository messageRepository){
        this.messageRepository = messageRepository;
        this.chatRoomService = chatRoomService;
    }

    public Message save(Message message){

        // this will write charId to message
        // chatroom  will be created if this is the first message between users
        Optional<String> chatId = chatRoomService.getChatRoomId(
                message.getSenderUsername(),
                message.getReceiverUsername()
        );
        chatId.ifPresent(message::setChatId);
        return messageRepository.save(message);

    }

    public List<Message> findAllMessages(String senderUsername, String receiverUsername){
        Optional<String> charIdOptional = chatRoomService.getChatRoomId(senderUsername,receiverUsername);

        if(charIdOptional.isPresent()){
            System.out.println(charIdOptional.get());
            return messageRepository.findByChatId(charIdOptional.get());
        }else{
            return new ArrayList<>(); // chatroom does not exist
        }


    }

}
