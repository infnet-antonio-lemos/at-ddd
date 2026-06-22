package com.musicstream.payment.infrastructure;

import com.musicstream.account.domain.Account;
import com.musicstream.account.domain.AccountRepository;
import com.musicstream.payment.domain.antifraud.CardSnapshot;
import com.musicstream.payment.domain.antifraud.CardStatusProvider;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Anticorruption Layer entre Pagamento e Conta. Le o Aggregate de Conta (contexto upstream)
 * e traduz o cartao para o {@link CardSnapshot} usado pelas regras antifraude, impedindo que
 * o modelo de Conta vaze para o dominio de Pagamento.
 */
@Component
@RequiredArgsConstructor
public class AccountCardStatusAdapter implements CardStatusProvider {

    private final AccountRepository accounts;

    @Override
    public CardSnapshot statusOf(SubscriberId subscriber) {
        return accounts.findById(subscriber)
                .map(this::translate)
                .orElseGet(CardSnapshot::none);
    }

    private CardSnapshot translate(Account account) {
        return new CardSnapshot(
                account.getCreditCard() != null,
                account.hasValidCreditCard(),
                account.hasActiveCreditCard());
    }
}
