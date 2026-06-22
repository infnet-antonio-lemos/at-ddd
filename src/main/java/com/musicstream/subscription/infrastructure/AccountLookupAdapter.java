package com.musicstream.subscription.infrastructure;

import com.musicstream.account.domain.AccountRepository;
import com.musicstream.shared.domain.SubscriberId;
import com.musicstream.subscription.domain.AccountLookup;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Implementacao da porta {@link AccountLookup} (Customer-Supplier de Assinatura para Conta).
 * Consulta o repositorio do contexto de Conta sem expor seu Aggregate ao dominio de Assinatura.
 */
@Component
@RequiredArgsConstructor
public class AccountLookupAdapter implements AccountLookup {

    private final AccountRepository accounts;

    @Override
    public boolean exists(SubscriberId subscriber) {
        return accounts.existsById(subscriber);
    }
}
