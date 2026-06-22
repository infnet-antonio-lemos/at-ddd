package com.musicstream.payment.domain.antifraud;

import com.musicstream.shared.domain.SubscriberId;

/**
 * Porta que entrega o {@link CardSnapshot} de um assinante (Context Mapping: Customer-Supplier
 * de Pagamento para Conta, com traducao via Anticorruption Layer na infraestrutura).
 */
public interface CardStatusProvider {

    CardSnapshot statusOf(SubscriberId subscriber);
}
