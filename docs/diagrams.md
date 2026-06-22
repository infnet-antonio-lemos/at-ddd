# Diagramas de Arquitetura — Music Stream (DDD)
## 1. Domínio, Subdomínios e Shared Kernel

O **domínio** é um serviço de streaming de música. Ele se decompõe em subdomínios
classificados pelo seu valor estratégico — **Core**, **Suporte** e **Genérico**.

```mermaid
flowchart TB
    subgraph DOMAIN["Domínio: Streaming de Música com Antifraude"]
        direction TB

        subgraph CORE["Core"]
            PAY["Pagamento / Antifraude"]
        end

        subgraph SUPPORTING["Suporte"]
            ACC["Conta"]
            SUB["Assinatura"]
        end

        subgraph GENERIC["Genérico"]
            MUS["Música"]
        end

        subgraph SK["Shared Kernel (shared)"]
            SKC["SubscriberId · Money · Violation<br/>DomainException · ResourceNotFoundException"]
        end
    end

    CORE -.depende de.-> SK
    SUPPORTING -.depende de.-> SK
    GENERIC -.depende de.-> SK

    class PAY core
    class ACC,SUB supp
    class MUS gen
    class SKC shared
```

| Subdomínio | Tipo | Por quê |
|------------|------|---------|
| **Pagamento / Antifraude** | Core | É o coração do enunciado — as regras antifraude são o diferencial e onde o negócio investe complexidade. |
| **Conta** | Suporte | Necessário e específico do negócio, mas não é o diferencial: dá suporte à autorização. |
| **Assinatura** | Suporte | Específico do negócio (planos), apoia a monetização, mas não é o núcleo. |
| **Música** | Genérico | Favoritar/criar playlist é genérico — qualquer plataforma de mídia tem algo equivalente. |
| **Shared Kernel** | — | Núcleo pequeno, estável e sem regra de um contexto específico, compartilhado por todos. |

---

## 2. Bounded Contexts e camadas

Cada Bounded Context corresponde a um pacote Java (`com.musicstream.<contexto>`) e segue
a arquitetura em camadas **interfaces → application → domain ← infrastructure**
(infraestrutura implementa as portas definidas no domínio — _Dependency Inversion_). Como por exemplo o Repositório que é exposto somente através de uma interface, a implementação fica isolada dentro do bounded context e não é exposta à outras camadas.

A seguir, a arquitetura interna de **um** contexto como exemplo — o contexto **Conta**
(`com.musicstream.account`). Os demais contextos seguem exatamente o mesmo formato.
Repare que as setas de dependência **sempre apontam para dentro, em direção ao domínio**:
a infraestrutura depende da porta do domínio (`AccountRepository`), e não o contrário.

```mermaid
flowchart TB
    Client["Cliente HTTP / requests.http"]

    subgraph BC["Bounded Context: Conta (com.musicstream.account)"]
        direction TB

        subgraph INT["interfaces (entrada)"]
            CTRL["AccountController<br/>POST /accounts<br/>POST /accounts/&#123;id&#125;/credit-card<br/>PUT  .../activation"]
            DTO["AccountDtos<br/>OpenAccountRequest · RegisterCardRequest<br/>AccountResponse"]
        end

        subgraph APP["application (casos de uso)"]
            SVC["AccountApplicationService<br/>openAccount · registerCreditCard<br/>activateCreditCard · findAccount<br/>(orquestra + @Transactional)"]
        end

        subgraph DOM["domain (regras + invariantes)"]
            AGG["Account (Aggregate Root)<br/>open · registerCreditCard<br/>activateCreditCard · hasValidCreditCard"]
            CARD["CreditCard (VO) · CardStatus"]
            PORT["AccountRepository<br/>(porta / interface)"]
            AGG --- CARD
        end

        subgraph INF["infrastructure (saída / detalhes técnicos)"]
            ADP["AccountRepositoryAdapter<br/>(&#64;Component, implementa a porta)"]
            JPA["AccountJpaRepository<br/>(Spring Data JPA)"]
        end
    end

    DB[("H2 in-memory")]

    Client -->|JSON| CTRL
    CTRL --> DTO
    CTRL --> SVC
    SVC --> AGG
    SVC -->|usa a porta| PORT
    ADP -. implementa .-> PORT
    ADP --> JPA
    JPA --> DB

    class AGG,CARD domain
    class PORT port
```

**Como ler:**

- **interfaces** — adaptador de entrada (REST). Converte JSON ⇄ DTO e delega ao serviço de aplicação. Não contém regra de negócio.
- **application** — orquestra o caso de uso e a transação (`@Transactional`); carrega o Aggregate pela porta e delega o comportamento a ele.
- **domain** — o coração: o Aggregate `Account` guarda as invariantes (cartão nasce inativo, só ativa se válido) e define a **porta** `AccountRepository`. Não depende de Spring nem de JPA.
- **infrastructure** — adaptador de saída. `AccountRepositoryAdapter` **implementa** a porta do domínio e traduz para Spring Data JPA / H2. É um detalhe substituível (poderia virar JDBC, Mongo, etc.) sem tocar no domínio.

---

## 3. Context Map (relacionamentos entre contextos)

Tipos de relacionamento DDD: **Customer-Supplier (C/S)**, **Partnership (P)**,
**Anticorruption Layer (ACL)**, **Shared Kernel (SK)**. `U` = upstream, `D` = downstream.
Toda integração ocorre por **portas (interfaces)** + **adapters**, nunca por referência
direta ao Aggregate de outro contexto.

### Relacionamentos e estratégias de integração

| # | Upstream → Downstream | Padrão | Porta (interface) → Adapter | Estratégia de comunicação |
|---|----------------------|--------|-----------------------------|---------------------------|
| 1 | Conta → Assinatura | Customer-Supplier | `AccountLookup` → `AccountLookupAdapter` | Chamada in-process; Assinatura só confirma existência da conta. |
| 2 | Assinatura ↔ Pagamento | Partnership | `PlanBilling` → `PlanBillingAdapter` → `AuthorizeTransactionService` | Evoluem juntos; cobrança do plano dispara autorização e as `violations` retornam para a decisão de ativar. |
| 3 | Conta → Pagamento | Customer-Supplier + ACL | `CardStatusProvider` → `AccountCardStatusAdapter` | ACL traduz `Account`/`CreditCard` → `CardSnapshot` (read model local), impedindo vazamento de modelo. |
| 4 | Conta → Música | ACL | `SubscriberDirectory` → `AccountSubscriberDirectoryAdapter` | ACL traduz `Account` → `MusicSubscriber`. |
| — | Todos ↔ shared | Shared Kernel | — | `SubscriberId`, `Money`, `Violation` compartilhados; núcleo estável e mínimo. |

> **Mecanismo atual vs. evolução:** hoje a integração é **in-process** (chamadas Java entre
> adapters no mesmo processo). Como cada contexto só depende de **portas**, a mesma fronteira
> poderia ser exposta como **REST/HTTP** ou **mensageria/eventos** trocando apenas o adapter de
> infraestrutura — o domínio não muda. Ex.: `AuthorizeTransactionService` já é um endpoint REST
> (`POST /transactions`); `PlanBillingAdapter` poderia chamá-lo via HTTP em vez de in-process.
