package com.musicstream.subscription.infrastructure;

import com.musicstream.payment.application.AuthorizationResult;
import com.musicstream.payment.application.AuthorizeTransactionCommand;
import com.musicstream.payment.application.AuthorizeTransactionService;
import com.musicstream.payment.domain.Merchant;
import com.musicstream.shared.domain.SubscriberId;
import com.musicstream.shared.domain.Violation;
import com.musicstream.subscription.domain.Plan;
import com.musicstream.subscription.domain.PlanBilling;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementacao da porta {@link PlanBilling} (Partnership entre Assinatura e Pagamento).
 * Traduz a cobranca do plano em um comando de autorizacao de transacao e devolve as eventuais
 * violacoes antifraude para o servico de assinatura decidir.
 */
@Component
@RequiredArgsConstructor
public class PlanBillingAdapter implements PlanBilling {

    private static final Merchant MUSIC_STREAM = Merchant.of("MusicStream");

    private final AuthorizeTransactionService authorizeTransaction;

    @Override
    public List<Violation> chargeForPlan(SubscriberId subscriber, Plan plan) {
        AuthorizationResult result = authorizeTransaction.authorize(
                new AuthorizeTransactionCommand(subscriber, plan.monthlyPrice(), MUSIC_STREAM));
        return result.violations();
    }
}
