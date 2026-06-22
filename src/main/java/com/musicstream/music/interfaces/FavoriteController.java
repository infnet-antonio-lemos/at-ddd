package com.musicstream.music.interfaces;

import com.musicstream.music.application.FavoriteApplicationService;
import com.musicstream.music.domain.FavoriteList;
import com.musicstream.music.interfaces.MusicDtos.FavoriteListResponse;
import com.musicstream.music.interfaces.MusicDtos.FavoriteSongRequest;
import com.musicstream.shared.domain.SubscriberId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint REST da operacao de Favoritar Musicas.
 */
@RestController
@RequestMapping("/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteApplicationService favoriteService;

    @PostMapping
    public ResponseEntity<FavoriteListResponse> favorite(
            @Valid @RequestBody FavoriteSongRequest request) {
        FavoriteList favoriteList = favoriteService.favoriteSong(
                SubscriberId.of(request.subscriberId()), request.songId(), request.title());
        return ResponseEntity.ok(FavoriteListResponse.from(favoriteList));
    }
}
