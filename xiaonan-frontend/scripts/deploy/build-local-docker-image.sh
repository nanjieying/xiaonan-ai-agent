#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
FRONTEND_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
IMAGE_NAME="${XIAONAN_FRONTEND_IMAGE:-xiaonan-frontend:local}"

docker build "${FRONTEND_DIR}" -f "${SCRIPT_DIR}/Dockerfile" -t "${IMAGE_NAME}"
printf 'Frontend image built: %s\n' "${IMAGE_NAME}"
printf 'For the complete application with backend and database, use the repository root Dockerfile and docker/docker-compose.yml.\n'
