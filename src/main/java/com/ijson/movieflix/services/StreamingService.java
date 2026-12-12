package com.ijson.movieflix.services;

import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.entities.Streaming;
import com.ijson.movieflix.repositories.StreamingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StreamingService {
    private final StreamingRepository streamingRepository;

    public Streaming create(Streaming category) {
        return streamingRepository.save(category);
    };

    public List<Streaming> findAll() {
        return streamingRepository.findAll();
    };

    public Optional<Streaming> findById(Long id) {
        return streamingRepository.findById(id);
    };

    public void delete(Long id) {
        Optional<Streaming> foundCategory = streamingRepository.findById(id);

        foundCategory.ifPresent(streamingRepository::delete);
    }
}
