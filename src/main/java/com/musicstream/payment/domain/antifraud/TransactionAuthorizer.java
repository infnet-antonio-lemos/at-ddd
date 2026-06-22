package com.musicstream.payment.domain.antifraud;

import com.musicstream.shared.domain.Violation;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Domain Service que aplica todas as regras antifraude a uma transacao candidata e agrega as
 * violacoes encontradas. As regras sao injetadas pelo Spring (List<AuthorizationRule>), de modo
 * que acrescentar uma nova regra nao exige qualquer alteracao neste autorizador (Open/Closed).
 */
@Service
public class TransactionAuthorizer {

    private final List<AuthorizationRule> rules;

    public TransactionAuthorizer(List<AuthorizationRule> rules) {
        this.rules = List.copyOf(rules);
    }

    public List<Violation> authorize(AuthorizationContext context) {
        return rules.stream()
                .map(rule -> rule.evaluate(context))
                .flatMap(java.util.Optional::stream)
                .toList();
    }
}
