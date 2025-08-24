package com.noelnp.quizgame.service;

import com.noelnp.quizgame.enums.GameCategory;
import com.noelnp.quizgame.enums.GameDifficulty;
import com.noelnp.quizgame.model.Game;
import com.noelnp.quizgame.repository.GameRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GameService {

    private final GameRepository gameRepository;

    public Game createEmptyGame() {
        Game game = new Game();
        Game saved = gameRepository.save(game);

        return saved;

    }
}
