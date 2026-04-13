package dev.matejeliash.chatty.config;


import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import java.util.Map;

// this intercepts during websocket handshake
// it extracts username and stores it
public class UserHandshakeInterceptor implements HandshakeInterceptor {

    @Override
    public boolean beforeHandshake(ServerHttpRequest request,
                                   ServerHttpResponse response,
                                   WebSocketHandler wsHandler,
                                   Map<String, Object> attributes) {

        // read query from url like ?username
        String query = request.getURI().getQuery();

        if (query != null && query.contains("username=")) {
            String username = query.split("username=")[1];
            attributes.put("username", username);
        }

        // must be true, otherwise handler in chain will not be run
        return true;
    }

    // just override method, no need to change
    @Override
    public void afterHandshake(ServerHttpRequest request,
                               ServerHttpResponse response,
                               WebSocketHandler wsHandler,
                               Exception exception) {}
}