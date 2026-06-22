package com.musicstream.payment.interfaces;

import com.musicstream.payment.application.AuthorizationResult;
import com.musicstream.payment.domain.Transaction;
import com.musicstream.shared.web.ViolationResponse;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTOs do contexto de Pagamento. A resposta expoe o estado da transacao e as violacoes.
 */
public final class TransactionDtos {

    private TransactionDtos() {
    }

    public record AuthorizeTransactionRequest(
            @NotBlank(message = "subscriberId e obrigatorio") String subscriberId,
            @NotNull(message = "amount e obrigatorio")
            @DecimalMin(value = "0.01", message = "amount deve ser maior que zero") BigDecimal amount,
            @NotBlank(message = "merchant e obrigatorio") String merchant) {
    }

    public record TransactionResponse(
            String status,
            Long transactionId,
            List<ViolationResponse> violations) {

        public static TransactionResponse from(AuthorizationResult result) {
            Transaction tx = result.transaction();
            return new TransactionResponse(
                    result.isApproved() ? "APROVADA" : "RECUSADA",
                    tx == null ? null : tx.getId(),
                    ViolationResponse.fromAll(result.violations()));
        }
    }
}
