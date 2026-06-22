package com.musicstream.music.infrastructure;

import com.musicstream.music.domain.FavoriteList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para o Aggregate {@link FavoriteList}.
 */
public interface FavoriteJpaRepository extends JpaRepository<FavoriteList, Long> {

    Optional<FavoriteList> findByOwner_Value(String ownerValue);
}
