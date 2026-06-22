# Context Map — Streaming de Música com Antifraude

O domínio foi decomposto em **quatro Bounded Contexts**, cada um com sua própria
Linguagem Ubíqua e modelo. A comunicação entre contextos acontece **apenas por portas
(interfaces)** definidas na camada de domínio/aplicação do contexto consumidor e
implementadas na infraestrutura — nenhum contexto referencia o Aggregate de outro
diretamente.

```
            (Customer-Supplier)            (Anticorruption Layer)
 Conta  ───────────────────────►  Assinatura          Música ──────────► Conta
   ▲                                   │                  (SubscriberDirectory → MusicSubscriber)
   │ (Customer-Supplier / ACL)         │ (Partnership)
   │                                   ▼
 Pagamento ◄────────────────────  Pagamento
 (CardStatusProvider → CardSnapshot)   (PlanBilling → AuthorizeTransaction)
```

## Bounded Contexts

| Contexto | Responsabilidade | Aggregate Root | Linguagem Ubíqua |
|----------|------------------|----------------|------------------|
| **Conta** | Identidade do assinante e ciclo de vida do cartão | `Account` (+ `CreditCard`) | conta, titular, cartão, ativar |
| **Assinatura** | Planos e a regra "um único plano ativo" | `Subscription` | plano, assinar, ativa, cancelada |
| **Pagamento** | Autorização de transações + regras antifraude | `Transaction` | transação, comerciante, violação, autorizar |
| **Música** | Favoritar músicas e montar playlists | `Playlist`, `FavoriteList` | música, favoritar, playlist |

## Relacionamentos (Context Mapping)

1. **Assinatura → Conta — Customer-Supplier.**
   Assinatura (downstream/cliente) só precisa confirmar que a conta existe. Depende da porta
   `subscription.domain.AccountLookup`, implementada por `AccountLookupAdapter` sobre o
   repositório de Conta (upstream/fornecedor).

2. **Assinatura ↔ Pagamento — Partnership.**
   Assinar um plano dispara a autorização de uma transação de cobrança. Os contextos evoluem
   juntos: a porta `subscription.domain.PlanBilling` (impl. `PlanBillingAdapter`) delega ao
   `AuthorizeTransactionService` de Pagamento; as violações antifraude voltam para Assinatura
   decidir se ativa o plano.

3. **Pagamento → Conta — Customer-Supplier com Anticorruption Layer.**
   As regras de cartão precisam do estado do cartão, que pertence à Conta. A porta
   `payment.domain.antifraud.CardStatusProvider` é implementada por `AccountCardStatusAdapter`,
   que **traduz** o `Account`/`CreditCard` para o read model local `CardSnapshot`
   (registered/valid/active), impedindo que o modelo de Conta vaze para Pagamento.

4. **Música → Conta — Anticorruption Layer.**
   Música valida o assinante antes de favoritar/criar playlist. A porta
   `music.domain.SubscriberDirectory` é implementada por `AccountSubscriberDirectoryAdapter`,
   que traduz o `Account` para o conceito próprio `MusicSubscriber`.

## Shared Kernel

Pequeno núcleo compartilhado, estável e sem regras de um contexto específico:
`SubscriberId` (identidade ubíqua do assinante), `Money`, `Violation` e as exceções base.

## Regras de negócio antifraude (Linguagem Ubíqua → código)

| Regra (enunciado) | `Violation.code` | Onde é aplicada |
|-------------------|------------------|-----------------|
| Um único plano ativo | `plano-ativo-duplicado` | `SubscribeService` (Assinatura) |
| Cartão de crédito válido | `cartao-invalido` | `ValidCreditCardRule` (Pagamento) |
| Cartão não ativo | `cartao-nao-ativo` | `ActiveCardRule` (Pagamento) |
| Mais de 3 transações em 2 min | `alta-frequencia-pequeno-intervalo` | `HighFrequencySmallIntervalRule` |
| Mais de 2 transações semelhantes em 2 min | `transacao-duplicada` | `DuplicatedTransactionRule` |

As 4 regras de transação implementam `AuthorizationRule` e são injetadas como
`List<AuthorizationRule>` no Domain Service `TransactionAuthorizer`. **Adicionar uma nova
regra = adicionar uma nova classe `@Component`** — nenhum código existente muda (Open/Closed).
