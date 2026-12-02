#!/usr/bin/env bash
# Downloads your puzzle input for a given day of Advent of Code 2026.
#
#   ./fetch.sh 3        -> src/main/resources/inputs/Day03.txt
#
# Session cookie: set AOC_SESSION env var or put it in a .aoc-session file
# (adventofcode.com -> DevTools -> Application -> Cookies -> "session").
# Both the cookie file and inputs are gitignored – AoC asks not to publish inputs.
set -euo pipefail

YEAR=2026
LAST_DAY=12
cd "$(dirname "$0")"

DAY="${1:-}"
if ! [[ "$DAY" =~ ^[0-9]+$ ]] || (( 10#$DAY < 1 || 10#$DAY > LAST_DAY )); then
  echo "Usage: $0 <day 1-$LAST_DAY>" >&2
  exit 1
fi
DAY=$((10#$DAY))
PADDED=$(printf "%02d" "$DAY")
OUT="src/main/resources/inputs/Day${PADDED}.txt"

if [[ -s "$OUT" ]]; then
  echo "$OUT already exists – not downloading again."
  exit 0
fi

# Puzzles unlock at midnight EST = 05:00 UTC
NOW=$(date -u +%Y%m%d%H)
UNLOCK="${YEAR}12${PADDED}05"
if (( NOW < UNLOCK )); then
  echo "Day $DAY is not unlocked yet (unlocks ${YEAR}-12-${PADDED} 05:00 UTC)." >&2
  exit 1
fi

SESSION="${AOC_SESSION:-}"
if [[ -z "$SESSION" && -f .aoc-session ]]; then
  SESSION=$(tr -d '[:space:]' < .aoc-session)
fi
if [[ -z "$SESSION" ]]; then
  echo "No session cookie. Set AOC_SESSION or create .aoc-session." >&2
  exit 1
fi

TMP=$(mktemp)
trap 'rm -f "$TMP"' EXIT

if ! curl -fsS \
  -A "github.com/ArturCzopek/Advent-of-code-2026 (fetch.sh)" \
  -b "session=$SESSION" \
  -o "$TMP" \
  "https://adventofcode.com/${YEAR}/day/${DAY}/input"; then
  echo "Download failed – is your session cookie still valid?" >&2
  exit 1
fi

mkdir -p "$(dirname "$OUT")"
mv "$TMP" "$OUT"
trap - EXIT
echo "Saved $OUT ($(wc -l < "$OUT" | tr -d ' ') lines)"
