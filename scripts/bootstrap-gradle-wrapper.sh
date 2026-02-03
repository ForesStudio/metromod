#!/usr/bin/env bash
set -euo pipefail

if ! command -v gradle >/dev/null 2>&1; then
  echo "Gradle не найден. Установите Gradle 8+ и Java 17, затем повторите." >&2
  exit 1
fi

gradle wrapper --gradle-version 8.4

echo "Wrapper создан. Используйте ./gradlew для сборки и запуска."
