package com.example.TestBackendJava.controllers;

import com.example.TestBackendJava.services.UserService;
import com.google.gson.Gson;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    final static Gson gson = new Gson();
    @GetMapping("/users")
    public ResponseEntity<?> getUsers() {
        return new ResponseEntity<>(gson.toJson(new UserService().getUser()), HttpStatus.OK);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getUsers(@PathVariable Long userId) {
        try {
            return new ResponseEntity<>(gson.toJson(new UserService().getUser(userId)), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
}
