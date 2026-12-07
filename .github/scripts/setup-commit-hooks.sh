#!/usr/bin/env bash
# Instala os hooks versionados deste repositório no clone local.
set -euo pipefail
ROOT="$(git rev-parse --show-toplevel)"
git -C "$ROOT" config core.hooksPath .github/hooks
printf 'Hooks locais configurados: %s/.github/hooks\n' "$ROOT"