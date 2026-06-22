package com.musicstream.subscription.interfaces;

import com.musicstream.shared.domain.SubscriberId;
import com.musicstream.subscription.application.SubscribeService;
import com.musicstream.subscription.application.SubscriptionDecision;
import com.musicstream.subscription.interfaces.SubscriptionDtos.SubscribeRequest;
import com.musicstream.subscription.interfaces.SubscriptionDtos.SubscriptionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint REST da operacao de Assinatura. Garante um unico plano ativo e dispara a cobranca
 * antifraude (Partnership) antes de ativar o plano.
 */
@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscribeService subscribeService;

    @PostMapping
    public ResponseEntity<SubscriptionResponse> subscribe(@Valid @RequestBody SubscribeRequest request) {
        SubscriptionDecision decision = subscribeService.subscribe(
                SubscriberId.of(request.subscriberId()), request.plan());
        return ResponseEntity.ok(SubscriptionResponse.from(decision));
    }
}
