package com.musicstream.shared.web;

import com.musicstream.shared.domain.Violation;

import java.util.List;

/**
 * Representacao HTTP de uma violacao de regra de negocio, reutilizada por todos os contextos
 * que retornam violacoes (Pagamento e Assinatura).
 */
public record ViolationResponse(String code, String description) {

    public static ViolationResponse from(Violation violation) {
        return new ViolationResponse(violation.getCode(), violation.getDescription());
    }

    public static List<ViolationResponse> fromAll(List<Violation> violations) {
        return violations.stream().map(ViolationResponse::from).toList();
    }
}
