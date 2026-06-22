package com.musicstream.music.infrastructure;

import com.musicstream.music.domain.FavoriteList;
import com.musicstream.music.domain.FavoriteRepository;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adapta a porta de dominio {@link FavoriteRepository} ao Spring Data JPA.
 */
@Component
@RequiredArgsConstructor
public class FavoriteRepositoryAdapter implements FavoriteRepository {

    private final FavoriteJpaRepository jpaRepository;

    @Override
    public FavoriteList save(FavoriteList favoriteList) {
        return jpaRepository.save(favoriteList);
    }

    @Override
    public Optional<FavoriteList> findByOwner(SubscriberId owner) {
        return jpaRepository.findByOwner_Value(owner.getValue());
    }
}
