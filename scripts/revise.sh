#!/usr/bin/env bash
# Sunday revision: list every DSA problem marked 🔁 in the logs
cd "$(dirname "$0")/.." && grep -rn "🔁" logs/ | grep -v _template
