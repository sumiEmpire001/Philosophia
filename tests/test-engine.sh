#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")/.."
tmp=$(mktemp -d); trap 'rm -rf "$tmp"' EXIT
javac -d "$tmp" app/src/main/java/com/anempire/philosophia/Learning.java tests/LearningTest.java
java -ea -cp "$tmp" LearningTest
