package com.musicstream.music.domain;

import java.util.Optional;

/**
 * Porta de persistencia do Aggregate {@link Playlist} (Padrao Repository).
 */
public interface PlaylistRepository {

    Playlist save(Playlist playlist);

    Optional<Playlist> findById(Long id);
}
