package com.noelnp.quizgame.dto;

import com.noelnp.quizgame.enums.GameCategory;
import com.noelnp.quizgame.enums.GameDifficulty;

public record GameDto (GameCategory gameCategory, GameDifficulty gameDifficulty) {}
