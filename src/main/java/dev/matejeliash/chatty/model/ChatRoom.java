package dev.matejeliash.chatty.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
// this allows us to tie conversation of two users so we can find messages
// and load them from repo
public class ChatRoom {
    private String id;
    private String userA;
    private String userB;


    public static String buildKey(String usernameA, String username2) {
        // this will allow us to always create same key for two same usernames
        if (usernameA.compareTo(username2) > 0) {
            String temp = usernameA;
            usernameA = username2;
            username2 = temp;
        }
        return usernameA + "-" + username2;
    }

}
