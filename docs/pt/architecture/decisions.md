# Decisões arquiteturais

## ADR-001 — Composição tipada com closures

**Contexto:** encadear Activities com `Object` e casts esconderia erros de tipo.

**Decisão:** o `FlowBuilder` compõe closures com os tipos concretos de entrada e saída. O valor
nunca circula como `Object` e não há cast no caminho de execução.

**Consequências:**

- incompatibilidades falham na compilação;
- a execução é uma chamada Java direta;
- o builder é imutável e cada `.step()` cria uma nova composição.

## ADR-002 — Workflow implementa FlowItem

**Contexto:** era necessário permitir um Workflow como etapa de outro.

**Decisão:** `Workflow<I, C, O>` implementa `FlowItem<I, C, O>`.

**Consequências:**

- composição hierárquica sem adaptador para o caso de mesmo contrato;
- contextos diferentes exigem `adaptContext` explícito;
- entrada/saída diferentes exigem `FlowItem.adapt`.

## ADR-003 — Sem Saga nem observabilidade no núcleo

**Contexto:** compensação transacional e observabilidade não tinham requisitos definidos.

**Decisão:** o núcleo não implementa Saga, rollback, retry ou listeners.

**Consequências:**

- menor superfície e menor complexidade;
- a aplicação pode implementar compensação explicitamente;
- funcionalidades futuras podem virar módulos separados.

## ADR-004 — Validação em build time

**Contexto:** regras arquiteturais precisam ser garantidas antes da execução.

**Decisão:** o `harpia-core-deployment` valida as annotations com Jandex durante o build do Quarkus.

**Consequências:**

- o build falha com mensagens claras;
- nenhuma reflexão ou descoberta em runtime;
- o Quarkus resolve o deployment automaticamente.

## ADR-005 — Separação runtime/deployment

**Contexto:** extensões Quarkus exigem um artefato de runtime e outro de deployment.

**Decisão:** `harpia-core` é o runtime; `harpia-core-deployment` contém build steps e validação.

**Consequências:**

- o usuário depende apenas de `harpia-core`;
- o deployment é resolvido pelo descritor da extensão;
- os módulos têm responsabilidades claras.

## ADR-006 — Nome `@WorkflowDefinition`

**Contexto:** o documento original usava `@Workflow`, mas Java não permite uma annotation e a
classe `Workflow` com o mesmo nome simples no mesmo escopo.

**Decisão:** a annotation chama-se `@WorkflowDefinition`.

**Consequências:**

- o código compila com `@WorkflowDefinition` e `extends Workflow`;
- o nome documenta o papel da annotation.

## ADR-007 — Builder com class tokens

**Contexto:** `builder()` sem argumentos exigia type witnesses (`FlowBuilder.<I, C>builder()`).

**Decisão:** `builder(Input.class, Context.class)` ancora os tipos e permite inferência.

**Consequências:**

- a chamada fica explícita;
- os tokens não fazem validação de runtime;
- a segurança continua sendo de compilação.

## ADR-008 — Ciclo de vida

**Contexto:** a composição não pode ser reconstruída por requisição.

**Decisão:** `configure()` roda no `@PostConstruct`; `execute()` é `final`.

**Consequências:**

- construção única e publicação segura;
- subclasses não conseguem ignorar a composição;
- workflows instanciados manualmente inicializam na primeira execução.

## ADR-009 — Módulos internos fora da distribuição

**Contexto:** testes de integração e benchmarks não são bibliotecas.

**Decisão:** `harpia-integration-tests` e `harpia-benchmarks` não são publicados.

**Consequências:**

- o Maven Central recebe apenas os artefatos de consumo;
- os testes e benchmarks continuam no repositório.

## ADR-010 — Anotações framework-agnostic (desacoplamento do CDI/Quarkus)

**Contexto:** as anotações de estereótipo (`@WorkflowDefinition`, `@Activity`, `@Component`,
`@Controller`, `@Service`, `@Repository`) dependiam de `@Stereotype` e `@ApplicationScoped`
do Jakarta CDI, o que acoplava o núcleo `harpia-core` ao Quarkus.

**Decisão:** remover toda a dependência de Jakarta CDI das anotações do `harpia-core`.
As anotações passam a ser puras (`@Documented`, `@Retention`, `@Target`), sem qualquer
dependência de contêiner. O `Workflow` também deixa de usar `@PostConstruct`; a
inicialização da composição ocorre de forma preguiçosa na primeira chamada de
`execute()`.

**Consequências:**

- `harpia-core` não depende de Quarkus, CDI ou qualquer contêiner;
- as mesmas anotações funcionam em Quarkus, Spring ou qualquer outro framework;
- o núcleo é totalmente testável sem inicializar um contêiner CDI;
- workflows instanciados manualmente funcionam imediatamente.

## ADR-011 — Tipos próprios de configuração (desacoplamento do MicroProfile Config)

**Contexto:** o vault de segredos dependia de `ConfigSource`, `ConfigSourceContext`,
`ConfigValue` e `ConfigSourceProvider` da MicroProfile Config API (e da implementação
SmallRye Config do Quarkus), acoplando o núcleo a uma especificação externa.

**Decisão:** criar tipos próprios do Harpia em `io.github.krisner94.harpia.config`:
`HarpiaConfigSource`, `HarpiaConfigSourceContext`, `HairpiaConfigValue` e
`HarpiaConfigSourceProvider`. O `VaultConfigSourceFactory`, `VaultConfigSource`,
`SecretResolver` e `OciSecretResolver` usam esses tipos próprios.

**Consequências:**

- o núcleo não depende de MicroProfile Config nem de SmallRye;
- o vault pode ser adaptado para Quarkus, Spring ou qualquer outro framework via
  adaptadores em módulos de integração separados;
- a superfície de dependências do `harpia-core` é reduzida ao mínimo.

## ADR-012 — Documentação no repositório, excluída do build

**Contexto:** a documentação estava em um repositório separado (`Harpia-Arch-Docs`),
dificultando a manutenção sincronizada com o código.

**Decisão:** a documentação fica no repositório `Harpia-Arch` em `docs/`. No build do
JAR, o diretório `docs/` é excluído do artefato publicado no Maven Central.

**Consequências:**

- documentação e código evoluem juntos no mesmo repositório;
- o JAR publicado contém apenas classes e recursos de runtime;
- a documentação é consumida via GitHub Pages/MkDocs, não via Maven Central.
