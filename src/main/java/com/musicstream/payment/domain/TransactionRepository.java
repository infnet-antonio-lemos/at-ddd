package com.musicstream.payment.domain;

import com.musicstream.shared.domain.SubscriberId;

import java.time.Instant;
import java.util.List;

/**
 * Porta de persistencia do Aggregate {@link Transaction} (Padrao Repository).
 * Expoe a consulta de transacoes recentes que alimenta as regras de janela temporal.
 */
public interface TransactionRepository {

    Transaction save(Transaction transaction);

    /**
     * Transacoes do assinante ocorridas a partir de {@code since} (limite inferior da janela),
     * usadas pelas regras de alta frequencia e transacao duplicada.
     */
    List<Transaction> findRecent(SubscriberId subscriber, Instant since);
}
