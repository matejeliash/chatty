package dev.matejeliash.chatty.repository;

import dev.matejeliash.chatty.model.ChatRoom;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ChatRoomRepository {

    // keep actual chatrooms in map
    private final Map<String, ChatRoom> chatRooms = new ConcurrentHashMap<>();

    // find chatroom based on two users
    public Optional<ChatRoom> findByUsers(String userA, String userB) {
        String key = ChatRoom.buildKey(userA, userB);
        ChatRoom  savedChatRoom= chatRooms.get(key);
        if (savedChatRoom == null){
            return Optional.empty();
        }else{
            return Optional.of(savedChatRoom);
        }
    }

    // save chatroom into map , !!! add key
    public ChatRoom save(ChatRoom chatRoom) {
        String key = ChatRoom.buildKey(chatRoom.getUserA(), chatRoom.getUserB());
        chatRooms.put(key, chatRoom);
        return chatRoom;
    }





}
