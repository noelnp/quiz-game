package com.noelnp.quizgame.controller;

import com.noelnp.quizgame.model.Game;
import com.noelnp.quizgame.service.GameService;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/game")
@AllArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping("/new")
    public ResponseEntity<Game> createNewGame() {
        Game createdGame = gameService.createEmptyGame();
        return ResponseEntity.status(HttpStatus.CREATED).body(createdGame);

    }
}
