#!/bin/bash
pwd
echo "---------- Push Of all modules starts ---------------------- "
REMOTE=$(git config --get remote.origin.url)
echo "* Current directory  : ${pwd} ------------------------- "
echo "* Current repository : ${REMOTE} ---------------------- "
cd modules/
pwd
for directory in *; do
    if [ -d "$directory" ]; then
        echo "*****************************************************"
		cd "$directory"
		REMOTE=$(git config --get remote.origin.url)
		BRANCH=$(git rev-parse --abbrev-ref HEAD)
		echo "-------------------------- STATUS -------------------------- "
		echo "* Current directory  : ${directory} ------------------------- "
		echo "* Current repository : ${REMOTE} ---------------------------- "
		echo "* Current branch     : ${BRANCH} ---------------------------- "
		git status
		echo "---------- Pushing committed changes to remote repos -------- "
		git push origin $BRANCH
		echo "------------------------------------------------------------- "
		cd ..
    fi
done