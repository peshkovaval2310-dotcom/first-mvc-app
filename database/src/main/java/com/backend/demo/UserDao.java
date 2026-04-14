package com.backend.demo;

import java.util.Optional;

public class UserDao {
    public Optional<User> findById(Long id){
        User user = new User();
        user.setName("Vala");
        return Optional.of(user);
    }
}
