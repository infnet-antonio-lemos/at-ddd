package com.musicstream.account.domain;

import com.musicstream.shared.domain.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Cartao de credito do assinante, modelado como entidade interna do Aggregate {@link Account}.
 * Nasce INATIVO e so pode ser usado em cobranca apos ativacao explicita.
 * Encapsula a regra de validade do numero (formato + digito verificador de Luhn).
 */
@Embeddable
@Getter
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CreditCard {

    @Column(name = "card_number")
    private String number;

    @Column(name = "card_holder")
    private String holderName;

    @Enumerated(EnumType.STRING)
    @Column(name = "card_status")
    private CardStatus status;

    private CreditCard(String number, String holderName, CardStatus status) {
        this.number = number;
        this.holderName = holderName;
        this.status = status;
    }

    /**
     * Registra um cartao recem-informado. O cartao comeca INATIVO por seguranca.
     */
    static CreditCard register(String number, String holderName) {
        String sanitized = number == null ? "" : number.replaceAll("\\s", "");
        if (holderName == null || holderName.isBlank()) {
            throw new DomainException("Nome do titular do cartao e obrigatorio");
        }
        return new CreditCard(sanitized, holderName.trim(), CardStatus.INATIVO);
    }

    CreditCard activate() {
        if (!isValid()) {
            throw new DomainException("Nao e possivel ativar um cartao invalido");
        }
        return new CreditCard(number, holderName, CardStatus.ATIVO);
    }

    public boolean isActive() {
        return status == CardStatus.ATIVO;
    }

    /**
     * Um cartao e valido quando o numero contem apenas digitos, tem comprimento
     * plausivel e satisfaz o algoritmo de Luhn.
     */
    public boolean isValid() {
        if (number == null || !number.matches("\\d{13,19}")) {
            return false;
        }
        return passesLuhn(number);
    }

    private static boolean passesLuhn(String digits) {
        int sum = 0;
        boolean doubleDigit = false;
        for (int i = digits.length() - 1; i >= 0; i--) {
            int value = digits.charAt(i) - '0';
            if (doubleDigit) {
                value *= 2;
                if (value > 9) {
                    value -= 9;
                }
            }
            sum += value;
            doubleDigit = !doubleDigit;
        }
        return sum % 10 == 0;
    }
}
