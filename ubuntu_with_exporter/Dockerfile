FROM ubuntu:22.04

ENV DEBIAN_FRONTEND=noninteractive \
    NODE_EXPORTER_VERSION=1.9.1 \
    NODE_EXPORTER_ARGS=""

# Base tools + sshd + tini (as a minimal init)
RUN apt-get update && apt-get install -y --no-install-recommends \
    openssh-server curl wget tar ca-certificates tini \
    && rm -rf /var/lib/apt/lists/* \
    && mkdir -p /var/run/sshd

#Setup root login and SSH - for dev env ONLY - insecure
RUN echo 'root:root' | chpasswd && sed -ri 's@^#?PermitRootLogin.*@PermitRootLogin yes@' /etc/ssh/sshd_config

# Install Node Exporter
RUN wget -q https://github.com/prometheus/node_exporter/releases/download/v${NODE_EXPORTER_VERSION}/node_exporter-${NODE_EXPORTER_VERSION}.linux-amd64.tar.gz \
    && tar -xzf node_exporter-${NODE_EXPORTER_VERSION}.linux-amd64.tar.gz \
    && mv node_exporter-${NODE_EXPORTER_VERSION}.linux-amd64/node_exporter /usr/local/bin/ \
    && rm -rf node_exporter-${NODE_EXPORTER_VERSION}.linux-amd64* \
    && useradd -r -s /usr/sbin/nologin nodeexp \
    && chown nodeexp:nodeexp /usr/local/bin/node_exporter

# Entrypoint that launches both processes
COPY docker-entrypoint.sh /usr/local/bin/
RUN chmod +x /usr/local/bin/docker-entrypoint.sh

EXPOSE 22 9100
ENTRYPOINT ["/usr/bin/tini","--"]
CMD ["/usr/local/bin/docker-entrypoint.sh"]