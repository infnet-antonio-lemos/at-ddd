package com.musicstream.music.domain;

import com.musicstream.shared.domain.SubscriberId;

/**
 * Conceito de assinante proprio do contexto de Musica. E o modelo traduzido pela
 * Anticorruption Layer a partir da Conta, contendo apenas o que a Musica precisa conhecer.
 */
public record MusicSubscriber(SubscriberId id, String displayName) {
}
