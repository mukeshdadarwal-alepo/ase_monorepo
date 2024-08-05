#!/bin/bash

RED='\033[0;31m'
GREEN='\033[0;32m'
ORANGE='\033[0;33m'
NC='\033[0m' # No Color

PRODUCT=$1
DBVENDOR=$2
FROM_TAG=$3
TO_TAG=$4
VERSION_TAG=$5
ENVIRONMENT=$6

if [ -z "$FROM_TAG" ] || [ -z "$PRODUCT" ] || [ -z "$DBVENDOR" ] ;then
   printf "Invalid input, Please specify the tag you want to build patch with!\n"
   printf "Usage : sh createPatch.sh <PRODUCT> <DBVENDOR> <FROM_TAG> [<TO_TAG>] [<VERSION_TAG>] [<ENVIRONMENT>]\n"
   printf "parameters :\n"
   printf "PRODUCT     - (Mandatory) :  Refers to the PRODUCT for ase module  - this is the name of file which contains the patch module details .\n"
   printf "DBVENDOR    - (Mandatory ) :  Database vendor name, this variable is used to copy pipeline files. The default value is mysql Allowed values [ mysql, oracle ].\n"
   printf "FROM_TAG    - (Mandatory) :  Tag for ase module from which the patch is to be taken. Excluding the tag version.\n"
   printf "TO_TAG      - (Optional ) :  Upto for ase module which tag the patch is to be taken. The default value is HEAD.\n"
   printf "VERSION_TAG - (Optional ) :  For which version Tag of Patch to be delivered.The default value is TO_TAG value. If not provided defaults to HEAD.\n"
   printf "ENVIRONMENT - (Optional ) :  For which environment patch to be delivered. The default value is prod Allowed values [ prod, uat ].\n"
   exit 1
fi

if [ -z "$TO_TAG" ];then
        TO_TAG="HEAD"
fi
if [ -z "$ENVIRONMENT" ];then
        ENVIRONMENT="prod"
fi
if [ -z "$VERSION_TAG" ];then
        VERSION_TAG=$TO_TAG
fi
if [ -z "$WORKSPACE" ];then
        echo "Make sure WORKSPACE environment variable is set, to workspace path"
        echo "Exiting .... Please set WORKSPACE env variable"
        exit 0
fi

TOMCAT_VERSION=tomcat-9.0.43
echo "WORKSPACE : $WORKSPACE "
MODULES="$WORKSPACE/modules"
BUILD_DIST_PATH=$WORKSPACE/build/dist
PATCH_PATH=$WORKSPACE/build/patch
PATCH_PIPELINE=$PATCH_PATH/$TOMCAT_VERSION/conf/ase/pipeline/$DBVENDOR
PATCH_CONTENT=$PATCH_PATH/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content
PATCH_PROV_SCRIPT=$PATCH_PATH/$TOMCAT_VERSION/conf/ase/templates/provisioning_script
PATCH_EVENT_SCRIPT=$PATCH_PATH/$TOMCAT_VERSION/conf/ase/scripts
PATCH_LAR=$PATCH_PATH/$TOMCAT_VERSION/conf/ase/menu
PATCH_DB=$PATCH_PATH/$TOMCAT_VERSION/conf/ase/database
PATCH_FILE_NAME=ase-patch-${VERSION_TAG}.tar

rm -rf $PATCH_PATH
mkdir -p $PATCH_PATH/deploy
mkdir -p $PATCH_PATH/metadata

printf " Patch creation start \n"

copy_artifacts_files() {
    local changedFile=$1
    local modulePath=$2
    local moduleName=$3

    if [[ $changedFile == *.lar ]]; then
        printf "${ORANGE}LAR file changed: ${GREEN}$changedFile${NC}\n"
        printf "${ORANGE}There is a change in LAR file, provide it separately as manual import of LAR is needed. Hence excluding it from patch tar file${NC}\n"
    elif [[ $changedFile == *.bnd ]]; then
        printf "${ORANGE}Skipping bnd.bnd file: ${GREEN}$changedFile${NC}\n"
    elif [[ $changedFile == *templates* ]]; then
        local targetDir="$PATCH_PATH/$TOMCAT_VERSION/conf/ase/templates"
        mkdir -p "$targetDir"
        printf "Copying file $MODULES/$modulePath/$changedFile to ${GREEN}$targetDir${NC}\n"
        cp "$MODULES/$modulePath/$changedFile" "$targetDir/"
        echo "$TOMCAT_VERSION/conf/ase/templates/$(basename $changedFile)" >> $PATCH_PATH/backup-file-list.txt
    elif [[ $changedFile == *content/Language.properties ]]; then
        mkdir -p $PATCH_CONTENT
        printf "Copying file $MODULES/$modulePath/$changedFile to ${GREEN}$PATCH_CONTENT/${NC}\n"
        cp "$MODULES/$modulePath/$changedFile" "$PATCH_CONTENT/"
        echo "$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content/Language.properties" >> $PATCH_PATH/backup-file-list.txt
    else
        printf "${ORANGE}Unhandled file type for $moduleName: ${GREEN}$changedFile${NC}\n"
    fi
}

IFS=$'\n' read -d '' -r -a moduleList <$WORKSPACE/${PRODUCT}.module
echo "Scanning all modules for changes"
for module in "${moduleList[@]}"; do
    IFS=$':' read -d '' -r -a moduleProps <<<"$module"
    MODULEPATH=${moduleProps[0]}
    MODULENAME=${moduleProps[1]}
    ARTIFACT=${moduleProps[2]}
    ARTIFACT=${ARTIFACT//[$'\t\r\n']}
    MOD_FROMTAG=${moduleProps[3]}
    MOD_FROMTAG=${MOD_FROMTAG//[$'\t\r\n']}
    MOD_TOTAG=${moduleProps[4]}
    MOD_TOTAG=${MOD_TOTAG//[$'\t\r\n']}
    
    printf "********************************************************************************** \n"
    printf "MODULEPATH:${MODULEPATH} ,MODULENAME:${MODULENAME}, ARTIFACT:${ARTIFACT}, FROM:${MOD_FROMTAG}, TO:${MOD_TOTAG}\n"
    
    cd "$MODULES/$MODULEPATH"
    fileChanged=0
    DIFF=$(git diff --name-only ${MOD_FROMTAG}..${MOD_TOTAG} --oneline)
    IFS=$'\n' read -d '' -r -a changedFileList <<<"$DIFF"
    
    for changedFile in "${changedFileList[@]}"; do
        if [[ $changedFile != *.project ]]; then
            if [[ $MODULENAME == "crm-artifacts" || $MODULENAME == "aaa-ems-artifacts" || $MODULENAME == "aaa-ems-artifacts" ]]; then
                copy_artifacts_files "$changedFile" "$MODULEPATH" "$MODULENAME"
                echo "$MODULENAME/$changedFile" >> $PATCH_PATH/metadata/$MODULENAME.txt
                ((fileChanged=fileChanged+1))
            elif [[ $MODULEPATH != $MODULENAME ]]; then
                if [[ $changedFile == $MODULENAME* ]]; then
                    echo "$changedFile" >> $PATCH_PATH/metadata/$MODULENAME.txt
                    ((fileChanged=fileChanged+1))
                    if [[ $changedFile == *operations*.txt ]]; then
                        mkdir -p $PATCH_PIPELINE
                        FILE_NAME=$(basename $changedFile)
                        printf "Copying files $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/pipeline/$DBVENDOR/${GREEN}$FILE_NAME${NC} $PATCH_PIPELINE/ \n"
                        cp $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/pipeline/$DBVENDOR/$FILE_NAME $PATCH_PIPELINE/
                        echo "${TOMCAT_VERSION}/conf/ase/pipeline/$DBVENDOR/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
                        printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
                    elif [[ $changedFile == *.properties && $changedFile == *content* ]]; then
                        printf "prop file changed : $changedFile \n"
                        mkdir -p $PATCH_CONTENT
                        cp $MODULES/$MODULENAME/$changedFile $PATCH_CONTENT/
                        FILE_NAME=$(basename $changedFile)
                        printf "Copying files $BUILD_DIST_PATH/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content/${GREEN}$FILE_NAME${NC} $PATCH_CONTENT/ \n"
                        cp $BUILD_DIST_PATH/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content/$FILE_NAME $PATCH_CONTENT/
                        echo "${TOMCAT_VERSION}/webapps/ROOT/WEB-INF/classes/content/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
                        printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
                    elif [[ $changedFile == *.lar ]]; then
                        FILE_NAME=$(basename $changedFile)
                        printf "LAR file changed : ${GREEN}$FILE_NAME${NC} \n"
                        printf "${ORANGE}There is change in LAR file, provide it separately as manual import of LAR is needed. Hence excluding it from patch tar file${NC} \n"
                        printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
                    elif [[ $changedFile == *beforesc.txt || $changedFile == *aftersc.txt ]]; then
                        printf "Event Script file changed : $changedFile \n"
                        mkdir -p $PATCH_EVENT_SCRIPT
                        FILE_NAME=$(basename $changedFile)
                        printf "Copying file $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/scripts/${GREEN}$FILE_NAME${NC} $PATCH_EVENT_SCRIPT/ \n"
                        cp $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/scripts/$FILE_NAME $PATCH_EVENT_SCRIPT/
                        echo "${TOMCAT_VERSION}/conf/ase/scripts/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
                        printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
                    elif [[ $changedFile == *.bsh ]]; then
                        printf "Provisioning Script file changed : $changedFile \n"
                        mkdir -p $PATCH_PROV_SCRIPT
                        FILE_NAME=$(basename $changedFile)
                        printf "Copying file $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/templates/provisioning_script/${GREEN}$FILE_NAME${NC} $PATCH_PROV_SCRIPT/ \n"
                        cp $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/templates/provisioning_script/$FILE_NAME $PATCH_PROV_SCRIPT/
                        echo "${TOMCAT_VERSION}/conf/ase/templates/provisioning_script/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
                        printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
                    fi
                fi
            else
                echo "$MODULENAME/$changedFile" >> $PATCH_PATH/metadata/$MODULENAME.txt
                ((fileChanged=fileChanged+1))
            fi
        fi
    done
    
    printf "${RED}Number of files changed in module $MODULENAME : ${fileChanged} ${NC}  \n"
    if [[ $fileChanged > 0 ]]; then
        printf "Copying ARTIFACT :${GREEN}$ARTIFACT${NC} \n"
        if [[ $ARTIFACT == *.jar ]]; then
           cp $BUILD_DIST_PATH/osgi/modules/$ARTIFACT $PATCH_PATH/deploy
           echo "osgi/modules/$ARTIFACT" >> $PATCH_PATH/backup-file-list.txt
        elif [[ $ARTIFACT == *.war ]]; then
           cp $BUILD_DIST_PATH/osgi/war/$ARTIFACT $PATCH_PATH/deploy
           echo "osgi/war/$ARTIFACT" >> $PATCH_PATH/backup-file-list.txt
        fi
    fi
    cd "$WORKSPACE"
done

cd $WORKSPACE/modules/database
DB_DIFF=$(git diff --name-only ${FROM_TAG}..${TO_TAG})
for changedDBFile in $DB_DIFF; do
    if [ -f "$changedDBFile" ]; then
        # Remove the database vendor folder from the path
        file_name=$(basename "$changedDBFile")
        target_dir="$PATCH_DB"
        mkdir -p "$target_dir"
        printf "Copying changed database file: ${GREEN}$changedDBFile${NC} to $target_dir\n"
        cp "$changedDBFile" "$target_dir/"
        echo "${TOMCAT_VERSION}/conf/ase/database/$file_name" >> $PATCH_PATH/backup-file-list.txt
    else
        printf "${RED}Changed database file not found: $changedDBFile${NC}\n"
    fi
done

if [ -z "$WORKSPACE" ]; then
    echo "WORKSPACE environment variable is not set. Skipping git.properties update."
else
    SOURCE_GIT_PROPERTIES="$WORKSPACE/build/dist/git.properties"
    DEST_GIT_PROPERTIES="$WORKSPACE/build/patch/git.properties"

    mkdir -p "$(dirname "$DEST_GIT_PROPERTIES")"

    if [ -f "$SOURCE_GIT_PROPERTIES" ]; then
        cp "$SOURCE_GIT_PROPERTIES" "$DEST_GIT_PROPERTIES"
        echo "Copied git.properties from build/dist to build/patch"

        if grep -q "^version_tag=" "$DEST_GIT_PROPERTIES"; then
            sed -i "s/^version_tag=.*/version_tag=$VERSION_TAG/" "$DEST_GIT_PROPERTIES"
        else
            echo "version_tag=$VERSION_TAG" >> "$DEST_GIT_PROPERTIES"
        fi
        echo "Updated $DEST_GIT_PROPERTIES with version_tag=$VERSION_TAG"
    else
        echo "version_tag=$VERSION_TAG" > "$DEST_GIT_PROPERTIES"
        echo "Created new $DEST_GIT_PROPERTIES with version_tag=$VERSION_TAG"
    fi
fi

cd "$WORKSPACE/build/patch"

echo "Creating tar file..."
if command -v pv >/dev/null 2>&1; then
    # If pv is available, use it to show progress
    find . -type f -not -path "./metadata/*" -print0 | \
    pv -l -s $(find . -type f -not -path "./metadata/*" | wc -l) | \
    tar --null -T - -cf "$PATCH_FILE_NAME"
else
    # If pv is not available, use a simple progress indicator
    total_files=$(find . -type f -not -path "./metadata/*" | wc -l)
    current_file=0
    find . -type f -not -path "./metadata/*" -print0 | \
    while IFS= read -r -d '' file; do
        ((current_file++))
        echo -ne "Processing file $current_file of $total_files\r"
        tar -rf "$PATCH_FILE_NAME" "$file"
    done
    echo # Move to a new line after the progress indicator
fi

echo "Tar file created. Compressing..."

# Compress with gzip and show progress
gzip -v "$PATCH_FILE_NAME"

# ... (previous parts of the script remain unchanged)

echo "Patch created successfully: ${PATCH_FILE_NAME}.gz"
echo "Patch size: $(du -h "${PATCH_FILE_NAME}.gz" | cut -f1)"

# Check for LAR file changes and copy if necessary
echo "Checking for LAR file changes..."
LAR_CHANGES=$(grep -E "\.lar$" $PATCH_PATH/metadata/crm-artifacts.txt)

if [ -n "$LAR_CHANGES" ]; then
    echo "LAR file changes detected. Copying LAR files to patch folder..."
    while IFS= read -r lar_file; do
        lar_filename=$(basename "$lar_file")
        source_path="$MODULES/crm-artifacts/tomcat/conf/ase/menu/$lar_filename"
        destination_path="$WORKSPACE/build/patch/$lar_filename"
        
        if [ -f "$source_path" ]; then
            cp "$source_path" "$destination_path"
            echo "Copied $lar_filename to $destination_path"
        else
            echo "Warning: $lar_filename not found in source directory"
        fi
    done <<< "$LAR_CHANGES"
    
    echo "LAR files copied successfully."
else
    echo "No LAR file changes detected."
fi

echo "Patch creation process completed."
