#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
java com.sun.tools.javac.Main -d "$out" Assignment1/{model,service,Q*}/*.java Session01/Exp*/*.java
for folder in Assignment1/Q* Session01/Exp*; do
    case "$folder" in
        Assignment1/*) main=application.${folder##*/} ;;
        */Exp01) main=DigitWords ;;
        */Exp02) main=DigitalRoot ;;
    esac
    java -cp "$out" "$main" < "$folder/input.txt" > "$out/result"
    diff -u "$folder/output.txt" "$out/result"
    echo "PASS $main"
done
