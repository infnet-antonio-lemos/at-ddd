package com.musicstream.music.domain;

import com.musicstream.shared.domain.SubscriberId;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

/**
 * Aggregate Root das musicas favoritas de um assinante. Garante a invariante de unicidade
 * (uma musica favoritada nao se repete) via semantica de conjunto.
 */
@Entity
@Table(name = "favorite_lists")
@Getter
@EqualsAndHashCode(of = "id")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FavoriteList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private SubscriberId owner;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "favorite_songs", joinColumns = @JoinColumn(name = "favorite_list_id"))
    private Set<Song> songs = new HashSet<>();

    private FavoriteList(SubscriberId owner) {
        this.owner = owner;
    }

    public static FavoriteList startFor(SubscriberId owner) {
        return new FavoriteList(owner);
    }

    public void favorite(Song song) {
        songs.add(song);
    }
}
