package com.musicstream.subscription.infrastructure;

import com.musicstream.subscription.domain.Subscription;
import com.musicstream.subscription.domain.SubscriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio Spring Data JPA para o Aggregate {@link Subscription}.
 */
public interface SubscriptionJpaRepository extends JpaRepository<Subscription, Long> {

    boolean existsBySubscriber_ValueAndStatus(String subscriberValue, SubscriptionStatus status);

    List<Subscription> findBySubscriber_Value(String subscriberValue);
}
