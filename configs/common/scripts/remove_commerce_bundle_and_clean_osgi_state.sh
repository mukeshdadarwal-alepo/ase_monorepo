#!/bin/bash

LIFEARY_COMMERCE_API_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay CE Commerce - Liferay CE Commerce - API.lpkg"
LIFERAY_COMMERCE_IMPL_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay CE Commerce - Liferay CE Commerce - Impl.lpkg"
LIFERAY_CLICK_TO_CHAT_IMPL_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay CE Collaboration - Liferay CE Click to Chat - Impl.lpkg"
LIFERAY_INVITEMEMBERS_API_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay CE Collaboration - Liferay CE Invite Members - API.lpkg"
LIFERAY_INVITEMEMBERS_IMPL_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay CE Collaboration - Liferay CE Invite Members - Impl.lpkg"
LIFERAY_QUESTIONS_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay CE Collaboration - Liferay CE Questions - Impl.lpkg"
LIFERAY_MARKETPLACE_API_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay Marketplace - API.lpkg"
LIFERAY_MARKETPLACE_IMPL_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay Marketplace - Impl.lpkg"
LIFERAY_LICENSEMANAGER_IMPL_LPKG="${LIFERAY_HOME}/osgi/marketplace/Liferay CE Foundation - Liferay CE License Manager - Impl.lpkg"
LIFERAY_OSGI_STATE_DIR="${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/"

echo "Trying to remove the Commerce LPKG (API and Impl)..."
[[ -f "$LIFEARY_COMMERCE_API_LPKG" ]] && rm -r "$LIFEARY_COMMERCE_API_LPKG" || echo "File $LIFEARY_COMMERCE_API_LPKG does not exist"
[[ -f "$LIFERAY_COMMERCE_IMPL_LPKG" ]] && rm -r "$LIFERAY_COMMERCE_IMPL_LPKG" || echo "File $LIFERAY_COMMERCE_IMPL_LPKG does not exist"
echo "Trying to remove the Commerce LPKG (API and Impl)...[END]"

echo "Trying to remove the Click to Chat Impl..."
[[ -f "$LIFERAY_CLICK_TO_CHAT_IMPL_LPKG" ]] && rm -r "$LIFERAY_CLICK_TO_CHAT_IMPL_LPKG" || echo "File $LIFERAY_CLICK_TO_CHAT_IMPL_LPKG does not exist"
echo "Trying to remove the Click to Chat Impl...[END]"

echo "Trying to remove the Invite Member LPKG (API and Impl)..."
[[ -f "$LIFERAY_INVITEMEMBERS_API_LPKG" ]] && rm -r "$LIFERAY_INVITEMEMBERS_API_LPKG" || echo "File $LIFERAY_INVITEMEMBERS_API_LPKG does not exist"
[[ -f "$LIFERAY_INVITEMEMBERS_IMPL_LPKG" ]] && rm -r "$LIFERAY_INVITEMEMBERS_IMPL_LPKG" || echo "File $LIFERAY_INVITEMEMBERS_IMPL_LPKG does not exist"
echo "Trying to remove the Invite Member LPKG (API and Impl)...[END]"

echo "Trying to remove the Marketplace LPKG (API and Impl)..."
[[ -f "$LIFERAY_MARKETPLACE_API_LPKG" ]] && rm -r "$LIFERAY_MARKETPLACE_API_LPKG" || echo "File $LIFERAY_MARKETPLACE_API_LPKG does not exist"
[[ -f "$LIFERAY_MARKETPLACE_IMPL_LPKG" ]] && rm -r "$LIFERAY_MARKETPLACE_IMPL_LPKG" || echo "File $LIFERAY_MARKETPLACE_IMPL_LPKG does not exist"
echo "Trying to remove the Marketplace LPKG (API and Impl)...[END]"

echo "Trying to remove the License Manager Impl..."
[[ -f "$LIFERAY_LICENSEMANAGER_IMPL_LPKG" ]] && rm -r "$LIFERAY_LICENSEMANAGER_IMPL_LPKG" || echo "File $LIFERAY_LICENSEMANAGER_IMPL_LPKG does not exist"
echo "Trying to remove the License Manager Impl...[END]"

echo "Trying to remove the Questions Impl..."
[[ -f "$LIFERAY_QUESTIONS_LPKG" ]] && rm -r "$LIFERAY_QUESTIONS_LPKG" || echo "File $LIFERAY_QUESTIONS_LPKG does not exist"
echo "Trying to remove the Questions Impl...[END]"

echo "Trying to remove the OSGi State directory (${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/)..."
rm -r "$LIFERAY_OSGI_STATE_DIR"
echo "Trying to remove the OSGi State directory (${LIFERAY_HOME}/osgi/state/org.eclipse.osgi/)...[END]"
