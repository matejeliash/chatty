# Option 3 - Chatty

Create a simple web application which provides a very simple chat service, let's call this application 'chatty'.
Users of chatty are able to:
- see the list of currently connected users (via web-ui/provided API),
- select a single user and have a conversation with him/her.

## How to run

With script:
```bash
  chmod +x run.sh
  ./run.sh
```

With maven:
```bash
./mvnw spring-boot:run

```

And then open browser on http://localhost:8080 in multiple instances.


###  REST API

- **GET `/messages/{senderUsername}/{receiverUsername}`**  
  Returns the full chat history between two users.

- **GET `/users`**  
  Returns a list of currently active users.



###  WebSocket API 

#### Send (client → server)

- **`/app/chat`**  
  Used to send a chat message to another user. The client sends a `Message` object.

- **`/app/user.login`**  
  Used when a user logs into the system. The client sends a `User` object.

- **`/app/user.logout`**  
  Used when a user logs out. The client sends a `User` object.

---

#### Receive (server → client)

- **`/user/queue/messages`**  
  Sends private messages to a specific user. The payload is a `Message` object.

- **`/topic/users`**  
  Broadcasts user status updates (login/logout events) to all connected clients. The payload is a `User`.




