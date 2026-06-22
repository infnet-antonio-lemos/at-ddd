package com.musicstream.payment.domain.antifraud;

/**
 * Read model do cartao visto pelo contexto de Pagamento (Anticorruption Layer sobre Conta).
 * Traduz o estado do cartao do contexto de Conta para apenas o que as regras antifraude precisam,
 * evitando que o Aggregate de Conta vaze para dentro do dominio de Pagamento.
 */
public record CardSnapshot(boolean registered, boolean valid, boolean active) {

    public static CardSnapshot none() {
        return new CardSnapshot(false, false, false);
    }
}
