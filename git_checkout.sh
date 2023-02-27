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
git checkout -b $1
BRANCH=$(git rev-parse --abbrev-ref HEAD)
echo "-------------ASE Changed to branch ${BRANCH}------------------------------------------------ "
cd modules/
pwd
for directory in *; do
    if [ -d "$directory" ]; then
		cd "$directory"
		printf "Status - ${RED} NOT STAGGED ${NC} ${directory} , Current Branch: ${BRANCH}  \n"
		git checkout -b $1
		BRANCH=$(git rev-parse --abbrev-ref HEAD)
		echo "-------------Changed to branch ${BRANCH}------------------------------------------------ "
		cd ..
    fi
done