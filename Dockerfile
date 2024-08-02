# Use multi-stage build
FROM adoptopenjdk/openjdk11:jdk-11.0.18_10-alpine 

# Define build argument and set it as an environment variable
ENV LIFERAY_HOME=/home/alepo/liferay

# Set the working directory
WORKDIR ${LIFERAY_HOME}

# Create necessary directories and user
RUN addgroup -g 1000 alepo && \
    adduser -u 1000 -G alepo -h /home/alepo -s /sbin/nologin -D alepo && \
    chown -R alepo:alepo ${LIFERAY_HOME}/

# Copy only necessary files
COPY --chown=alepo:alepo build/dist/. ${LIFERAY_HOME}/

# Install minimal required dependencies, run log4j removal script, and clean up
RUN apk add --no-cache ttf-dejavu && \
    chmod +x ${LIFERAY_HOME}/scripts/*.sh && \
    /bin/sh ${LIFERAY_HOME}/scripts/remove_log4j_vulnerabilities.sh && \
    /bin/sh ${LIFERAY_HOME}/scripts/remove_commerce_bundle_and_clean_osgi_state.sh && \
    rm -rf /var/cache/apk/*

# Switch to the alepo user
USER alepo

# Expose necessary port
EXPOSE 8080

# Define the entry point for the container
CMD ["sh", "-c", "${LIFERAY_HOME}/tomcat-9.0.43/bin/startup.sh"]
