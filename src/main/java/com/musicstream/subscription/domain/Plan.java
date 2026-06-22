package com.musicstream.subscription.domain;

import com.musicstream.shared.domain.Money;

import java.math.BigDecimal;

/**
 * Planos oferecidos pelo streaming, com o preco mensal cobrado na assinatura.
 * Faz parte da Linguagem Ubiqua do contexto de Assinatura.
 */
public enum Plan {

    FREE(BigDecimal.ZERO),
    PREMIUM(new BigDecimal("19.90")),
    FAMILY(new BigDecimal("29.90"));

    private final BigDecimal price;

    Plan(BigDecimal price) {
        this.price = price;
    }

    public Money monthlyPrice() {
        return Money.of(price);
    }
}
