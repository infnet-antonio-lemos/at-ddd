package com.musicstream.payment.interfaces;

import com.musicstream.payment.application.AuthorizationResult;
import com.musicstream.payment.application.AuthorizeTransactionCommand;
import com.musicstream.payment.application.AuthorizeTransactionService;
import com.musicstream.payment.domain.Merchant;
import com.musicstream.payment.interfaces.TransactionDtos.AuthorizeTransactionRequest;
import com.musicstream.payment.interfaces.TransactionDtos.TransactionResponse;
import com.musicstream.shared.domain.Money;
import com.musicstream.shared.domain.SubscriberId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint REST da operacao de Autorizacao de transacao. Retorna o estado (APROVADA/RECUSADA)
 * e a lista de violacoes antifraude.
 */
@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final AuthorizeTransactionService authorizeTransaction;

    @PostMapping
    public ResponseEntity<TransactionResponse> authorize(
            @Valid @RequestBody AuthorizeTransactionRequest request) {
        AuthorizationResult result = authorizeTransaction.authorize(new AuthorizeTransactionCommand(
                SubscriberId.of(request.subscriberId()),
                Money.of(request.amount()),
                Merchant.of(request.merchant())));
        return ResponseEntity.ok(TransactionResponse.from(result));
    }
}
