package com.musicstream.music.infrastructure;

import com.musicstream.music.domain.Playlist;
import com.musicstream.music.domain.PlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adapta a porta de dominio {@link PlaylistRepository} ao Spring Data JPA.
 */
@Component
@RequiredArgsConstructor
public class PlaylistRepositoryAdapter implements PlaylistRepository {

    private final PlaylistJpaRepository jpaRepository;

    @Override
    public Playlist save(Playlist playlist) {
        return jpaRepository.save(playlist);
    }

    @Override
    public Optional<Playlist> findById(Long id) {
        return jpaRepository.findById(id);
    }
}
