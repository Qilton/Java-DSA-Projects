#!/usr/bin/env bash
set -euo pipefail

echo "=== Java Roadmap Environment Check ==="
for cmd in java javac jstack jps git wc cat grep; do
    if command -v "$cmd" >/dev/null 2>&1; then
        echo "[OK] $cmd -> $(command -v "$cmd")"
    else
        echo "[MISSING] $cmd"
    fi
done

if command -v java >/dev/null 2>&1; then
    echo ""
    java -version
else
    echo ""
    echo "Java is not installed on PATH."
    echo "On Arch Linux, install Java 25 LTS & IntelliJ IDEA with:"
    echo "  sudo pacman -S jdk25-openjdk intellij-idea-oss"
fi
