package com.musicstream.music.interfaces;

import com.musicstream.music.application.PlaylistApplicationService;
import com.musicstream.music.domain.Playlist;
import com.musicstream.music.interfaces.MusicDtos.AddSongRequest;
import com.musicstream.music.interfaces.MusicDtos.CreatePlaylistRequest;
import com.musicstream.music.interfaces.MusicDtos.PlaylistResponse;
import com.musicstream.shared.domain.SubscriberId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoints REST da operacao de Playlist: criar playlist e adicionar musicas.
 */
@RestController
@RequestMapping("/playlists")
@RequiredArgsConstructor
public class PlaylistController {

    private final PlaylistApplicationService playlistService;

    @PostMapping
    public ResponseEntity<PlaylistResponse> create(
            @Valid @RequestBody CreatePlaylistRequest request) {
        Playlist playlist = playlistService.createPlaylist(
                SubscriberId.of(request.subscriberId()), request.name());
        return ResponseEntity.status(HttpStatus.CREATED).body(PlaylistResponse.from(playlist));
    }

    @PostMapping("/{playlistId}/songs")
    public ResponseEntity<PlaylistResponse> addSong(
            @PathVariable Long playlistId,
            @Valid @RequestBody AddSongRequest request) {
        Playlist playlist = playlistService.addSong(playlistId, request.songId(), request.title());
        return ResponseEntity.ok(PlaylistResponse.from(playlist));
    }
}
