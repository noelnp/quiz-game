package com.noelnp.quizgame.controller;

import com.noelnp.quizgame.dto.PlayerDto;
import com.noelnp.quizgame.service.PlayerService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/players")
@AllArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping("/register")
    ResponseEntity<PlayerDto> registerUser(@RequestBody PlayerDto playerObject) {
        PlayerDto savedPlayer =  playerService.register(playerObject);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Location", "/api/users/" + savedPlayer.playerId())
                .body(savedPlayer);
    }

}
