package com.musicstream.subscription.application;

import com.musicstream.shared.domain.ResourceNotFoundException;
import com.musicstream.shared.domain.SubscriberId;
import com.musicstream.shared.domain.Violation;
import com.musicstream.subscription.domain.AccountLookup;
import com.musicstream.subscription.domain.Plan;
import com.musicstream.subscription.domain.PlanBilling;
import com.musicstream.subscription.domain.Subscription;
import com.musicstream.subscription.domain.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.util.List;

/**
 * Servico de aplicacao do contexto de Assinatura. Coordena a regra "um unico plano ativo",
 * confirma a conta via Customer-Supplier ({@link AccountLookup}) e dispara a cobranca
 * antifraude via Partnership ({@link PlanBilling}) antes de ativar a assinatura.
 */
@Service
@RequiredArgsConstructor
public class SubscribeService {

    /** Violacao: o assinante ja possui um plano ativo (so e permitido um). */
    static final String ACTIVE_PLAN_ALREADY_EXISTS = "plano-ativo-duplicado";

    private final SubscriptionRepository subscriptions;
    private final AccountLookup accountLookup;
    private final PlanBilling planBilling;
    private final Clock clock;

    @Transactional
    public SubscriptionDecision subscribe(SubscriberId subscriber, Plan plan) {
        if (!accountLookup.exists(subscriber)) {
            throw new ResourceNotFoundException("Conta nao encontrada: " + subscriber);
        }

        if (subscriptions.hasActivePlan(subscriber)) {
            return SubscriptionDecision.rejected(List.of(Violation.of(
                    ACTIVE_PLAN_ALREADY_EXISTS,
                    "O assinante ja possui um plano ativo")));
        }

        List<Violation> billingViolations = planBilling.chargeForPlan(subscriber, plan);
        if (!billingViolations.isEmpty()) {
            return SubscriptionDecision.rejected(billingViolations);
        }

        Subscription subscription = subscriptions.save(
                Subscription.activate(subscriber, plan, clock.instant()));
        return SubscriptionDecision.approved(subscription);
    }
}
