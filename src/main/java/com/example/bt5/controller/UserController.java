package com.example.bt5.controller;

import java.util.UUID;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UserController {

    @GetMapping("/profile/me")
    @Secured({"ROLE_PLAYER", "ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String myProfile() {
        return "Thông tin hồ sơ cá nhân của người dùng hiện tại.";
    }

    @PostMapping("/games/{gameId}/comments")
    @PreAuthorize("hasAnyRole('PLAYER','GAME_MODERATOR','ADMIN') and @gameAuthorizationService.canComment(authentication.name, #gameId)")
    public String commentOnGame(@PathVariable UUID gameId) {
        return "Bình luận cho game " + gameId + " đã được ghi nhận.";
    }

    @DeleteMapping("/admin/users/{username}")
    @Secured("ROLE_ADMIN")
    public String deleteUser(@PathVariable String username) {
        return "Tài khoản " + username + " đã bị quản trị viên xóa.";
    }

    @GetMapping("/admin/stats")
    @Secured("ROLE_ADMIN")
    public String systemStats() {
        return "Thống kê hệ thống quan trọng dành cho quản trị viên.";
    }
}
