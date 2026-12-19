package com.ijson.movieflix.controllers;

import com.ijson.movieflix.config.TokenService;
import com.ijson.movieflix.controllers.request.LoginRequest;
import com.ijson.movieflix.controllers.request.UserRequest;
import com.ijson.movieflix.controllers.response.LoginResponse;
import com.ijson.movieflix.controllers.response.UserResponse;
import com.ijson.movieflix.entities.User;
import com.ijson.movieflix.mapper.UserMapper;
import com.ijson.movieflix.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest request) {
        User savedUser = userService.register(UserMapper.toUser(request));

        return ResponseEntity
                .status(201)
                .body(UserMapper.toResponse(savedUser));
    };

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login (@RequestBody LoginRequest request){
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(request.email(), request.password());

        Authentication auth = authenticationManager.authenticate(authenticationToken);
        User user = (User) auth.getPrincipal();

        String token = tokenService.generateToken(user);

        return ResponseEntity.ok(new LoginResponse(token));
    }
}
