package com.musicstream.payment.domain.antifraud.rules;

import com.musicstream.payment.domain.antifraud.AuthorizationContext;
import com.musicstream.payment.domain.antifraud.AuthorizationRule;
import com.musicstream.shared.domain.Violation;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Regra: nao deve haver mais de 3 transacoes em um intervalo de 2 minutos.
 * A janela de 2 minutos e aplicada na camada de aplicacao ao montar o historico recente;
 * havendo 3 transacoes na janela, a candidata (a 4a) e recusada.
 */
@Component
public class HighFrequencySmallIntervalRule implements AuthorizationRule {

    static final String CODE = "alta-frequencia-pequeno-intervalo";
    static final int MAX_TRANSACTIONS_IN_WINDOW = 3;

    @Override
    public Optional<Violation> evaluate(AuthorizationContext context) {
        if (context.recentCount() < MAX_TRANSACTIONS_IN_WINDOW) {
            return Optional.empty();
        }
        return Optional.of(Violation.of(CODE,
                "Mais de 3 transacoes em um intervalo de 2 minutos"));
    }
}
