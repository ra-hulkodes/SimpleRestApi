package org.restAPI.controllers;

import org.restAPI.model.UserModel;
import org.restAPI.services.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UserController {

    private UserServiceImpl service;

    public UserController(UserServiceImpl userServiceImpl) {
           this.service = userServiceImpl;
    }

    @GetMapping("/getUser/{userName}")
    public ResponseEntity<UserModel> getUser(@PathVariable("userName") String userName){
            return ResponseEntity.of(Optional.ofNullable(service.getUser(userName)));
    }

    @PostMapping("/addUser")
    public ResponseEntity<HttpStatus> createUser(@RequestBody UserModel user){
        service.addUser(user);
        return ResponseEntity.accepted().build();
    }


    @DeleteMapping("/deleteUser/{userName}")
    public ResponseEntity<HttpStatus> createUser(@PathVariable("userName") String userName){
        service.deleteUser(userName);
        return ResponseEntity.noContent().build();
    }


}
