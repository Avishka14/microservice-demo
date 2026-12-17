package com.eventflow.userservice.controller;

import com.eventflow.userservice.dto.UserDTO;
import com.eventflow.userservice.model.User;
import com.eventflow.userservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/create")
    public ResponseEntity<String> createUser(
            @RequestBody UserDTO userDTO) {

        String createdEvent = userService.createUser(userDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdEvent);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteUser(
            @RequestParam Long id) {

        String createdEvent = userService.deleteAnUser(id);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdEvent);
    }

    @GetMapping("/validate")
    public ResponseEntity<UserDTO> validateUserByMobile(
            @RequestParam Long mobile
    ){
        return ResponseEntity.ok(userService.validateUserByMobile(mobile));

    }


}
