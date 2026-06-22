package com.musicstream.payment.domain;

import com.musicstream.shared.domain.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Value Object que identifica o comerciante de uma transacao. A igualdade por nome e usada
 * pela regra de transacao duplicada (mesmo valor e mesmo comerciante).
 */
@Embeddable
@Getter
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Merchant {

    @Column(name = "merchant")
    private String name;

    private Merchant(String name) {
        this.name = name;
    }

    public static Merchant of(String name) {
        if (name == null || name.isBlank()) {
            throw new DomainException("Comerciante e obrigatorio");
        }
        return new Merchant(name.trim());
    }

    @Override
    public String toString() {
        return name;
    }
}
