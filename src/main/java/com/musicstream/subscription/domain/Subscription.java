package com.musicstream.subscription.domain;

import com.musicstream.shared.domain.SubscriberId;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Aggregate Root do contexto de Assinatura. Representa o vinculo de um assinante a um plano
 * e protege a invariante de ciclo de vida (ativacao/cancelamento). A regra de "um unico plano
 * ativo" e coordenada pelo servico de aplicacao consultando o repositorio.
 */
@Entity
@Table(name = "subscriptions")
@Getter
@EqualsAndHashCode(of = "id")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private SubscriberId subscriber;

    @Enumerated(EnumType.STRING)
    private Plan plan;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;

    private Instant activatedAt;

    private Subscription(SubscriberId subscriber, Plan plan, Instant activatedAt) {
        this.subscriber = subscriber;
        this.plan = plan;
        this.status = SubscriptionStatus.ATIVA;
        this.activatedAt = activatedAt;
    }

    public static Subscription activate(SubscriberId subscriber, Plan plan, Instant activatedAt) {
        return new Subscription(subscriber, plan, activatedAt);
    }

    public void cancel() {
        this.status = SubscriptionStatus.CANCELADA;
    }

    public boolean isActive() {
        return status == SubscriptionStatus.ATIVA;
    }
}
