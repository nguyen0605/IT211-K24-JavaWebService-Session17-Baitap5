package com.example.bt5.controller;

import com.example.bt5.service.GameAuthorizationService;
import java.util.UUID;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class GameController {

    @GetMapping("/games")
    @Secured({"ROLE_PLAYER", "ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String browseGames() {
        return "Danh sách game đang sẵn sàng cho người dùng đã đăng nhập.";
    }

    @PostMapping("/games/{gameId}/play")
    @PreAuthorize("hasAnyRole('PLAYER','GAME_MODERATOR','ADMIN') and @gameAuthorizationService.canPlay(authentication.name, #gameId)")
    public String playGame(@PathVariable UUID gameId) {
        return "Người chơi đã vào game " + gameId + ".";
    }

    @PutMapping("/moderator/games/{gameId}")
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String updateGame(@PathVariable UUID gameId) {
        return "Game " + gameId + " đã được cập nhật bởi bộ phận kiểm duyệt.";
    }

    @DeleteMapping("/moderator/games/{gameId}")
    @PreAuthorize("hasAnyRole('GAME_MODERATOR','ADMIN') and @gameAuthorizationService.canModerateGame(authentication.name, #gameId)")
    public String deleteGame(@PathVariable UUID gameId) {
        return "Game " + gameId + " đã được xóa khỏi hệ thống.";
    }
}
