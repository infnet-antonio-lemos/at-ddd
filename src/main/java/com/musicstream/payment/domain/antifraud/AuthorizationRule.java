package com.musicstream.payment.domain.antifraud;

import com.musicstream.shared.domain.Violation;

import java.util.Optional;

/**
 * Contrato de uma regra antifraude (Intention-Revealing Interface + Open/Closed).
 * Cada regra avalia o {@link AuthorizationContext} e retorna a violacao detectada, ou vazio.
 * Novas regras entram apenas adicionando novas implementacoes — sem alterar o autorizador.
 */
public interface AuthorizationRule {

    Optional<Violation> evaluate(AuthorizationContext context);
}
