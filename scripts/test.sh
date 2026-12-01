#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p out
sources=$(mktemp)
trap 'rm -f "$sources"' EXIT
find src -name '*.java' -type f | sort > "$sources"
javac --release 17 -encoding UTF-8 -d out @"$sources"
java -cp out cart.CartCoreTests
if [ -f src/app/CartTests.java ]; then
  java -cp out app.CartTests
fi
