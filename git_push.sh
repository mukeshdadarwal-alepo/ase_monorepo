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
ASE_PUSH_STATUS=$(git push origin $BRANCH 2>&1)
ASE_PR_LINK="$(echo $ASE_PUSH_STATUS | cut -d' ' -f9)"
echo "* Module       :  ase "
echo "* Pull Request :  ${ASE_PR_LINK} "
python -mwebbrowser ${ASE_PR_LINK}
cd modules/
pwd
counter=1
for directory in *; do
    if [ -d "$directory" ]; then
		cd "$directory"
		REMOTE=$(git config --get remote.origin.url)
		BRANCH=$(git rev-parse --abbrev-ref HEAD)
		PUSH_STATUS=$(git push origin $BRANCH 2>&1)
		if [[ $PUSH_STATUS =~ "Everything up-to-date" ]];
		then
			printf "Status - ${GREEN} Everything up-to-date ${NC} On Branch: ${BRANCH} , Repository: ${directory} \n"
			if [[ ${BRANCH} != "develop" ]]; then
				$(git fetch)
				git checkout develop
				git branch -D ${BRANCH}
				git pull origin develop
			fi
		else
			printf "Status - ${RED} NOT STAGGED ${NC} ${directory} \n"
			PR_LINK="$(echo $PUSH_STATUS | cut -d' ' -f9)"
			counter=$(( counter + 1 ))
			echo "* Module       :  ${directory}, On Branch: ${BRANCH} "
			echo "* Pull Request :  ${PR_LINK} "
			python -mwebbrowser ${PR_LINK}
		fi
		cd ..
    fi
done