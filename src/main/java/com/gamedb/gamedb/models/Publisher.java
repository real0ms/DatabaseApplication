package com.gamedb.gamedb.models;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Publisher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;
    private String headquarters;

    @OneToMany(mappedBy = "publisher", cascade = CascadeType.ALL)
    private List<Game> games;

    public Publisher() {}
    public Publisher(String name, String headquarters) {
        this.name = name; this.headquarters = headquarters;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getHeadquarters() { return headquarters; }
    public void setHeadquarters(String headquarters) { this.headquarters = headquarters; }
}
