package com.musicstream.shared.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Value Object monetario imutavel. Encapsula o valor e garante a invariante de nao-negatividade,
 * evitando que regras de negocio precisem repetir validacoes de moeda.
 * A igualdade e por valor (compareTo), e nao por escala, de modo que 7 e 7.00 sao iguais
 * mesmo apos recarga do banco — essencial para a regra de transacao duplicada.
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Money {

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    private Money(BigDecimal amount) {
        this.amount = amount;
    }

    public static Money of(BigDecimal amount) {
        if (amount == null) {
            throw new DomainException("Valor monetario nao pode ser nulo");
        }
        if (amount.signum() < 0) {
            throw new DomainException("Valor monetario nao pode ser negativo");
        }
        return new Money(amount.stripTrailingZeros());
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Money money)) {
            return false;
        }
        return amount.compareTo(money.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros());
    }

    @Override
    public String toString() {
        return amount.toPlainString();
    }
}
