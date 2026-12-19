package com.ijson.movieflix.controllers.request;

public record UserRequest(Long id, String name, String email, String password) {
}
