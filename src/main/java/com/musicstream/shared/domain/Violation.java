package com.musicstream.shared.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Value Object que representa a violacao de uma regra de negocio de antifraude.
 * O {@code code} usa exatamente os termos da Linguagem Ubiqua do enunciado
 * (ex.: "cartao-nao-ativo"), de modo que clientes possam reagir programaticamente.
 */
@Getter
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "of")
public class Violation {

    private final String code;
    private final String description;
}
