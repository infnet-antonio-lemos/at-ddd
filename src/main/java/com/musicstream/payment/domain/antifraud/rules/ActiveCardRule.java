package com.musicstream.payment.domain.antifraud.rules;

import com.musicstream.payment.domain.antifraud.AuthorizationContext;
import com.musicstream.payment.domain.antifraud.AuthorizationRule;
import com.musicstream.shared.domain.Violation;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Regra: nenhuma transacao deve ser aceita quando o cartao nao esta ativo.
 */
@Component
public class ActiveCardRule implements AuthorizationRule {

    static final String CODE = "cartao-nao-ativo";

    @Override
    public Optional<Violation> evaluate(AuthorizationContext context) {
        if (context.card().active()) {
            return Optional.empty();
        }
        return Optional.of(Violation.of(CODE, "O cartao de credito nao esta ativo"));
    }
}
