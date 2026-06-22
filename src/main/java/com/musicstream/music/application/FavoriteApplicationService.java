package com.musicstream.music.application;

import com.musicstream.music.domain.FavoriteList;
import com.musicstream.music.domain.FavoriteRepository;
import com.musicstream.music.domain.Song;
import com.musicstream.music.domain.SubscriberDirectory;
import com.musicstream.shared.domain.ResourceNotFoundException;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servico de aplicacao da operacao de Favoritar Musicas. Garante (via ACL) que o assinante existe
 * antes de favoritar e mantem uma unica lista de favoritos por assinante.
 */
@Service
@RequiredArgsConstructor
public class FavoriteApplicationService {

    private final FavoriteRepository favorites;
    private final SubscriberDirectory subscriberDirectory;

    @Transactional
    public FavoriteList favoriteSong(SubscriberId subscriber, String songId, String title) {
        requireKnownSubscriber(subscriber);
        FavoriteList favoriteList = favorites.findByOwner(subscriber)
                .orElseGet(() -> FavoriteList.startFor(subscriber));
        favoriteList.favorite(Song.of(songId, title));
        return favorites.save(favoriteList);
    }

    private void requireKnownSubscriber(SubscriberId subscriber) {
        subscriberDirectory.locate(subscriber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Assinante nao encontrado: " + subscriber));
    }
}
