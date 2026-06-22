package com.musicstream.account.domain;

import com.musicstream.shared.domain.SubscriberId;

import java.util.Optional;

/**
 * Porta de persistencia do Aggregate {@link Account} (Padrao Repository).
 * Reside no dominio com assinaturas que revelam a intencao; a implementacao
 * tecnica (JPA/H2) vive na camada de infraestrutura.
 */
public interface AccountRepository {

    Account save(Account account);

    Optional<Account> findById(SubscriberId id);

    boolean existsById(SubscriberId id);
}
