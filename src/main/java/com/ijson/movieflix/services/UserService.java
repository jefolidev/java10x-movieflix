package com.ijson.movieflix.services;

import com.ijson.movieflix.entities.User;
import com.ijson.movieflix.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User register(User user) {
        return userRepository.save(user);
    }
}
