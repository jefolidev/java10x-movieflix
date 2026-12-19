package com.ijson.movieflix.mapper;

import com.ijson.movieflix.controllers.request.UserRequest;
import com.ijson.movieflix.controllers.response.UserResponse;
import com.ijson.movieflix.entities.User;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {
    public static UserResponse toResponse(User user) {
        return UserResponse
                .builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

    public static User toUser(UserRequest user) {
        return User
                .builder()
                .id(user.id())
                .name(user.name())
                .email(user.email())
                .password(user.password())
                .build();
    }
}
