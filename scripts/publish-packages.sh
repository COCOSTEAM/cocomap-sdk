#!/usr/bin/env bash
# Publish @cocomap/map (npm) + cocomap (PyPI)
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
export NO_PROXY="${NO_PROXY:-*}"
unset HTTP_PROXY HTTPS_PROXY ALL_PROXY http_proxy https_proxy all_proxy || true

echo "==> npm @cocomap/map"
cd "$ROOT/javascript"
npm publish --access public --registry https://registry.npmjs.org/

echo "==> PyPI cocomap"
cd "$ROOT/python"
python3 -m pip install -q build twine
rm -rf dist build *.egg-info
python3 -m build
python3 -m twine upload dist/*

echo "OK: https://www.npmjs.com/package/@cocomap/map"
echo "OK: https://pypi.org/project/cocomap/"
