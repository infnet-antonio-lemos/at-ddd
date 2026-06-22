package com.musicstream.subscription.domain;

import com.musicstream.shared.domain.SubscriberId;
import com.musicstream.shared.domain.Violation;

import java.util.List;

/**
 * Porta de cobranca de plano (Context Mapping: Partnership entre Assinatura e Pagamento).
 * Assinar um plano dispara a autorizacao de uma transacao de cobranca; as eventuais
 * violacoes antifraude retornam para o contexto de Assinatura decidir se ativa o plano.
 * A implementacao (infraestrutura) delega ao autorizador do contexto de Pagamento.
 */
public interface PlanBilling {

    List<Violation> chargeForPlan(SubscriberId subscriber, Plan plan);
}
