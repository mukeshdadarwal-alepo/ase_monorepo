#!/bin/bash
RED='\033[0;31m'
GREEN='\033[0;32m'
NC='\033[0m' # No Color
pwd
echo "---------- Push Of all modules starts ---------------------- "
REMOTE=$(git config --get remote.origin.url)
BRANCH=$(git rev-parse --abbrev-ref HEAD)
echo "* Current directory  : ${pwd}"
echo "* Current repository : ${REMOTE} "
echo "* Current branch     : ${BRANCH} "
PUSH_STATUS="remote: remote: Create pull request for feature/BSSI-42: remote: https://bitbucket.org/alepolab/ase_lbss/pull-requests/new?source=feature/BSSI-42&t=1 remote: To bitbucket.org:alepolab/ase_lbss.git AAAEMS.properties CRM.properties Dockerfile.ext GETTING_STARTED.markdown PCRFEMS.properties build build.gradle bundles checkout.sh codequality configs ext git_push.sh git_status.sh gradle gradle.properties gradlew gradlew.bat libs modules platform.bndrun settings.gradle test.sh [new branch] feature/BSSI-42 -> feature/BSSI-42"
define PR_LINK="$(echo $PUSH_STATUS | cut -d' ' -f9)"
echo PR_LINK: $PR_LINK
#python -mwebbrowser ${PR_LINK}
i=0
for directory in *; do
    if [ -d "$directory" ]; then
		cd "$directory"
        PR_LINK="${PR_LINK} $directory" 
        echo 'Item  ${PR_LINK}'
        i=$(( i + 1 ))
        echo $i
		cd ..
    fi
done