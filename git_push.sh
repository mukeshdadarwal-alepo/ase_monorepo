#!/bin/bash
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[0;33m'
NC='\033[0m' # No Color
pwd
echo "---------- Push Of all modules starts ---------------------- "
REMOTE=$(git config --get remote.origin.url)
BRANCH=$(git rev-parse --abbrev-ref HEAD)
printf "* Current directory  : ${pwd} \n"
printf "* Current repository : ${REMOTE} \n"
printf "* Current branch     : ${YELLOW} ${BRANCH} ${NC} \n"
ASE_PUSH_STATUS=$(git push origin $BRANCH 2>&1)
ASE_PR_LINK="$(echo $ASE_PUSH_STATUS | cut -d' ' -f9)"
printf "* Module       :  ase \n"
printf "* Pull Request :  ${ASE_PR_LINK} \n"
python -mwebbrowser ${ASE_PR_LINK}
cd modules/
pwd
counter=1
i=0
for directory in *; do
    if [ -d "$directory" ]; then
		cd "$directory"
		((i++))
		REMOTE=$(git config --get remote.origin.url)
		BRANCH=$(git rev-parse --abbrev-ref HEAD)
		if [[ $BRANCH == "develop" ]]; then
			printf "Repository $i: ${directory} , On Branch: ${YELLOW} ${BRANCH} ${NC}. Pull Request can't be created! \n"
		else
			PUSH_STATUS=$(git push origin $BRANCH 2>&1)
			if [[ $PUSH_STATUS =~ "Everything up-to-date" ]];
			then
				printf "* Repository $i:  ${directory}, On Branch: ${YELLOW} ${BRANCH} - ${GREEN} Everything up-to-date ${NC} \n"
				$(git fetch)
				git checkout develop
				git branch -D ${BRANCH}
			else
				printf "Status - ${RED} NOT STAGGED ${NC} ${directory} \n"
				PR_LINK="$(echo $PUSH_STATUS | cut -d' ' -f9)"
				counter=$(( counter + 1 ))
				printf "* Repository $i:  ${directory}, On Branch: ${YELLOW} ${BRANCH} ${NC} \n"
				printf "* Pull Request :  ${PR_LINK} \n"
				python -mwebbrowser ${PR_LINK}
			fi
		fi
		cd ..
    fi
done