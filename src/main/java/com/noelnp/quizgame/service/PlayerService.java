package com.noelnp.quizgame.service;

import com.noelnp.quizgame.dto.PlayerDto;
import com.noelnp.quizgame.model.Player;
import com.noelnp.quizgame.repository.PlayerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerDto register(PlayerDto playerDto) {
        Player player = new Player();
        player.setName(playerDto.name());
        player.setAvatarId(playerDto.avatarId());
        player.setPlayerSeat(playerDto.playerSeat());

        Player saved = playerRepository.save(player);

        return new PlayerDto(saved.getId(), saved.getName(), saved.getAvatarId(), saved.getPlayerSeat());

    }
}
