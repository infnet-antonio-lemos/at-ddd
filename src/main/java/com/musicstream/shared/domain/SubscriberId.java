package com.musicstream.shared.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

/**
 * Identidade ubiqua de um assinante, compartilhada pelos bounded contexts (Shared Kernel).
 * Value Object imutavel: dois SubscriberId com o mesmo valor sao iguais.
 */
@Embeddable
@Getter
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SubscriberId implements Serializable {

    @Column(name = "subscriber_id", nullable = false, updatable = false)
    private String value;

    private SubscriberId(String value) {
        this.value = value;
    }

    public static SubscriberId newId() {
        return new SubscriberId(UUID.randomUUID().toString());
    }

    public static SubscriberId of(String value) {
        if (value == null || value.isBlank()) {
            throw new DomainException("Identificador de assinante nao pode ser vazio");
        }
        return new SubscriberId(value.trim());
    }

    @Override
    public String toString() {
        return value;
    }
}
