# Use multi-stage build
FROM adoptopenjdk/openjdk11:jdk-11.0.18_10-alpine 

# Define build argument and set it as an environment variable
ARG LIFERAY_HOME
ENV LIFERAY_HOME=${LIFERAY_HOME}

# Create necessary directories and user
RUN addgroup -g 1000 alepo && \
    adduser -u 1000 -G alepo -h /home/alepo -s /sbin/nologin -D alepo && \
    mkdir -p $LIFERAY_HOME $LIFERAY_HOME/tomcat-9.0.43 && \
    chown -R alepo:alepo /home/alepo

# Copy only necessary files
COPY --chown=alepo:alepo ase/build/. $LIFERAY_HOME/

# Install minimal required dependencies, run log4j removal script, and clean up
RUN apk add --no-cache ttf-dejavu && \
    chmod +x $LIFERAY_HOME/scripts/remove_log4j_vulnerabilities.sh && \
    /bin/sh ${LIFERAY_HOME}/scripts/remove_log4j_vulnerabilities.sh && \
    rm $LIFERAY_HOME/scripts/remove_log4j_vulnerabilities.sh && \
    chmod +x $LIFERAY_HOME/scripts/remove_commerce_bundle_and_clean_osgi_state.sh && \
    /bin/sh ${LIFERAY_HOME}/scripts/remove_commerce_bundle_and_clean_osgi_state.sh && \
    rm $LIFERAY_HOME/scripts/remove_commerce_bundle_and_clean_osgi_state.sh && \
    rm -rf /var/cache/apk/*

# Switch to the alepo user
USER alepo

# Expose necessary port
EXPOSE 8080

# Define the entry point for the container
CMD ["sh", "-c", "$LIFERAY_HOME/tomcat-9.0.43/bin/startup.sh"]

