package com.musicstream.subscription.domain;

import com.musicstream.shared.domain.SubscriberId;

import java.util.List;

/**
 * Porta de persistencia do Aggregate {@link Subscription} (Padrao Repository).
 */
public interface SubscriptionRepository {

    Subscription save(Subscription subscription);

    boolean hasActivePlan(SubscriberId subscriber);

    List<Subscription> findBySubscriber(SubscriberId subscriber);
}
