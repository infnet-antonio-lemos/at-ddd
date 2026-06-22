package com.musicstream.payment.application;

import com.musicstream.payment.domain.Transaction;
import com.musicstream.shared.domain.Violation;

import java.util.List;
import java.util.Optional;

/**
 * Resultado da autorizacao: a transacao persistida quando aprovada e a lista de violacoes.
 * Lista vazia significa transacao aprovada e registrada.
 */
public record AuthorizationResult(Transaction transaction, List<Violation> violations) {

    public static AuthorizationResult approved(Transaction transaction) {
        return new AuthorizationResult(transaction, List.of());
    }

    public static AuthorizationResult rejected(List<Violation> violations) {
        return new AuthorizationResult(null, List.copyOf(violations));
    }

    public boolean isApproved() {
        return violations.isEmpty();
    }

    public Optional<Transaction> transactionIfApproved() {
        return Optional.ofNullable(transaction);
    }
}
