package dev.matejeliash.chatty.service;

import dev.matejeliash.chatty.model.User;
import dev.matejeliash.chatty.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public void saveUser(User user){
        user.setLogged(true);
        userRepository.saveUser(user);
    }

    public void logout(User user){
        userRepository.logout(user);
//        User savedUser = userRepository.findByUsername(user.getUsername()).orElse(null);
//        if(savedUser!=null){
//            savedUser.setLogged(false);
//            userRepository.saveUser(savedUser);
//
//
//        }


    }

    public List<User> getAllLogged(){
        return userRepository.findAllLogged();
    }



}
