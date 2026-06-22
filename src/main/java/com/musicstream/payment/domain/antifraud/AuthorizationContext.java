package com.musicstream.payment.domain.antifraud;

import com.musicstream.payment.domain.Transaction;

import java.util.List;

/**
 * Value Object imutavel com tudo que as regras antifraude precisam para decidir:
 * a transacao candidata, o estado do cartao e o historico recente do assinante
 * (ja filtrado pela janela de 2 minutos na camada de aplicacao).
 */
public record AuthorizationContext(
        Transaction candidate,
        CardSnapshot card,
        List<Transaction> recentTransactions) {

    public AuthorizationContext {
        recentTransactions = List.copyOf(recentTransactions);
    }

    public int recentCount() {
        return recentTransactions.size();
    }

    public long countRecentSimilarTo(Transaction transaction) {
        return recentTransactions.stream()
                .filter(transaction::isSimilarTo)
                .count();
    }
}
