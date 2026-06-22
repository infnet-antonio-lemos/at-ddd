package com.musicstream.account.infrastructure;

import com.musicstream.account.domain.Account;
import com.musicstream.shared.domain.SubscriberId;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio Spring Data JPA para o Aggregate {@link Account}.
 * Detalhe de infraestrutura: nao e exposto ao dominio diretamente.
 */
public interface AccountJpaRepository extends JpaRepository<Account, SubscriberId> {
}
