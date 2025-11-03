#!/usr/bin/env bash
set -euo pipefail

echo "[Service B] Build started: $(date)"

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$ROOT_DIR/src/main/java"
OUT_DIR="$ROOT_DIR/out"

mkdir -p "$OUT_DIR"

echo "[Service B] Compiling sources to $OUT_DIR ..."
if ! command -v javac >/dev/null 2>&1; then
  echo "[Service B] ERROR: 'javac' not found in PATH" >&2
  # Delay so the build still consumes time before failing due to missing tool
  for i in $(seq 1 10); do
    echo "[Service B] Waiting (tool check) $i/10 sec"
    sleep 1
  done
  exit 1
fi

# Compile all Java sources (ignore generated/out directories if present)
# Use portable find+xargs to support environments with older bash (no 'mapfile')
if ! find "$SRC_DIR" -type f -name "*.java" | grep -q .; then
  echo "[Service B] WARNING: No Java sources found under $SRC_DIR"
else
  # Use NUL-separated paths to handle spaces safely
  find "$SRC_DIR" -type f -name "*.java" -print0 | xargs -0 javac -d "$OUT_DIR"
fi

echo "[Service B] Running post-compile checks (will take ~10 seconds)..."
for i in $(seq 1 10); do
  echo "[Service B] Post-compile check $i/10"
  sleep 1
done

echo "[Service B] Failing build intentionally after post-compile delay."
exit 1
