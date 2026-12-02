#!/usr/bin/env bash
# ./puzzle.sh 1 -> puzzles/Day01.html (open in browser)
# Run again after solving part 1 to get part 2.
set -euo pipefail
YEAR=2026
cd "$(dirname "$0")"

DAY=$((10#${1:?Usage: $0 <day>}))
OUT="puzzles/Day$(printf %02d "$DAY").html"
SESSION="${AOC_SESSION:-$(tr -d '[:space:]' < .aoc-session)}"

mkdir -p puzzles
{
  echo '<meta charset="utf-8"><style>body{font-family:monospace;max-width:50em;margin:2em auto}pre,code{background:#eee}em{font-weight:bold}</style>'
  curl -fsS -A "github.com/ArturCzopek/Advent-of-code-2026 (puzzle.sh)" \
    -b "session=$SESSION" "https://adventofcode.com/${YEAR}/day/${DAY}" \
  | awk '/<article/{p=1} p{print} /<\/article>/{p=0}'
} > "$OUT"
echo "Saved $OUT"