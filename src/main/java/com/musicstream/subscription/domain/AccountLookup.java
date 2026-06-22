package com.musicstream.subscription.domain;

import com.musicstream.shared.domain.SubscriberId;

/**
 * Porta de consulta a Conta (Context Mapping: Customer-Supplier).
 * O contexto de Assinatura (downstream/cliente) depende apenas desta abstracao minima
 * para confirmar a existencia do assinante; o contexto de Conta (upstream/fornecedor)
 * fornece a implementacao na infraestrutura, sem expor seu Aggregate.
 */
public interface AccountLookup {

    boolean exists(SubscriberId subscriber);
}
