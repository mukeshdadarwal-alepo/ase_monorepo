# Builder stage
FROM adoptopenjdk/openjdk11:jdk-11.0.18_10-alpine AS builder

# Define build argument and set it as an environment variable
ENV LIFERAY_HOME=/home/alepo/liferay

# Set the working directory
WORKDIR ${LIFERAY_HOME}

# Copy files for processing
COPY build/dist/. ${LIFERAY_HOME}/

# Perform all cleanup operations in a single layer
RUN set -ex && \
    # Execute cleanup scripts
    chmod +x ${LIFERAY_HOME}/scripts/*.sh && \
    /bin/sh ${LIFERAY_HOME}/scripts/remove_log4j_vulnerabilities.sh && \
    /bin/sh ${LIFERAY_HOME}/scripts/remove_commerce_bundle_and_clean_osgi_state.sh && \
    # Remove unnecessary directories and files
    rm -rf ${LIFERAY_HOME}/logs/* && \
    rm -rf ${LIFERAY_HOME}/data/* && \
    rm -rf ${LIFERAY_HOME}/work/* && \
    rm -rf ${LIFERAY_HOME}/osgi/state/* && \
    # Clean Tomcat
    rm -rf ${LIFERAY_HOME}/tomcat-9.0.43/webapps/docs && \
    rm -rf ${LIFERAY_HOME}/tomcat-9.0.43/webapps/examples && \
    rm -rf ${LIFERAY_HOME}/tomcat-9.0.43/webapps/host-manager && \
    rm -rf ${LIFERAY_HOME}/tomcat-9.0.43/webapps/manager

# Final stage
FROM adoptopenjdk/openjdk11:jdk-11.0.18_10-alpine

ENV LIFERAY_HOME=/home/alepo/liferay

# Create necessary directories and user
RUN addgroup -g 1000 alepo && \
    adduser -u 1000 -G alepo -h /home/alepo -s /sbin/nologin -D alepo && \
    chown -R alepo:alepo /home/alepo && \
    # Install required package and clean cache in same layer
    apk add --no-cache ttf-dejavu && \
    apk add --no-cache tzdata && \
    rm -rf /var/cache/apk/*

# Copy only cleaned files from builder
COPY --from=builder --chown=alepo:alepo ${LIFERAY_HOME} ${LIFERAY_HOME}

# Set the working directory
WORKDIR ${LIFERAY_HOME}

EXPOSE 8080

# Define the entry point for the container
CMD ["sh", "-c", "${LIFERAY_HOME}/tomcat-9.0.43/bin/startup.sh"]