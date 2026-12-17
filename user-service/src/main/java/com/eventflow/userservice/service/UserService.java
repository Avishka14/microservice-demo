package com.eventflow.userservice.service;

import com.eventflow.userservice.dto.UserDTO;
import com.eventflow.userservice.model.User;
import com.eventflow.userservice.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String createUser(UserDTO userDTO){

        User user = new User();
        user.setName(userDTO.getName());
        user.setMobile(userDTO.getMobile());
        userRepository.save(user);
        return "Save Success";

    }

    public String deleteAnUser(Long id){
        Optional<User> user = userRepository.findById(id);
        User ActualUser = user.get();
        userRepository.delete(ActualUser);
        return "Delete Success";
    }

    public List<UserDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(users -> UserDTO.builder()
                        .id(users.getId())
                        .name(users.getName())
                        .mobile(users.getMobile())
                        .build())
                .toList();
    }

    public UserDTO validateUserByMobile(Long mobile){
        Optional<User> optionalUser =  userRepository.findByMobile(mobile);
        User user = optionalUser.get();
        UserDTO dto = new UserDTO();
        dto.setMobile(user.getMobile());
        dto.setId(user.getId());
        dto.setName(user.getName());
        return dto;
    }



}
