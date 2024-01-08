#!/bin/bash

# Colors for output formatting
RED='\033[0;31m'
GREEN='\033[0;32m'
NC='\033[0m' # No Color

# Get current git user's name
GIT_USER=$(git config user.name)

# User input for date
echo "Enter the date for checking commits (format: 25-Oct-2023):"
read COMMIT_DATE

# Function to check commits by the current user on a specific date
check_commits() {
    REMOTE=$(git config --get remote.origin.url)
    BRANCH=$(git rev-parse --abbrev-ref HEAD)
    ##echo "* Checking in directory: $(pwd)"
    ##echo "* Current repository: ${REMOTE}"
    ##echo "* Current branch: ${BRANCH}"

    # Using git log to filter commits by the current user and date
    echo "Commits for ${REMOTE} done by ${GIT_USER} on ${COMMIT_DATE}:"
	echo "" 
    git log --author="${GIT_USER}" --since="${COMMIT_DATE} 00:00" --until="${COMMIT_DATE} 23:59" --pretty=format:"%h - %an, %ar : %s"

    echo "-------------------------------------------------------------"
}

# Check commits in the current directory
check_commits

# Check commits in each subdirectory within 'modules/'
cd modules/
for directory in *; do
    if [ -d "$directory" ]; then
        cd "$directory"
        check_commits
        cd ..
    fi
done
