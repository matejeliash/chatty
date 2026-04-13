package dev.matejeliash.chatty.service;

import dev.matejeliash.chatty.model.ChatRoom;
import dev.matejeliash.chatty.repository.ChatRoomRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ChatRoomService {

    private final ChatRoomRepository chatRoomRepository;

    public ChatRoomService(ChatRoomRepository chatRoomRepository){
        this.chatRoomRepository = chatRoomRepository;
    }

    // return chat roomId from repo, but if does not exists we create new one
    public Optional<String> getChatRoomId(String senderUsername, String receiverUsername){

            // chatroom exists
            Optional<ChatRoom> chatRoomOptional = chatRoomRepository.findByUsers(senderUsername,receiverUsername);
            if (chatRoomOptional.isPresent()){
                return Optional.of(chatRoomOptional.get().getId());

            // we create new chatroom
            }else{
                String id  = ChatRoom.buildKey(senderUsername,receiverUsername);
                ChatRoom chatRoom = new ChatRoom(
                        id,
                        senderUsername,
                        receiverUsername
                );

                chatRoomRepository.save(chatRoom);
                return  Optional.of(id);


            }


    }


}
