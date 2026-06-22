package com.musicstream.shared;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

/**
 * Beans transversais. O {@link Clock} e injetado nos servicos para que o instante "agora"
 * entre pela camada de aplicacao, mantendo o dominio puro e testavel.
 */
@Configuration
public class SharedBeansConfig {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
