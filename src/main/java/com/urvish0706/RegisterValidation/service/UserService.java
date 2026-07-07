package com.urvish0706.RegisterValidation.service;

import com.urvish0706.RegisterValidation.model.UserEntity;
import com.urvish0706.RegisterValidation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public ResponseEntity<UserEntity> addUser(UserEntity user){

        userRepository.save(user);

        return ResponseEntity.ok(user);
    }

    public Boolean isUserExist(String email){
        return userRepository.existsByEmail(email);
    }

}
