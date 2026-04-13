package dev.matejeliash.chatty.config;


import org.springframework.http.server.ServerHttpRequest;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.support.DefaultHandshakeHandler;

import java.security.Principal;
import java.util.Map;

// we use this so we can tie message to user
// we use this so we do not need Spring security
public class UserHandshakeHandler extends DefaultHandshakeHandler {

    @Override
    protected Principal determineUser(ServerHttpRequest request,
                                      WebSocketHandler wsHandler,
                                      Map<String, Object> attributes) {
        // extract username attribute
        // this will replace default UserPrincipal security id
        return () -> (String) attributes.get("username");
    }
}