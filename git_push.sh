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
git status
git push origin $BRANCH
cd modules/
pwd
echo $counter
for directory in *; do
    if [ -d "$directory" ]; then
		cd "$directory"
		REMOTE=$(git config --get remote.origin.url)
		BRANCH=$(git rev-parse --abbrev-ref HEAD)
		PUSH_STATUS=$(git push origin $BRANCH 2>&1)
		echo  $PUSH_STATUS
		((counter++))
		if [[ $PUSH_STATUS =~ "Everything up-to-date" ]];
		then
			printf "Status - ${GREEN} Everything up-to-date ${NC} ${directory} \n"
		else
			printf "Status - ${RED} NOT STAGGED ${NC} ${directory} \n"
		fi
		cd ..
    fi
done
echo ' Number of modules checked $counter'