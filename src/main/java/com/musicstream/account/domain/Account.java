package com.musicstream.account.domain;

import com.musicstream.shared.domain.DomainException;
import com.musicstream.shared.domain.SubscriberId;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Aggregate Root do contexto de Conta. Concentra a identidade do assinante e o ciclo de
 * vida do seu cartao de credito, garantindo as invariantes de registro e ativacao.
 * Toda manipulacao do cartao passa por metodos de intencao explicita deste agregado.
 */
@Entity
@Table(name = "accounts")
@Getter
@EqualsAndHashCode(of = "id")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Account {

    @EmbeddedId
    private SubscriberId id;

    private String holderName;

    @Embedded
    private CreditCard creditCard;

    private Account(SubscriberId id, String holderName) {
        this.id = id;
        this.holderName = holderName;
    }

    public static Account open(String holderName) {
        if (holderName == null || holderName.isBlank()) {
            throw new DomainException("Nome do assinante e obrigatorio");
        }
        return new Account(SubscriberId.newId(), holderName.trim());
    }

    public void registerCreditCard(String number, String cardHolderName) {
        this.creditCard = CreditCard.register(number, cardHolderName);
    }

    public void activateCreditCard() {
        requireCard();
        this.creditCard = this.creditCard.activate();
    }

    public boolean hasValidCreditCard() {
        return creditCard != null && creditCard.isValid();
    }

    public boolean hasActiveCreditCard() {
        return creditCard != null && creditCard.isActive();
    }

    private void requireCard() {
        if (creditCard == null) {
            throw new DomainException("Nenhum cartao de credito registrado para esta conta");
        }
    }
}
