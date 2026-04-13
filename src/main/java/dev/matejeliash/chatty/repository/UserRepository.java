package dev.matejeliash.chatty.repository;

import dev.matejeliash.chatty.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// in memory object that holds reference to map in memory
@Repository
public class UserRepository {

    public UserRepository(){
    }


    private final Map<String, User> users = new ConcurrentHashMap<>();

    // this is also save and login
    public void saveUser(User user) {
        users.put(user.getUsername(), user);
    }

    public void logout(User user) {
        user.setLogged(false);
        users.put(user.getUsername(), user);
    }

    public Optional<User> findByUsername(String  username ){
        User user = users.get(username);
        if (user!=null){
            return Optional.of(user);
        }else{
            return Optional.empty();
        }

    }


    public List<User> findAllLogged() {
        return users.values()
                    .stream()
                    .filter(User::isLogged)
                    .toList();


    }
}
