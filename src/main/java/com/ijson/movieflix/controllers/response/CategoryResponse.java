package com.ijson.movieflix.controllers.response;

import lombok.Builder;

@Builder
public record CategoryResponse(Long id, String name) {
}
