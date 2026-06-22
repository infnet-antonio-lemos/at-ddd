package com.musicstream.music.domain;

import com.musicstream.shared.domain.SubscriberId;

import java.util.Optional;

/**
 * Porta de persistencia do Aggregate {@link FavoriteList} (Padrao Repository).
 */
public interface FavoriteRepository {

    FavoriteList save(FavoriteList favoriteList);

    Optional<FavoriteList> findByOwner(SubscriberId owner);
}
