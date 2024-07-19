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
   printf "Usage : sh createPatch.sh <DBVENDOR> <FROM_TAG> [<TO_TAG>] \n"
   printf "parametes :\n"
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
#WORKSPACE="/home/alepo/workspace/ase"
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
BRANCH=$(git rev-parse --abbrev-ref HEAD)
DIFF=$(git diff --name-only ${FROM_TAG}..${TO_TAG} --oneline)
printf "FROM_TAG: ${FROM_TAG}, TO_TAG: ${TO_TAG} \n"
IFS=$'\n' read -d '' -r -a changedASEFileList <<<"$DIFF"
echo "Scanning all ase & common directory for changes with ENVIRONMENT : ${ENVIRONMENT} "
for changedASEFile in "${changedASEFileList[@]}"; do
        #printf "###### File changed :${RED} $changedASEFile ${NC}\n"
        if [[ $changedASEFile == *configs/common* && $changedASEFile != *portal-ext.properties && $changedASEFile != *server.xml* && $changedASEFile != *.sh ]] ;then
                printf "File changed :${RED} $changedASEFile ${NC}\n"
                prefix="configs/common/"
                changedASEFile=${changedASEFile#"$prefix"}
                #Creating directory if not exist
                mkdir -p $PATCH_PATH/$(dirname "$changedASEFile")
                #printf "copying files To   $PATCH_PATH/$changedASEFile \n"
                #Copy file from dist bundle to patch location
                cp $BUILD_DIST_PATH/$changedASEFile $PATCH_PATH/$changedASEFile
                echo "$changedASEFile" >> $PATCH_PATH/backup-file-list.txt
        fi
        if [[ $changedASEFile == *configs/${ENVIRONMENT}* && $changedASEFile != *portal-ext.properties && $changedASEFile != *server.xml* && $changedASEFile != *.sh ]] ;then
                printf "File changed :${RED} $changedASEFile ${NC}\n"
                prefix="configs/${ENVIRONMENT}/"
                changedASEFile=${changedASEFile#"$prefix"}
                #printf "Creating directory if not exist: $PATCH_PATH/$(dirname "$changedASEFile") \n"
                mkdir -p $PATCH_PATH/$(dirname "$changedASEFile")
                #printf "copying files From $BUILD_DIST_PATH/$changedASEFile \n"
                printf "copying files To   $PATCH_PATH/$changedASEFile \n"
                cp $BUILD_DIST_PATH/$changedASEFile $PATCH_PATH/$changedASEFile
                echo "$changedASEFile" >> $PATCH_PATH/backup-file-list.txt
        fi
done
echo "Start patch creation for modules "
### <PRODUCT>.module is the metadata for all modules deployed on the portal
### The format is <MODULEPATH>:<MODULENAME>:<ARTIFACT> The MODULEPATH is relative to ase/modules folder
### e.g aaa-ems:aaa-ems:com.alepo.aaa.ems.rest.api*.jar
### e.g aaa-server/aaa-server-api:aaa-server-api:com.alepo.aaa.ems.server.api*.jar - In this example the aaa-server-api module is inside the aaa-server thats why module path and module differs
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
        REMOTE=$(git config --get remote.origin.url)
        BRANCH=$(git rev-parse --abbrev-ref HEAD)
        fileChanged=0
        DIFF=$(git diff --name-only ${MOD_FROMTAG}..${MOD_TOTAG} --oneline)
        IFS=$'\n' read -d '' -r -a changedFileList <<<"$DIFF"
        for changedFile in "${changedFileList[@]}"; do
                if [[ $changedFile != *.project ]] ;then
                        if [[ $MODULEPATH != $MODULENAME  ]];then
                                if [[ $changedFile == $MODULENAME* ]];then
                                        echo "$changedFile" >> $PATCH_PATH/metadata/$MODULENAME.txt
                                        ((fileChanged=fileChanged+1))
                                        ### The following section is just to copy *operations*.txt or language resource files *.properties , jar and war are copied in the end of the loop lower
                                        if [[ $changedFile == *operations*.txt ]];then
                                                mkdir -p $PATCH_PIPELINE
                                                FILE_NAME=$(basename $changedFile)
                                                printf "Copying files $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/pipeline/$DBVENDOR/${GREEN}$FILE_NAME${NC} $PATCH_PIPELINE/ \n"
                                                cp $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/pipeline/$DBVENDOR/$FILE_NAME $PATCH_PIPELINE/
                                                echo "${TOMCAT_VERSION}/conf/ase/pipeline/$DBVENDOR/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
					        printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
                                        elif [[ $changedFile == *.properties && $changedFile == *content*  ]];then
                                                printf "prop file changed : $changedFile \n"
                                                mkdir -p $PATCH_CONTENT
                                                cp $MODULES/$MODULENAME/$changedFile $PATCH_CONTENT/
                                                FILE_NAME=$(basename $changedFile)
                                                printf "Copying files $BUILD_DIST_PATH/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content/${GREEN}$FILE_NAME${NC} $PATCH_CONTENT/ \n"
                                                cp $BUILD_DIST_PATH/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content/$FILE_NAME $PATCH_CONTENT/
                                                echo "${TOMCAT_VERSION}/webapps/ROOT/WEB-INF/classes/content/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
						printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
					elif [[ $changedFile == *.lar ]];then
						FILE_NAME=$(basename $changedFile)
                                                printf "LAR file changed : ${GREEN}$FILE_NAME${NC} \n"
                                                printf "${ORANGE}There is change in LAR file, provide it separately as manual import of LAR is needed. Hence excluding it from patch tar file${NC} \n"
						printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
					elif [[ $changedFile == *beforesc.txt || $changedFile == *aftersc.txt ]];then
                                                printf "Event Script file changed : $changedFile \n"
                                                mkdir -p $PATCH_EVENT_SCRIPT
						FILE_NAME=$(basename $changedFile)
                                                printf "Copying file $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/scripts/${GREEN}$FILE_NAME${NC} $PATCH_EVENT_SCRIPT/ \n"
                                                cp $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/scripts/$FILE_NAME $PATCH_EVENT_SCRIPT/
                                                echo "${TOMCAT_VERSION}/conf/ase/scripts/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
						printf "${GREEN}-------------------------------------------------------------------------------------------------------------------------------${NC} \n"
					elif [[ $changedFile == *.bsh ]];then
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
        printf "${RED}Number of file changed in module $MODULENAME : ${fileChanged} ${NC}  \n"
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
cd $PATCH_PATH
printf "********************************************************************************** \n"
printf "${GREEN}Copying database folder${NC} \n"
mkdir -p $PATCH_DB
cp $WORKSPACE/modules/database/Oracle/* $PATCH_DB
printf "********************************************************************************** \n"

# Add or update git.properties file
if [ -z "$WORKSPACE" ]; then
    echo "WORKSPACE environment variable is not set. Skipping git.properties update."
else
    SOURCE_GIT_PROPERTIES="$WORKSPACE/build/dist/git.properties"
    DEST_GIT_PROPERTIES="$WORKSPACE/build/patch/git.properties"

    # Ensure the destination directory exists
    mkdir -p "$(dirname "$DEST_GIT_PROPERTIES")"

    if [ -f "$SOURCE_GIT_PROPERTIES" ]; then
        # Copy the file
        cp "$SOURCE_GIT_PROPERTIES" "$DEST_GIT_PROPERTIES"
        echo "Copied git.properties from build/dist to build/patch"

        # Check if version_tag already exists in the copied file
        if grep -q "^version_tag=" "$DEST_GIT_PROPERTIES"; then
            # If it exists, update it
            sed -i "s/^version_tag=.*/version_tag=$VERSION_TAG/" "$DEST_GIT_PROPERTIES"
        else
            # If it doesn't exist, append it
            echo "version_tag=$VERSION_TAG" >> "$DEST_GIT_PROPERTIES"
        fi
        echo "Updated $DEST_GIT_PROPERTIES with version_tag=$VERSION_TAG"
    else
        # If the source file doesn't exist, create a new one at the destination
        echo "version_tag=$VERSION_TAG" > "$DEST_GIT_PROPERTIES"
        echo "Created new $DEST_GIT_PROPERTIES with version_tag=$VERSION_TAG"
    fi
fi

tar -cf $PATCH_FILE_NAME --exclude=metadata * 2>/dev/null
gzip $PATCH_FILE_NAME 2>/dev/null
echo "Patch created successfully"
