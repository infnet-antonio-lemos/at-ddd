package com.musicstream.music.application;

import com.musicstream.music.domain.Playlist;
import com.musicstream.music.domain.PlaylistRepository;
import com.musicstream.music.domain.Song;
import com.musicstream.music.domain.SubscriberDirectory;
import com.musicstream.shared.domain.ResourceNotFoundException;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servico de aplicacao da operacao de Playlist. Cria playlists para assinantes conhecidos (via ACL)
 * e adiciona musicas mantendo a invariante de unicidade do Aggregate.
 */
@Service
@RequiredArgsConstructor
public class PlaylistApplicationService {

    private final PlaylistRepository playlists;
    private final SubscriberDirectory subscriberDirectory;

    @Transactional
    public Playlist createPlaylist(SubscriberId subscriber, String name) {
        requireKnownSubscriber(subscriber);
        return playlists.save(Playlist.create(subscriber, name));
    }

    @Transactional
    public Playlist addSong(Long playlistId, String songId, String title) {
        Playlist playlist = playlists.findById(playlistId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Playlist nao encontrada: " + playlistId));
        playlist.addSong(Song.of(songId, title));
        return playlists.save(playlist);
    }

    private void requireKnownSubscriber(SubscriberId subscriber) {
        subscriberDirectory.locate(subscriber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Assinante nao encontrado: " + subscriber));
    }
}
