package com.appricot.alpha.controller;

import com.appricot.alpha.flow.model.LoginRequest;
import com.appricot.alpha.flow.model.User;
import com.appricot.alpha.flow.service.UserAuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/v1")
public class AuthController {
    @Autowired
    UserAuthenticationService userAuthenticationService;

    @PostMapping("/signup")
    public ResponseEntity<User> signUp(@RequestBody User user) {
        System.out.println("signup");
        if ( userAuthenticationService.addUser(user))
        return ResponseEntity.ok(user);
        else return ResponseEntity.badRequest().build();
    }

    @GetMapping("/getUser")
    public ResponseEntity<User> getUser(@RequestParam String username) {
        return ResponseEntity.ok(userAuthenticationService.getUser(username));
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest loginRequest) {
        boolean isAuthenticated = userAuthenticationService.authenticateUser(loginRequest.getUsername(), loginRequest.getPassword());
        if (isAuthenticated) {
            User user = userAuthenticationService.getUser(loginRequest.getUsername());
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(401).build(); // Unauthorized
        }
    }
}
