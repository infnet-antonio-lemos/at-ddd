package com.musicstream.payment.domain.antifraud.rules;

import com.musicstream.payment.domain.antifraud.AuthorizationContext;
import com.musicstream.payment.domain.antifraud.AuthorizationRule;
import com.musicstream.shared.domain.Violation;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Regra: nao deve haver mais de 2 transacoes semelhantes (mesmo valor e mesmo comerciante)
 * em um intervalo de 2 minutos. Havendo 2 semelhantes na janela, a candidata (a 3a) e recusada.
 */
@Component
public class DuplicatedTransactionRule implements AuthorizationRule {

    static final String CODE = "transacao-duplicada";
    static final long MAX_SIMILAR_IN_WINDOW = 2;

    @Override
    public Optional<Violation> evaluate(AuthorizationContext context) {
        long similar = context.countRecentSimilarTo(context.candidate());
        if (similar < MAX_SIMILAR_IN_WINDOW) {
            return Optional.empty();
        }
        return Optional.of(Violation.of(CODE,
                "Mais de 2 transacoes semelhantes em um intervalo de 2 minutos"));
    }
}
