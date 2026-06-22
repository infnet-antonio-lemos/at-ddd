package com.musicstream.subscription.infrastructure;

import com.musicstream.shared.domain.SubscriberId;
import com.musicstream.subscription.domain.Subscription;
import com.musicstream.subscription.domain.SubscriptionRepository;
import com.musicstream.subscription.domain.SubscriptionStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Adapta a porta de dominio {@link SubscriptionRepository} ao Spring Data JPA.
 */
@Component
@RequiredArgsConstructor
public class SubscriptionRepositoryAdapter implements SubscriptionRepository {

    private final SubscriptionJpaRepository jpaRepository;

    @Override
    public Subscription save(Subscription subscription) {
        return jpaRepository.save(subscription);
    }

    @Override
    public boolean hasActivePlan(SubscriberId subscriber) {
        return jpaRepository.existsBySubscriber_ValueAndStatus(
                subscriber.getValue(), SubscriptionStatus.ATIVA);
    }

    @Override
    public List<Subscription> findBySubscriber(SubscriberId subscriber) {
        return jpaRepository.findBySubscriber_Value(subscriber.getValue());
    }
}
