package com.musicstream.account.interfaces;

import com.musicstream.account.domain.Account;
import jakarta.validation.constraints.NotBlank;

/**
 * DTOs de entrada e saida do contexto de Conta. Mantem o Aggregate isolado da borda HTTP.
 */
public final class AccountDtos {

    private AccountDtos() {
    }

    public record OpenAccountRequest(
            @NotBlank(message = "holderName e obrigatorio") String holderName) {
    }

    public record RegisterCardRequest(
            @NotBlank(message = "number e obrigatorio") String number,
            @NotBlank(message = "cardHolderName e obrigatorio") String cardHolderName) {
    }

    public record AccountResponse(
            String subscriberId,
            String holderName,
            CardView creditCard) {

        public static AccountResponse from(Account account) {
            CardView card = account.getCreditCard() == null
                    ? null
                    : new CardView(
                    maskNumber(account.getCreditCard().getNumber()),
                    account.getCreditCard().getHolderName(),
                    account.getCreditCard().getStatus().name(),
                    account.getCreditCard().isValid());
            return new AccountResponse(
                    account.getId().getValue(),
                    account.getHolderName(),
                    card);
        }

        private static String maskNumber(String number) {
            if (number == null || number.length() < 4) {
                return "****";
            }
            return "**** **** **** " + number.substring(number.length() - 4);
        }
    }

    public record CardView(
            String maskedNumber,
            String holderName,
            String status,
            boolean valid) {
    }
}
