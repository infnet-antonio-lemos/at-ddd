package com.musicstream.account.interfaces;

import com.musicstream.account.application.AccountApplicationService;
import com.musicstream.account.domain.Account;
import com.musicstream.account.interfaces.AccountDtos.AccountResponse;
import com.musicstream.account.interfaces.AccountDtos.OpenAccountRequest;
import com.musicstream.account.interfaces.AccountDtos.RegisterCardRequest;
import com.musicstream.shared.domain.SubscriberId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoints REST das operacoes de Conta: criacao de conta, registro e ativacao de cartao.
 */
@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountApplicationService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> openAccount(@Valid @RequestBody OpenAccountRequest request) {
        Account account = accountService.openAccount(request.holderName());
        return ResponseEntity.status(HttpStatus.CREATED).body(AccountResponse.from(account));
    }

    @PostMapping("/{subscriberId}/credit-card")
    public ResponseEntity<AccountResponse> registerCreditCard(
            @PathVariable String subscriberId,
            @Valid @RequestBody RegisterCardRequest request) {
        Account account = accountService.registerCreditCard(
                SubscriberId.of(subscriberId), request.number(), request.cardHolderName());
        return ResponseEntity.status(HttpStatus.CREATED).body(AccountResponse.from(account));
    }

    @PutMapping("/{subscriberId}/credit-card/activation")
    public ResponseEntity<AccountResponse> activateCreditCard(@PathVariable String subscriberId) {
        Account account = accountService.activateCreditCard(SubscriberId.of(subscriberId));
        return ResponseEntity.ok(AccountResponse.from(account));
    }
}
