package com.gamedb.gamedb.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.*;

@Entity
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The validation rules are now properly attached to the ONLY title variable
    @NotBlank(message = "Title cannot be empty!")
    @Column(nullable = false)
    private String title;

    // The validation rules are now properly attached to the ONLY genre variable
    @NotBlank(message = "Genre cannot be empty!")
    private String genre;

    @NotNull(message = "You must select a valid Publisher!")
    @ManyToOne
    @JoinColumn(name = "publisher_id", nullable = false)
    private Publisher publisher;

    public Game() {}
    public Game(String title, String genre, Publisher publisher) {
        this.title = title; this.genre = genre; this.publisher = publisher;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public Publisher getPublisher() { return publisher; }
    public void setPublisher(Publisher publisher) { this.publisher = publisher; }
}
