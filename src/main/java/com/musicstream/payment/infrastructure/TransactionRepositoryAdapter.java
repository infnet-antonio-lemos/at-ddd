package com.musicstream.payment.infrastructure;

import com.musicstream.payment.domain.Transaction;
import com.musicstream.payment.domain.TransactionRepository;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

/**
 * Adapta a porta de dominio {@link TransactionRepository} ao Spring Data JPA.
 */
@Component
@RequiredArgsConstructor
public class TransactionRepositoryAdapter implements TransactionRepository {

    private final TransactionJpaRepository jpaRepository;

    @Override
    public Transaction save(Transaction transaction) {
        return jpaRepository.save(transaction);
    }

    @Override
    public List<Transaction> findRecent(SubscriberId subscriber, Instant since) {
        return jpaRepository.findBySubscriber_ValueAndOccurredAtAfter(subscriber.getValue(), since);
    }
}
