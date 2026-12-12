package com.ijson.movieflix.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "movie")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column()
    private double rating;

    @Column()
    private String description;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToMany // Muitas para muitas
    @JoinTable(name = "movie_category", // Nome da tabela intermediaria
    joinColumns = @JoinColumn(name = "movie_id"), // Nome da primeira coluna (referente ao primeiro nome, 'movie') "relacionadora"
    inverseJoinColumns = @JoinColumn(name = "category_id")) // Nome da segunda coluna (referente ao segundo nome, 'category)
    private List<Category> categories;

    @ManyToMany
    @JoinTable(name = "movie_streaming",
    joinColumns = @JoinColumn(name = "movie_id"),
    inverseJoinColumns = @JoinColumn(name = "streaming_id"))
    private List<Streaming> streaming;
}
