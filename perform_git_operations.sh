#!/bin/bash

# Define colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[0;33m'
BLUE='\033[0;34m'
CYAN='\033[0;36m'
BOLD='\033[1m'
NC='\033[0m' # No Color

# Base directory where the modules are located
base_dir="./modules/"

echo -e "Checking directories from: ${base_dir}"
echo

# Read directory names from a file
if [ -f "git_directories_list.txt" ]; then
    IFS=$'\n\r' read -d '' -ra dirs < git_directories_list.txt
    echo -e "${BLUE}Directories to be processed: ${GREEN}${dirs[*]//[[:space:]]/,}${NC}"
else
    echo -e "${RED}Error: 'git_directories_list.txt' file not found.${NC}"
    exit 1
fi

echo

# Read Git commands from a file
if [ -f "git_commands_to_run.txt" ]; then
    IFS=$'\n\r' read -d '' -ra commands < git_commands_to_run.txt
    echo -e "${BLUE}Git commands to be executed: ${commands[*]//$'\n'/, }${NC}"
else
    echo -e "${RED}Error: 'git_commands_to_run.txt' file not found.${NC}"
    exit 1
fi

# Function to print help message
print_help() {
    echo -e "${BOLD}${CYAN}===================================${NC}"
    echo -e "${BOLD}${CYAN}    Git Bulk Operations Script     ${NC}"
    echo -e "${BOLD}${CYAN}===================================${NC}"
    echo
    echo -e "${YELLOW}Description:${NC}"
    echo -e "This script automates Git operations across multiple directories."
    echo -e "It reads directory names from 'git_directories_list.txt' and"
    echo -e "Git commands from 'git_commands_to_run.txt'."
    echo
    echo -e "${YELLOW}Usage:${NC} ./script.sh ${GREEN}<OPTION>${NC}"
    echo
    echo -e "${YELLOW}Options:${NC}"
    echo -e "  ${GREEN}--all-without-subdirs${NC}"
    echo -e "      Execute Git commands in all listed directories."
    echo -e "      Does not process any subdirectories."
    echo
    echo -e "  ${GREEN}--all-with-subdirs${NC}"
    echo -e "      For directories ending with '-web':"
    echo -e "        - Execute Git commands directly in those directories."
    echo -e "      For other directories:"
    echo -e "        - Look for '-api', '-service', '-web' subdirectories"
    echo -e "          and execute Git commands in them if they exist."
    echo
    echo -e "  ${GREEN}--web-only${NC}"
    echo -e "      Execute Git commands only in directories ending with '-web'."
    echo
    echo -e "  ${GREEN}--no-web-no-subdirs${NC}"
    echo -e "      Execute Git commands in directories not ending with '-web'."
    echo -e "      Does not process any subdirectories."
    echo
    echo -e "  ${GREEN}--no-web-with-subdirs${NC}"
    echo -e "      For directories not ending with '-web':"
    echo -e "        - Look for '-api', '-service', '-web' subdirectories"
    echo -e "          and execute Git commands in them if they exist."
    echo
    echo -e "${YELLOW}Example:${NC}"
    echo -e "  ./script.sh --all-with-subdirs"
    echo
    echo -e "${YELLOW}Note:${NC}"
    echo -e "Ensure 'git_directories_list.txt' and 'git_commands_to_run.txt'"
    echo -e "are present in the same directory as this script."
    echo
    echo -e "${BOLD}${CYAN}===================================${NC}"
    exit 0
}

# Parse command-line arguments
parse_args() {
    case "$1" in
        --all-without-subdirs)
            mode="all-without-subdirs"
            ;;
        --all-with-subdirs)
            mode="all-with-subdirs"
            ;;
        --web-only)
            mode="web-only"
            ;;
        --no-web-no-subdirs)
            mode="no-web-no-subdirs"
            ;;
        --no-web-with-subdirs)
            mode="no-web-with-subdirs"
            ;;
        *)
            print_help
            exit 0
            ;;
    esac
}

# Check if command-line argument is provided
if [ "$#" -eq 0 ]; then
    print_help
    exit 0
fi

# Parse command-line arguments
parse_args "$1"

# Function to perform Git operations
perform_git_operations() {
    echo -e "\n${GREEN}Running Git commands in $(pwd)...${NC}"
    for command in "${commands[@]}"; do
        echo "$command"
        eval "$command" || { echo -e "${RED}Command '$command' failed${NC}"; true; }
    done
    echo ""
}

# Get the current working directory
original_dir=$(pwd)

# Loop through each specified directory
for dir in "${dirs[@]}"; do
    full_path="$base_dir$dir"
    echo -e "${YELLOW}Processing $full_path${NC}"

    # Check if the directory exists
    if [[ -d "$full_path" ]]; then
        cd "$full_path" || continue

        # Perform Git operations based on the selected mode
        case "$mode" in
            "all-without-subdirs")
                perform_git_operations
                ;;
            "all-with-subdirs")
                if [[ "$dir" == *"-web" ]]; then
                    perform_git_operations
                else
                    # Look for '-api', '-service', '-web' directories
                    for suffix in "api" "service" "web"; do
                        sub_dir="${dir}-${suffix}"
                        if [ -d "$sub_dir" ]; then
                            echo -e "${YELLOW}Entering $sub_dir${NC}"
                            cd "$sub_dir"
                            perform_git_operations
                            cd ..
                        fi
                    done
                fi
                ;;
            "web-only")
                if [[ "$dir" == *"-web" ]]; then
                    perform_git_operations
                fi
                ;;
            "no-web-no-subdirs")
                if [[ "$dir" != *"-web" ]]; then
                    perform_git_operations
                fi
                ;;
            "no-web-with-subdirs")
                if [[ "$dir" != *"-web" ]]; then
                    # Look for '-api', '-service', '-web' directories
                    for suffix in "api" "service" "web"; do
                        sub_dir="${dir}-${suffix}"
                        if [ -d "$sub_dir" ]; then
                            echo -e "${YELLOW}Entering $sub_dir${NC}"
                            cd "$sub_dir"
                            perform_git_operations
                            cd ..
                        fi
                    done
                fi
                ;;
        esac

        # Return to the original directory
        cd "$original_dir"
    else
        echo -e "${RED}Directory $full_path does not exist.${NC}"
    fi
done

echo -e "\n${GREEN}Completed processing specified directories.${NC}"
