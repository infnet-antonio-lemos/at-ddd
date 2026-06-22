package com.musicstream.subscription.interfaces;

import com.musicstream.subscription.application.SubscriptionDecision;
import com.musicstream.subscription.domain.Plan;
import com.musicstream.subscription.domain.Subscription;
import com.musicstream.shared.web.ViolationResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * DTOs do contexto de Assinatura. A resposta expoe o estado e as violacoes de regra de negocio.
 */
public final class SubscriptionDtos {

    private SubscriptionDtos() {
    }

    public record SubscribeRequest(
            @NotBlank(message = "subscriberId e obrigatorio") String subscriberId,
            @NotNull(message = "plan e obrigatorio (FREE, PREMIUM ou FAMILY)") Plan plan) {
    }

    public record SubscriptionResponse(
            String status,
            Long subscriptionId,
            String plan,
            List<ViolationResponse> violations) {

        public static SubscriptionResponse from(SubscriptionDecision decision) {
            Subscription subscription = decision.subscription();
            return new SubscriptionResponse(
                    decision.isApproved() ? "ATIVADA" : "RECUSADA",
                    subscription == null ? null : subscription.getId(),
                    subscription == null ? null : subscription.getPlan().name(),
                    ViolationResponse.fromAll(decision.violations()));
        }
    }
}
