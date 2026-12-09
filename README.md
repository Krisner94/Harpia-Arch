# Harpia Arch

[![CI](https://github.com/Krisner94/Harpia-Arch/actions/workflows/ci.yml/badge.svg)](https://github.com/Krisner94/Harpia-Arch/actions/workflows/ci.yml)
[![Release](https://github.com/Krisner94/Harpia-Arch/actions/workflows/release.yml/badge.svg)](https://github.com/Krisner94/Harpia-Arch/actions/workflows/release.yml)
[![Docs](https://img.shields.io/badge/docs-krisner94.github.io-blue)](https://krisner94.github.io/Harpia-Arch-Docs/)

Engine de workflows tipado e validação arquitetural em build time para aplicações Java,
com OpenAPI contract-first. Sem reflexão, sem runtime mágico — o contrato é verificado durante
o build.

A integração disponível neste momento é para **Quarkus**. O suporte a **Spring Boot 4.2.0**
está em planejamento (veja a seção [Roadmap Spring Boot](#roadmap-spring-boot)).

Inclui ainda um **vault de segredos provider-agnóstico**: resolva credenciais (`${HML_DB_URL}`
etc.) de OCI Vault, OpenBao, HashiCorp Vault, Azure, AWS ou GCP direto no boot, sem expor senha
em código. Veja [`harpia-core/README.md`](harpia-core/README.md).

---

## ⚠️ Estado das versões

O projeto está **reiniciando o ciclo de releases**. As versões publicadas anteriormente no
Maven Central (`1.0.0`, `1.1.0`, `1.2.0`) permanecem **imutáveis** — não podem ser removidas
nem republicadas. As próximas releases devem usar **números de versão novos**.

A versão atual de desenvolvimento é `0.1.0-SNAPSHOT`. Não recomendado para produção.

---

## Requisitos

- Java 25
- Quarkus 3.40+ (para a integração disponível atualmente)
- Maven 3.6.3+

---

## Instalação

### Usando `harpia-quarkus` como parent (recomendado)

Ele já traz o Quarkus BOM, as dependências comuns, os plugins de build e o perfil `native`:

```xml
<parent>
    <groupId>io.github.krisner94</groupId>
    <artifactId>harpia-quarkus</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</parent>

<groupId>com.acme</groupId>
<artifactId>meu-servico</artifactId>
<version>1.0.0</version>
<packaging>quarkus</packaging>
```

### Adicionando apenas o núcleo

Se você já usa outro parent, adicione apenas a dependência `harpia-core`:

```xml
<dependency>
    <groupId>io.github.krisner94</groupId>
    <artifactId>harpia-core</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</dependency>
```

### Herdando somente o POM de build

Também é possível herdar somente o POM de build, sem as dependências de aplicação:

```xml
<parent>
    <groupId>io.github.krisner94</groupId>
    <artifactId>harpia-arch</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</parent>
```

---

## Módulos

| Módulo | Papel | Publicado |
|---|---|---|
| `harpia-quarkus` | Parent das aplicações: Quarkus BOM, REST, OpenAPI, testes e plugin nativo. | sim |
| `harpia-arch` | Parent de build: versões, `openapi-generator-maven-plugin` e perfil de codegen. | sim |
| `harpia-core` | Núcleo: `FlowItem`, `Workflow`, `FlowBuilder`, erros tipados (RFC 9457) e annotations. | sim |
| `harpia-core-deployment` | Validação da arquitetura em build time (Jandex + `@BuildStep`). | sim |
| `harpia-cli` | CLI que gera um serviço a partir de um contrato OpenAPI. | sim |
| `harpia-integration-tests` | Aplicação Quarkus usada pelos testes de integração. | não |
| `harpia-benchmarks` | Benchmarks JMH do motor de workflows. | não |

---

## Roadmap Spring Boot

O suporte a **Spring Boot 4.2.0** está em planejamento. Os itens do backlog estão no
[Project Harpia Arch](https://github.com/Krisner94/Harpia-Arch/projects) e incluem:

1. Criar módulo `harpia-spring-boot` (POM e estrutura de diretórios)
2. Configurar suporte a Spring Boot 4.2.0 (BOM, Java 17+, Spring Framework 7.1)
3. Adaptar contract-first OpenAPI para gerar interfaces Spring MVC / WebFlux
4. Desacoplar `harpia-core` de CDI/Quarkus (injeção via Spring `@Component`/`@Autowired`)
5. Criar auto-configuração Spring Boot (`HarpiaAutoConfiguration`, `@EnableHarpia`)
6. Criar starter `harpia-spring-boot-starter`
7. Implementar Chain of Responsibility com beans Spring (`@Component` handlers)
8. Validação arquitetural em build time para Spring
9. Testes de integração com Spring Boot Test
10. Documentação de uso e migração Quarkus → Spring Boot
11. Suporte opcional a Spring Native / GraalVM (AOT)
12. Exemplo de aplicação Spring Boot completa com Harpia

**Nota:** Nenhum módulo Spring Boot está disponível para uso neste momento.

---

## Versionamento e commits

O projeto utiliza **Conventional Commits** e **SemVer automático**:

- `feat:` → incrementa **minor**
- `fix:` e outros tipos → incrementa **patch**
- `feat!:`, `fix!:`, ou `BREAKING CHANGE:` → incrementa **major**

Todas as branches protegidas (`main`, `beta`) exigem:
- Pull Request com pelo menos 1 aprovação
- Status checks passando: `Build and test` e `Validate Conventional Commits`
- Nenhum force push ou exclusão de branch

---

## Canais de publicação

| Branch | Canal | Versão | Destino | Definitivo? |
|---|---|---|---|---|
| `beta` | testes | `X.Y.Z-beta-SNAPSHOT` | [Central snapshots](https://central.sonatype.com/repository/maven-snapshots/) | não |
| `main` | produção | `X.Y.Z` | [Maven Central](https://repo1.maven.org/maven2/io/github/krisner94/) | sim |

Para publicar na `main`, o push dispara o workflow **Release**, que aguarda aprovação
manual no environment `production` antes de assinar e publicar no Maven Central.

Mais detalhes em [RELEASING.md](RELEASING.md).

---

## Links

- **Documentação:** https://krisner94.github.io/Harpia-Arch-Docs/
- **Maven Central (oficial):** https://central.sonatype.com/artifact/io.github.krisner94/harpia-core
- **Versões (oficial):** https://central.sonatype.com/artifact/io.github.krisner94/harpia-core/versions
- **Maven Repository (índice de terceiros):** https://mvnrepository.com/artifact/io.github.krisner94/harpia-core
- **Javadoc:** https://javadoc.io/doc/io.github.krisner94/harpia-core/1.0.0
- **Releases:** https://github.com/Krisner94/Harpia-Arch/releases
- **Canais de publicação:** [RELEASING.md](RELEASING.md)
- **Project (backlog):** https://github.com/Krisner94/Harpia-Arch/projects

---

## Licença

[Apache License 2.0](LICENSE)
