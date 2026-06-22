package com.musicstream.account.infrastructure;

import com.musicstream.account.domain.Account;
import com.musicstream.account.domain.AccountRepository;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adapta a porta de dominio {@link AccountRepository} ao Spring Data JPA,
 * mantendo o dominio livre de dependencias de framework de persistencia.
 */
@Component
@RequiredArgsConstructor
public class AccountRepositoryAdapter implements AccountRepository {

    private final AccountJpaRepository jpaRepository;

    @Override
    public Account save(Account account) {
        return jpaRepository.save(account);
    }

    @Override
    public Optional<Account> findById(SubscriberId id) {
        return jpaRepository.findById(id);
    }

    @Override
    public boolean existsById(SubscriberId id) {
        return jpaRepository.existsById(id);
    }
}
