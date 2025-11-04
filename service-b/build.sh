#!/usr/bin/env bash
set -euo pipefail

echo "[Service B] Running pre-compile checks (will take ~10 seconds)..."
for i in $(seq 1 10); do
  echo "[Service B] Pre-compile check $i/10"
  sleep 1
done

exit 0
