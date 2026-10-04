package org.example.userservice.service;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.userservice.dto.UserRequest;
import org.example.userservice.dto.UserResponse;
import org.example.userservice.model.User;
import org.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository ;

    public UserResponse register(@Valid UserRequest userRequest) {

        if(userRepository.existsByEmail(userRequest.getEmail())) {
            throw new RuntimeException("Email already exists !") ;
        }

        User user = new User() ;
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());

        User savedUser = userRepository.save(user) ;
        return mapFromUserToUserResponse(savedUser) ;
    }

    public UserResponse getUserProfile(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found !")) ;
        return mapFromUserToUserResponse(user) ;
    }

    public Boolean existsByUserId(String userId) {
        log.info("Calling User Validation API for userId: {}", userId);
        return userRepository.existsById(userId) ;
    }

    // MAPPERS
    public UserResponse mapFromUserToUserResponse(User user) {
        UserResponse userResponse = new UserResponse() ;
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setPassword(user.getPassword());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());
        return userResponse ;
    }
}
