package dev.matejeliash.chatty.controller;

import dev.matejeliash.chatty.model.User;
import dev.matejeliash.chatty.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller

public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    // get list of all currently active users
    // !!! use only at frontend start
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllConnectedUsers() {
        return ResponseEntity.ok(userService.getAllLogged());
    }


    // websocket endpoint, that handles user login
    // when user logs in, it is broadcasted to all subs of topic
    @MessageMapping("/user.login")
    @SendTo("/topic/users")
    public User addUser(@Payload User user) {
        userService.saveUser(user);
        return user;
    }

    // websocket endpoint, that handles user logout
    // when user logs out, it is broadcasted to all subs of topic
    @MessageMapping("/user.logout")
    @SendTo("/topic/users")
    public User logout(@Payload User user) {
        userService.logout(user);
        return user;
    }


}
