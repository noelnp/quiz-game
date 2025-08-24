package com.noelnp.quizgame.model;

import com.noelnp.quizgame.enums.GameCategory;
import com.noelnp.quizgame.enums.GameDifficulty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Game {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean isActive;

    private GameDifficulty gameDifficulty;

    private GameCategory gameCategory;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("playerSeat ASC")
    private List<Player> players = new ArrayList<>();

    @org.hibernate.annotations.CreationTimestamp
    @Column(nullable = false, updatable = false)
    private java.time.Instant createdAt;

    @org.hibernate.annotations.UpdateTimestamp
    @Column(nullable = false)
    private java.time.Instant updatedAt;

}
