package com.noelnp.quizgame.repository;

import com.noelnp.quizgame.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}
