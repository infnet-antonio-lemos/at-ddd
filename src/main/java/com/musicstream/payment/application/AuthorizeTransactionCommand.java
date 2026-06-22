package com.musicstream.payment.application;

import com.musicstream.payment.domain.Merchant;
import com.musicstream.shared.domain.Money;
import com.musicstream.shared.domain.SubscriberId;

/**
 * Comando do caso de uso de autorizacao de transacao. Usado tanto pelo endpoint de transacoes
 * quanto pelo parceiro Assinatura (Partnership) ao cobrar um plano.
 */
public record AuthorizeTransactionCommand(SubscriberId subscriber, Money amount, Merchant merchant) {
}
