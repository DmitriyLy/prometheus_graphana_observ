#!/usr/bin/env bash

set -euo pipefail

# Start Node Exporter in background
su -s /bin/sh -c "/usr/local/bin/node_exporter --web.listen-address=':9100' ${NODE_EXPORTER_ARGS}" nodeexp &

# Start sshd in foreground so the container stays alive
exec /usr/sbin/sshd -D