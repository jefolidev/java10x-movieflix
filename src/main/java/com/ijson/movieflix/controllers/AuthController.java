package com.ijson.movieflix.controllers;

import com.ijson.movieflix.controllers.request.UserRequest;
import com.ijson.movieflix.controllers.response.UserResponse;
import com.ijson.movieflix.entities.User;
import com.ijson.movieflix.mapper.UserMapper;
import com.ijson.movieflix.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest request) {
        User savedUser = userService.register(UserMapper.toUser(request));

        return ResponseEntity
                .status(201)
                .body(UserMapper.toResponse(savedUser));
    };
}
