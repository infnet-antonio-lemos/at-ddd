package com.musicstream.account.application;

import com.musicstream.account.domain.Account;
import com.musicstream.account.domain.AccountRepository;
import com.musicstream.shared.domain.ResourceNotFoundException;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servico de aplicacao do contexto de Conta. Orquestra os casos de uso de
 * criacao de conta e ciclo de vida do cartao, delegando as regras ao Aggregate.
 */
@Service
@RequiredArgsConstructor
public class AccountApplicationService {

    private final AccountRepository accounts;

    @Transactional
    public Account openAccount(String holderName) {
        return accounts.save(Account.open(holderName));
    }

    @Transactional
    public Account registerCreditCard(SubscriberId subscriberId, String number, String cardHolderName) {
        Account account = require(subscriberId);
        account.registerCreditCard(number, cardHolderName);
        return accounts.save(account);
    }

    @Transactional
    public Account activateCreditCard(SubscriberId subscriberId) {
        Account account = require(subscriberId);
        account.activateCreditCard();
        return accounts.save(account);
    }

    @Transactional(readOnly = true)
    public Account findAccount(SubscriberId subscriberId) {
        return require(subscriberId);
    }

    private Account require(SubscriberId subscriberId) {
        return accounts.findById(subscriberId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Conta nao encontrada: " + subscriberId));
    }
}
