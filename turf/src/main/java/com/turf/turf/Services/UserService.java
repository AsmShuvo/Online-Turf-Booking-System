package com.turf.turf.Services;


import com.turf.turf.models.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private List<User> store = new ArrayList<>();

    public UserService(){
        store.add(new User(UUID.randomUUID().toString(), "ASM Shuvo", "asm@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "Abu Saleh", "abu@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "King Cobra", "king@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "Rasel Viper", "viper@gmail.com"));
    }
    public List<User> getUsers(){
        return this.store;
    }
}
