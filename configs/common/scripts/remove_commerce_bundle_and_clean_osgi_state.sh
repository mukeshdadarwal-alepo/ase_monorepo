#!/bin/bash

LIFERAY_OSGI_STATE_DIR="${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/"

echo "Trying to remove the OSGi State directory (${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/)..."
rm -r "$LIFERAY_OSGI_STATE_DIR"
echo "Trying to remove the OSGi State directory (${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/)...[END]"
