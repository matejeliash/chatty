package dev.matejeliash.chatty.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class Message {
    private String id;
    private String chatId; // message is tied to chatroom
    private String senderUsername; // here order matters so we have sender and receiver
    private String receiverUsername;
    private String text;

    public  Message(String chatId,String senderUsername,String receiverUsername,String text){
        this.chatId = chatId;
        this.senderUsername = senderUsername;
        this.receiverUsername = receiverUsername;
        this.text= text;
    }

    public  Message(String senderUsername,String receiverUsername,String text){
        this.senderUsername = senderUsername;
        this.receiverUsername = receiverUsername;
        this.text= text;
    }

}
