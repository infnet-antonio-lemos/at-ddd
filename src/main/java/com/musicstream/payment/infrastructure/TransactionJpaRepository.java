package com.musicstream.payment.infrastructure;

import com.musicstream.payment.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

/**
 * Repositorio Spring Data JPA para o Aggregate {@link Transaction}.
 */
public interface TransactionJpaRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findBySubscriber_ValueAndOccurredAtAfter(String subscriberValue, Instant since);
}
