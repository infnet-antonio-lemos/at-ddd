package com.musicstream.payment.domain;

import com.musicstream.shared.domain.Money;
import com.musicstream.shared.domain.SubscriberId;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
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
 * Aggregate Root do contexto de Pagamento. Representa uma cobranca no cartao do assinante
 * e expoe o comportamento de comparacao usado pelas regras antifraude.
 */
@Entity
@Table(name = "transactions")
@Getter
@EqualsAndHashCode(of = "id")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private SubscriberId subscriber;

    @Embedded
    @AttributeOverride(name = "amount", column = @Column(name = "amount"))
    private Money amount;

    @Embedded
    private Merchant merchant;

    private Instant occurredAt;

    private Transaction(SubscriberId subscriber, Money amount, Merchant merchant, Instant occurredAt) {
        this.subscriber = subscriber;
        this.amount = amount;
        this.merchant = merchant;
        this.occurredAt = occurredAt;
    }

    public static Transaction record(SubscriberId subscriber, Money amount, Merchant merchant, Instant occurredAt) {
        return new Transaction(subscriber, amount, merchant, occurredAt);
    }

    /**
     * Duas transacoes sao semelhantes quando tem o mesmo valor e o mesmo comerciante.
     * Base da regra de transacao duplicada.
     */
    public boolean isSimilarTo(Transaction other) {
        return amount.equals(other.amount) && merchant.equals(other.merchant);
    }
}
