#!/usr/bin/env bash
set -euo pipefail

# Generates ~110 MB of deterministic sample text in data/large/ for Day 6 & Day 20.
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
OUT_DIR="${SCRIPT_DIR}/../data/large"
mkdir -p "$OUT_DIR"

echo "Generating ~110 MB of sample text files in $OUT_DIR ..."
python3 - "$OUT_DIR" <<'PY'
import os, sys

out_dir = sys.argv[1]
line = (
    "java systems programming threads locks buffers process builder "
    "sockets concurrency throughput latency cache queue\n"
)
block = line * 1024  # ~115 KB per block
# Create 10 files (~11 MB each -> ~115 MB total) so ParallelWordCounter can split files across threads
for i in range(1, 11):
    path = os.path.join(out_dir, f"corpus_{i:02d}.txt")
    with open(path, "w", encoding="utf-8") as f:
        for _ in range(100):
            f.write(block)
print("Done. Total size:")
PY
du -sh "$OUT_DIR"
