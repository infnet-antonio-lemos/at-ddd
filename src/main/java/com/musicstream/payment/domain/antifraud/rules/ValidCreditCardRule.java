package com.musicstream.payment.domain.antifraud.rules;

import com.musicstream.payment.domain.antifraud.AuthorizationContext;
import com.musicstream.payment.domain.antifraud.AuthorizationRule;
import com.musicstream.shared.domain.Violation;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Regra: o assinante deve ter um cartao de credito valido para transacionar.
 */
@Component
public class ValidCreditCardRule implements AuthorizationRule {

    static final String CODE = "cartao-invalido";

    @Override
    public Optional<Violation> evaluate(AuthorizationContext context) {
        if (context.card().valid()) {
            return Optional.empty();
        }
        return Optional.of(Violation.of(CODE, "O assinante nao possui um cartao de credito valido"));
    }
}
