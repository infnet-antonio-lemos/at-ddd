package com.musicstream.music.infrastructure;

import com.musicstream.music.domain.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio Spring Data JPA para o Aggregate {@link Playlist}.
 */
public interface PlaylistJpaRepository extends JpaRepository<Playlist, Long> {
}
