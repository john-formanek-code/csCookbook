#!/bin/sh
# Ověření cookies, sessions a hlaviček na opravdovém serveru: sh http.sh [port]
P=${1:-8397}; S=$(mktemp -d); cd "$(dirname "$0")/.." || exit 1; cp ./*.php "$S"
php -S 127.0.0.1:$P -t "$S" -d output_buffering=0 -d session.save_path="$S" 2>/dev/null & I=$!; sleep 1
for t in cookies session; do
  echo "== $t"; for k in 1 2 3; do curl -s -b "$S/$t" -c "$S/$t" "http://127.0.0.1:$P/ping_$t.php" | grep -o 'počet: [0-9]*'; done
done
echo "== reset session"; curl -s -b "$S/session" -c "$S/session" "http://127.0.0.1:$P/ping_session.php?reset=1" | grep -o 'počet: [0-9]*'
echo "== přesměrování"; curl -si -d jmeno=Eva "http://127.0.0.1:$P/presmerovani.php" | grep -E '^(HTTP|Location)' | tr -d '\r'
kill $I; rm -r "$S"
