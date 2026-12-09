package com.appricot.alpha.flow.service;

import com.appricot.alpha.flow.Repository.UserRepository;
import com.appricot.alpha.flow.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserAuthenticationService {
    @Autowired
    UserRepository userRepository;

    public boolean authenticateUser(String username, String password){
        var user = userRepository.findByUsername(username);
        if(password.equals(user.getHashPassword())) return true;
        return false;
    }
    public boolean addUser(User user) {
        try {
            userRepository.save(user);
            return true;
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    public User getUser(String username){
        return userRepository.findByUsername(username);
    }
}
