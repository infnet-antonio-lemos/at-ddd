package com.musicstream.music.domain;

import com.musicstream.shared.domain.DomainException;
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
 * Aggregate Root de uma playlist. E dono das musicas que contem e protege a invariante de
 * nao permitir musicas duplicadas.
 */
@Entity
@Table(name = "playlists")
@Getter
@EqualsAndHashCode(of = "id")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private SubscriberId owner;

    private String name;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "playlist_songs", joinColumns = @JoinColumn(name = "playlist_id"))
    private Set<Song> songs = new HashSet<>();

    private Playlist(SubscriberId owner, String name) {
        this.owner = owner;
        this.name = name;
    }

    public static Playlist create(SubscriberId owner, String name) {
        if (name == null || name.isBlank()) {
            throw new DomainException("Nome da playlist e obrigatorio");
        }
        return new Playlist(owner, name.trim());
    }

    public void addSong(Song song) {
        songs.add(song);
    }
}
