package com.ijson.movieflix.controllers.response;

import lombok.Builder;

@Builder
public record StreamingResponse(Long id, String name) {
}
