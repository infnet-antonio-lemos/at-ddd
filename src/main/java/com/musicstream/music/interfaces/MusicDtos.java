package com.musicstream.music.interfaces;

import com.musicstream.music.domain.FavoriteList;
import com.musicstream.music.domain.Playlist;
import com.musicstream.music.domain.Song;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

/**
 * DTOs do contexto de Musica (favoritos e playlists).
 */
public final class MusicDtos {

    private MusicDtos() {
    }

    public record FavoriteSongRequest(
            @NotBlank(message = "subscriberId e obrigatorio") String subscriberId,
            @NotBlank(message = "songId e obrigatorio") String songId,
            @NotBlank(message = "title e obrigatorio") String title) {
    }

    public record CreatePlaylistRequest(
            @NotBlank(message = "subscriberId e obrigatorio") String subscriberId,
            @NotBlank(message = "name e obrigatorio") String name) {
    }

    public record AddSongRequest(
            @NotBlank(message = "songId e obrigatorio") String songId,
            @NotBlank(message = "title e obrigatorio") String title) {
    }

    public record SongView(String songId, String title) {

        public static SongView from(Song song) {
            return new SongView(song.getSongId(), song.getTitle());
        }

        public static List<SongView> fromAll(java.util.Collection<Song> songs) {
            return songs.stream().map(SongView::from).toList();
        }
    }

    public record FavoriteListResponse(String subscriberId, List<SongView> songs) {

        public static FavoriteListResponse from(FavoriteList favoriteList) {
            return new FavoriteListResponse(
                    favoriteList.getOwner().getValue(),
                    SongView.fromAll(favoriteList.getSongs()));
        }
    }

    public record PlaylistResponse(Long id, String subscriberId, String name, List<SongView> songs) {

        public static PlaylistResponse from(Playlist playlist) {
            return new PlaylistResponse(
                    playlist.getId(),
                    playlist.getOwner().getValue(),
                    playlist.getName(),
                    SongView.fromAll(playlist.getSongs()));
        }
    }
}
