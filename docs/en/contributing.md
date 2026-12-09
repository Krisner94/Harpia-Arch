# Contributing

## Build

```bash
./mvnw clean install
```

The reactor contains:

- `harpia-core`
- `harpia-core-deployment`
- `harpia-quarkus`
- `harpia-cli`
- `harpia-integration-tests`
- `harpia-benchmarks`

## Tests

```bash
./mvnw -pl harpia-core test
./mvnw -pl harpia-core-deployment test
./mvnw -pl harpia-integration-tests test
```

HTTP integration test:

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

## Documentation

```bash
pip install -r requirements-docs.txt
mkdocs serve
```

Strict build:

```bash
mkdocs build --strict
```

## Code style

- early return;
- avoid `else`;
- `switch` for discrete values;
- small, cohesive methods;
- Javadoc for public contracts;
- no comments that repeat the code;
- no reflection on the hot path.

## Commits

**Conventional Commits** are mandatory on all branches:

```text
type(optional scope): description

Examples:
  feat(core): add workflow support
  fix(deployment): fix build validation
  docs(readme): update installation to 0.1.0-SNAPSHOT
  build(ci): adjust release workflow
  test(integration): add workflow test
  perf(benchmarks): reduce allocation in benchmark
```

The `!` suffix indicates a breaking change and triggers **major** increment in SemVer:

```text
feat!: remove incompatible API
```

### Local commit-msg hook

The repository includes a versioned hook that validates the commit message locally.
To activate it in your clone:

```bash
./.github/scripts/setup-commit-hooks.sh
```

This configures `core.hooksPath` to point to `.github/hooks/`, which contains the
`commit-msg` hook with Conventional Commits validation.

Protected branches (`main` and `beta`) also require the **Validate Conventional Commits**
status check in CI before allowing a merge.

## Versioning (automatic SemVer)

The version lives in the `<revision>` property of the root POM. The **Semantic versioning**
workflow automatically calculates the next version from commits:

| Commit type | Increment |
|---|---|
| `feat:` | **minor** |
| `fix:`, `docs:`, `refactor:`, etc. | **patch** |
| `feat!:`, `fix!:`, `BREAKING CHANGE:` | **major** |

The workflow creates a PR to update the `pom.xml`. Review and merge to apply the new base
version.

## Branch protection

The branches `main` and `beta` are protected and require:

- Pull Request with at least **1 approval**
- Status check `Build and test` passing
- Status check `Validate Conventional Commits` passing
- No force push or branch deletion

## Release

See [`RELEASING.md`](RELEASING.md) for the full publication flow to Maven Central and the
snapshots repository.
