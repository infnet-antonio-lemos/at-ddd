package com.musicstream.music.infrastructure;

import com.musicstream.account.domain.Account;
import com.musicstream.account.domain.AccountRepository;
import com.musicstream.music.domain.MusicSubscriber;
import com.musicstream.music.domain.SubscriberDirectory;
import com.musicstream.shared.domain.SubscriberId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Anticorruption Layer entre Musica e Conta. Traduz o Aggregate {@link Account} para o conceito
 * proprio {@link MusicSubscriber}, evitando que o modelo de Conta vaze para o contexto de Musica.
 */
@Component
@RequiredArgsConstructor
public class AccountSubscriberDirectoryAdapter implements SubscriberDirectory {

    private final AccountRepository accounts;

    @Override
    public Optional<MusicSubscriber> locate(SubscriberId subscriber) {
        return accounts.findById(subscriber).map(this::translate);
    }

    private MusicSubscriber translate(Account account) {
        return new MusicSubscriber(account.getId(), account.getHolderName());
    }
}
