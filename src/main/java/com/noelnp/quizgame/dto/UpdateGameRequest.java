package com.noelnp.quizgame.dto;

import com.noelnp.quizgame.enums.GameCategory;
import com.noelnp.quizgame.enums.GameDifficulty;

public record UpdateGameRequest(GameCategory gameCategory, GameDifficulty gameDifficulty) {}
