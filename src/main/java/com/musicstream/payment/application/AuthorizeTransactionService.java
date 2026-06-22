package com.musicstream.payment.application;

import com.musicstream.payment.domain.Transaction;
import com.musicstream.payment.domain.TransactionRepository;
import com.musicstream.payment.domain.antifraud.AuthorizationContext;
import com.musicstream.payment.domain.antifraud.CardSnapshot;
import com.musicstream.payment.domain.antifraud.CardStatusProvider;
import com.musicstream.payment.domain.antifraud.TransactionAuthorizer;
import com.musicstream.shared.domain.Violation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

/**
 * Servico de aplicacao do contexto de Pagamento. Monta o contexto de autorizacao (estado do
 * cartao + historico da janela de 2 minutos), delega a decisao ao {@link TransactionAuthorizer}
 * e so persiste a transacao quando nenhuma regra antifraude e violada.
 */
@Service
@RequiredArgsConstructor
public class AuthorizeTransactionService {

    private static final Duration WINDOW = Duration.ofMinutes(2);

    private final TransactionRepository transactions;
    private final CardStatusProvider cardStatusProvider;
    private final TransactionAuthorizer authorizer;
    private final Clock clock;

    @Transactional
    public AuthorizationResult authorize(AuthorizeTransactionCommand command) {
        Instant now = clock.instant();
        CardSnapshot card = cardStatusProvider.statusOf(command.subscriber());
        List<Transaction> recent = transactions.findRecent(command.subscriber(), now.minus(WINDOW));

        Transaction candidate = Transaction.record(
                command.subscriber(), command.amount(), command.merchant(), now);

        List<Violation> violations = authorizer.authorize(
                new AuthorizationContext(candidate, card, recent));

        if (!violations.isEmpty()) {
            return AuthorizationResult.rejected(violations);
        }
        return AuthorizationResult.approved(transactions.save(candidate));
    }
}
