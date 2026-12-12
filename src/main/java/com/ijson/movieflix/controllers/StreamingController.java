package com.ijson.movieflix.controllers;

import com.ijson.movieflix.controllers.request.StreamingRequest;
import com.ijson.movieflix.controllers.response.StreamingResponse;
import com.ijson.movieflix.entities.Streaming;
import com.ijson.movieflix.mapper.StreamingMapper;
import com.ijson.movieflix.services.StreamingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/streaming")
@RequiredArgsConstructor
public class StreamingController {
    private final StreamingService streamingService;

    @PostMapping()
    public ResponseEntity<StreamingResponse> create(@RequestBody StreamingRequest request) {
        Streaming streaming = StreamingMapper.toStreaming(request);
        Streaming savedStreaming = streamingService.create(streaming);

        return ResponseEntity
                .status(201)
                .body(StreamingMapper.toResponse(savedStreaming));
    };

    @GetMapping()
    public ResponseEntity<List<StreamingResponse>> findManyStreamings() {
        List<StreamingResponse> streamings = streamingService.findAll()
                .stream()
                .map(StreamingMapper::toResponse)
                .toList();

        return ResponseEntity
                .ok()
                .body(streamings);
    };

    @GetMapping("/{id}")
    public ResponseEntity<StreamingResponse> findById(@PathVariable Long id) {
        return streamingService
                .findById(id)
                .map(streaming -> ResponseEntity.ok(StreamingMapper.toResponse(streaming)))
                .orElse(ResponseEntity.notFound().build());
    };

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        streamingService.delete(id);
        return ResponseEntity
                .ok()
                .build();
    };
}
