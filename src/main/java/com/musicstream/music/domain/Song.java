package com.musicstream.music.domain;

import com.musicstream.shared.domain.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Value Object que identifica uma musica do catalogo simulado. A identidade e o {@code songId};
 * a igualdade por songId garante que favoritos e playlists nao contenham duplicatas.
 */
@Embeddable
@Getter
@EqualsAndHashCode(of = "songId")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Song {

    @Column(name = "song_id")
    private String songId;

    @Column(name = "song_title")
    private String title;

    private Song(String songId, String title) {
        this.songId = songId;
        this.title = title;
    }

    public static Song of(String songId, String title) {
        if (songId == null || songId.isBlank()) {
            throw new DomainException("Identificador da musica e obrigatorio");
        }
        if (title == null || title.isBlank()) {
            throw new DomainException("Titulo da musica e obrigatorio");
        }
        return new Song(songId.trim(), title.trim());
    }
}
