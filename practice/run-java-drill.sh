#!/bin/sh
set -eu

practice_dir=$(CDPATH='' cd -- "$(dirname -- "$0")" && pwd)
classes_dir=$(mktemp -d)
trap 'rm -rf "$classes_dir"' EXIT

javac --release 21 -d "$classes_dir" "$practice_dir/ConfirmationDrill.java"
java -cp "$classes_dir" ConfirmationDrill
