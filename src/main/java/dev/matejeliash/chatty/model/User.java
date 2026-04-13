package dev.matejeliash.chatty.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
    private String username; // this is also ID
    private boolean isLogged;
}
