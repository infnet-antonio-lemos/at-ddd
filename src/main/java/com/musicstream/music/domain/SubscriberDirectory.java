package com.musicstream.music.domain;

import com.musicstream.shared.domain.SubscriberId;

import java.util.Optional;

/**
 * Porta de localizacao de assinantes (Context Mapping: Anticorruption Layer sobre Conta).
 * Entrega um {@link MusicSubscriber} traduzido, isolando o contexto de Musica do modelo de Conta.
 */
public interface SubscriberDirectory {

    Optional<MusicSubscriber> locate(SubscriberId subscriber);
}
