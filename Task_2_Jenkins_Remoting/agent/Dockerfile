FROM jenkins/inbound-agent:jdk21
USER root
RUN apt-get update && apt-get install -y --no-install-recommends \
    git curl bash && rm -rf /var/lib/apt/lists/*
USER jenkins
