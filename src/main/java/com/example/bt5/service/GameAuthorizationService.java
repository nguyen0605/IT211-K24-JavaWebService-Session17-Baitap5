package com.example.bt5.service;

import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service("gameAuthorizationService")
public class GameAuthorizationService {

    private static final Set<UUID> AVAILABLE_GAMES = Set.of(
            UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"),
            UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb")
    );

    public boolean canPlay(String username, UUID gameId) {
        return username != null && AVAILABLE_GAMES.contains(gameId);
    }

    public boolean canComment(String username, UUID gameId) {
        return canPlay(username, gameId);
    }

    public boolean canModerateGame(String username, UUID gameId) {
        return username != null && AVAILABLE_GAMES.contains(gameId);
    }
}
