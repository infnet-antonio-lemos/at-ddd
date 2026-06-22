# Music Stream — API de Streaming de Música com Antifraude (DDD + Spring Boot)

API REST de um serviço de streaming de música (estilo Spotify) modelada com **Domain-Driven
Design**. O coração das regras de negócio é um **autorizador de transações antifraude**
extensível, integrado às operações de conta, assinatura, favoritos e playlists.

## Stack

- Java 21, Spring Boot 3.3, Spring Web, Spring Data JPA, Bean Validation
- Lombok, banco em memória **H2**
- Build: Maven

## Como rodar

```bash
mvn spring-boot:run
# ou
mvn clean package && java -jar target/music-stream-antifraud-1.0.0.jar
```

- API em `http://localhost:8080`
- Console H2 em `http://localhost:8080/h2-console`
  (JDBC URL `jdbc:h2:mem:musicstream`, usuário `sa`, sem senha)

Os exemplos de cada operação (incluindo os cenários que disparam cada violação) estão em
[`requests.http`](requests.http).

## Operações (Parte 1) — endpoints REST

| Operação | Método e rota |
|----------|---------------|
| Criação de conta | `POST /accounts` |
| Registrar cartão | `POST /accounts/{subscriberId}/credit-card` |
| Ativar cartão | `PUT /accounts/{subscriberId}/credit-card/activation` |
| Assinatura | `POST /subscriptions` |
| Autorização de transação | `POST /transactions` |
| Favoritar músicas | `POST /favorites` |
| Playlist | `POST /playlists`, `POST /playlists/{id}/songs` |

Transações e assinaturas respondem com o estado (`APROVADA`/`RECUSADA`/`ATIVADA`) e uma
lista `violations` — vazia quando aprovado.

## Regras de antifraude (Parte 2)

| Regra | Código de violação |
|-------|--------------------|
| Usuário pode ter somente um plano ativo | `plano-ativo-duplicado` |
| Usuário deve ter um cartão de crédito válido | `cartao-invalido` |
| Nenhuma transação aceita com cartão não ativo | `cartao-nao-ativo` |
| Não mais de 3 transações em 2 minutos | `alta-frequencia-pequeno-intervalo` |
| Não mais de 2 transações semelhantes (valor + comerciante) em 2 minutos | `transacao-duplicada` |

## Desenho DDD

Quatro **Bounded Contexts** (`account`, `subscription`, `payment`, `music`) e um
**Shared Kernel** (`shared`). Cada contexto segue as camadas
`domain` → `application` → `infrastructure` → `interfaces`. Detalhes do **Context Mapping**
(Customer-Supplier, Partnership, Anticorruption Layer) e da Linguagem Ubíqua em
[`docs/context-map.md`](docs/context-map.md). Os **diagramas** (domínio/subdomínios,
bounded contexts, context map e aggregates) estão em [`docs/diagrams.md`](docs/diagrams.md).

Princípios aplicados:

- **Domínio rico:** comportamento e invariantes vivem nos Aggregates
  (`Account.activateCreditCard()`, `Subscription.activate()`, `Transaction.isSimilarTo()`,
  `Playlist.addSong()`), não em serviços anêmicos.
- **Intention-Revealing Interfaces:** portas com nomes que revelam intenção
  (`AuthorizationRule.evaluate`, `AccountLookup.exists`, `SubscriberDirectory.locate`,
  `PlanBilling.chargeForPlan`).
- **Open/Closed (SOLID):** o Domain Service `TransactionAuthorizer` recebe
  `List<AuthorizationRule>` por injeção; novas regras entram como novos `@Component`,
  sem alterar código existente.
- **Repository Pattern:** interface (porta) no domínio; Spring Data JPA na infraestrutura,
  conectados por um `*RepositoryAdapter`. O domínio não depende do framework de persistência.
- **Aggregates, Value Objects e Domain Services** explicitamente modelados
  (`Money`, `Merchant`, `Song`, `SubscriberId`, `Violation`, `CardSnapshot`).
