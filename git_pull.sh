#!/bin/bash
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[0;33m'
NC='\033[0m' # No Color

echo "---------- Pull Of all modules starts ---------------------- "
pwd=$(pwd)
REMOTE=$(git config --get remote.origin.url)
BRANCH=$(git rev-parse --abbrev-ref HEAD)
printf "* Current directory  : ${pwd} \n"
printf "* Current repository : ${REMOTE} \n"
printf "* Current branch     : ${YELLOW} ${BRANCH} ${NC} \n"
git pull origin ${BRANCH}
printf "${GREEN}----------------------------------${NC}\n"

cd modules/

for directory in *; do
    if [ -d "$directory" ]; then
		cd "$directory"
		
		pwd=$(pwd)
		REMOTE=$(git config --get remote.origin.url)
		BRANCH=$(git rev-parse --abbrev-ref HEAD)
		printf "* Current directory  : ${pwd} \n"
        printf "* Current repository : ${REMOTE} \n"
        printf "* Current branch     : ${YELLOW} ${BRANCH} ${NC} \n"
		git pull origin ${BRANCH}
		printf "${GREEN}----------------------------------${NC}\n"
					
		cd ..
    fi
done