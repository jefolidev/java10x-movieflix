package com.ijson.movieflix.mapper;

import com.ijson.movieflix.controllers.request.StreamingRequest;
import com.ijson.movieflix.controllers.response.StreamingResponse;
import com.ijson.movieflix.entities.Streaming;
import lombok.experimental.UtilityClass;

@UtilityClass
public class StreamingMapper {
    public static Streaming toStreaming(StreamingRequest streamingRequest) {
        return Streaming
                .builder()
                .name(streamingRequest.name())
                .build();
    }

    public static StreamingResponse toResponse(Streaming streaming) {
        return StreamingResponse
                .builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .build();
    }
}
