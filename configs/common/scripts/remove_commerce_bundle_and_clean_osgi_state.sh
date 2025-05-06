#!/bin/bash

LIFERAY_OSGI_STATE_DIR="${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/"

ELASTICSEARCH_SIDECAR_DIR="${LIFERAY_HOME}/elasticsearch-sidecar/7.17.21/"

echo "Trying to remove the OSGi State directory (${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/)..."
rm -r "$LIFERAY_OSGI_STATE_DIR"
echo "Trying to remove the OSGi State directory (${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/)...[END]"

echo "Trying to remove the elasticsearch-sidecar/7.17.21/ directory (${LIFERAY_HOME}/elasticsearch-sidecar/7.17.21/)..."
rm -r "$ELASTICSEARCH_SIDECAR_DIR"
echo "Trying to remove the elasticsearch-sidecar/7.17.21/ directory (${LIFERAY_HOME}/elasticsearch-sidecar/7.17.21/)...[END]"

