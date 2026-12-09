# Contribuição

## Build

```bash
./mvnw clean install
```

O reactor contém:

- `harpia-core`
- `harpia-core-deployment`
- `harpia-quarkus`
- `harpia-cli`
- `harpia-integration-tests`
- `harpia-benchmarks`

## Testes

```bash
./mvnw -pl harpia-core test
./mvnw -pl harpia-core-deployment test
./mvnw -pl harpia-integration-tests test
```

Integration test HTTP:

```bash
./mvnw -pl harpia-integration-tests verify -Dit
```

Native:

```bash
./mvnw -pl harpia-integration-tests verify -Dnative
```

## Benchmarks

```bash
./mvnw -pl harpia-benchmarks -am package
java -jar harpia-benchmarks/target/harpia-benchmarks.jar
```

## Documentação

```bash
pip install -r requirements-docs.txt
mkdocs serve
```

Build estrito:

```bash
mkdocs build --strict
```

## Estilo de código

- early return;
- evitar `else`;
- `switch` para seleção entre valores discretos;
- métodos pequenos e coesos;
- Javadoc em contratos públicos;
- sem comentários que repitam o código;
- sem reflexão no caminho crítico.

## Commits

Obrigatório usar **Conventional Commits** em todas as branches:

```text
tipo(escopo opcional): descrição

Exemplos:
  feat(core): adicionar suporte a workflows
  fix(deployment): corrigir validação de build
  docs(readme): atualizar instalação para 0.1.0-SNAPSHOT
  build(ci): ajustar workflow de release
  test(integration): adicionar teste de workflow
  perf(benchmarks): reduzir alocação no benchmark
```

O sufixo `!` indica breaking change e dispara incremento **major** no SemVer:

```text
feat!: remover API incompatível
```

### Hook local de commit-msg

O repositório inclui um hook versionado que valida a mensagem do commit localmente.
Para ativar em seu clone:

```bash
./.github/scripts/setup-commit-hooks.sh
```

Isso configura `core.hooksPath` para apontar para `.github/hooks/`, que contém o
`commit-msg` com a validação de Conventional Commits.

As branches protegidas (`main` e `beta`) também exigem o status check
**Validate Conventional Commits** no CI antes de permitir o merge.

## Versionamento (SemVer automático)

A versão vive na propriedade `<revision>` do POM raiz. O workflow
**Semantic versioning** calcula automaticamente a próxima versão a partir dos commits:

| Tipo de commit | Incremento |
|---|---|
| `feat:` | **minor** |
| `fix:`, `docs:`, `refactor:`, etc. | **patch** |
| `feat!:`, `fix!:`, `BREAKING CHANGE:` | **major** |

O workflow cria um PR para atualizar o `pom.xml`. Revise e faça o merge para aplicar
a nova versão base.

## Proteções de branch

As branches `main` e `beta` são protegidas e exigem:

- Pull Request com pelo menos **1 aprovação**
- Status check `Build and test` passando
- Status check `Validate Conventional Commits` passando
- Nenhum force push ou exclusão de branch

## Release

Consulte [`RELEASING.md`](RELEASING.md) para o fluxo completo de publicação no Maven
Central e no repositório de snapshots.
