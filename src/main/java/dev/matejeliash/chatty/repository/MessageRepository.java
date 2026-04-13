package dev.matejeliash.chatty.repository;

import dev.matejeliash.chatty.model.Message;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class MessageRepository {

    // hold all saved messages during this app run
    private final Map<String, Message> savedMessages = new ConcurrentHashMap<>();

    public Message save(Message message) {
        String id = UUID.randomUUID().toString(); // create unique id
        message.setId(id);

        savedMessages.put(id, message);
        return message;
    }

    public Message findById(String id) {
        return savedMessages.get(id);
    }

    // get all messages that belong to chatroom
    public List<Message> findByChatId(String chatId){
        return savedMessages.values().stream()
                .filter(m -> m.getChatId().equals(chatId))
                .toList();
    }
}
