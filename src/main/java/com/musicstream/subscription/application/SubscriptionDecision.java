package com.musicstream.subscription.application;

import com.musicstream.subscription.domain.Subscription;
import com.musicstream.shared.domain.Violation;

import java.util.List;
import java.util.Optional;

/**
 * Resultado do caso de uso de assinatura: a assinatura criada (quando aprovada) e a lista de
 * violacoes de regra de negocio. Lista vazia significa que o plano foi ativado com sucesso.
 */
public record SubscriptionDecision(Subscription subscription, List<Violation> violations) {

    public static SubscriptionDecision approved(Subscription subscription) {
        return new SubscriptionDecision(subscription, List.of());
    }

    public static SubscriptionDecision rejected(List<Violation> violations) {
        return new SubscriptionDecision(null, List.copyOf(violations));
    }

    public boolean isApproved() {
        return violations.isEmpty();
    }

    public Optional<Subscription> subscriptionIfApproved() {
        return Optional.ofNullable(subscription);
    }
}
