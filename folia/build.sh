#!/usr/bin/env bash
# Build the Bukkit entry point with the libraries provided by a modern Paper/Folia server.
set -euo pipefail
cd "$(dirname "$0")/.."
libs="${1:?Usage: bash folia/build.sh /path/to/server/libraries}"
version=2.7.3-folia.1
mkdir -p build
work=$(mktemp -d build/folia.XXXXXXXX)
trap 'rm -rf -- "$work"' EXIT
mapfile -d '' jars < <(find "$libs" -type f -name '*.jar' -print0 | LC_ALL=C sort -z)
((${#jars[@]})) || { echo "No server libraries found" >&2; exit 1; }
classpath=$(IFS=:; echo "${jars[*]}")
mapfile -d '' sources < <(find {api,common,bukkit}/src/main/java -name '*.java' -print0 | LC_ALL=C sort -z)
javac -proc:none --release 21 -encoding UTF-8 -cp "$classpath" -d "$work/classes" "${sources[@]}"
cp bukkit/src/main/resources/bukkitConfig.yml LICENSE "$work/classes/"
sed "s/@app.version@/$version/g" bukkit/src/main/resources/plugin.yml > "$work/classes/plugin.yml"
out="build/NuVotifier-$version.jar"
jar --create --file "$out" --date=2025-01-01T00:00:00Z -C "$work/classes" .
sha256sum "$out"
