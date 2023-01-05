#!/bin/bash
RED='\033[0;31m'
GREEN='\033[0;32m'
NC='\033[0m' # No Color
pwd
FROM_TAG=$1
TO_TAG=$1
if [ -z "$FROM_TAG" ];then
   printf "Invalid input, Please specify the tag you want to build patch with!\n"
   printf "Usage : sh createPatch.sh <FROM_TAG> [<TO_TAG>] \n"
   printf "parametes :\n"
   printf "FROM_TAG - Mandatory :  Tag from which the patch is to be taken, Excluding the tag version.\n"
   printf "TO_TAG   - Optional  :  Upto which tag the patch is to be taken. The default value is HEAD.\n"
   exit 1
fi
if [ -z "$FROM_TAG" ];then 
	TO_TAG="HEAD"
fi
TOMCAT_VERSION=tomcat-9.0.43
WORKSPACE="/home/alepo/workspace/ase"
MODULES="$WORKSPACE/modules"
BUILD_DIST_PATH=$WORKSPACE/build/dist
PATCH_PATH=$WORKSPACE/build/patch
PATCH_PIPELINE=$WORKSPACE/build/patch/$TOMCAT_VERSION/conf/ase/pipeline/mysql
PATCH_CONTENT=$WORKSPACE/build/patch/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content
rm -rf $PATCH_PATH
mkdir -p $PATCH_PATH/deploy
mkdir -p $PATCH_PATH/metadata
printf " Patch creation start \n"
BRANCH=$(git rev-parse --abbrev-ref HEAD)
printf "* Current directory  : ${pwd} \n"
printf "* Current branch     : ${BRANCH} \n"

DIFF=$(git diff --name-only ${FROM_TAG}..${TO_TAG} --oneline)
IFS=$'\n' read -d '' -r -a changedASEFileList <<<"$DIFF"
echo "Scanning all modules for changes"
for changedFile in "${changedASEFileList[@]}"; do

done

IFS=$'\n' read -d '' -r -a moduleList <$WORKSPACE/AAAEMS.module
ARRAY1=()
for module in "${moduleList[@]}"; do
	IFS=$':' read -d '' -r -a moduleProps <<<"$module"
	MODULEPATH=${moduleProps[0]}
	MODULENAME=${moduleProps[1]}
	ARTIFACT=${moduleProps[2]}
	ARTIFACT=${ARTIFACT//[$'\t\r\n']}
	printf " ********************************************************************************** \n"
	printf " MODULEPATH : #${MODULEPATH}# ,MODULENAME: #${MODULENAME}#, ARTIFACT: #${ARTIFACT}# "	
	cd "$MODULES/$MODULEPATH"
	printf " ***** $MODULES/$MODULEPATH "
	REMOTE=$(git config --get remote.origin.url)
	BRANCH=$(git rev-parse --abbrev-ref HEAD)
	printf "FROM_TAG: ${FROM_TAG} \n"
	fileChanged=0
	DIFF=$(git diff --name-only ${FROM_TAG}..${TO_TAG} --oneline)
	IFS=$'\n' read -d '' -r -a changedFileList <<<"$DIFF"
	echo "Scanning all modules for changes"
	for changedFile in "${changedFileList[@]}"; do
		if [[ $changedFile =~ "project" ]] ;
		then 
		dummy1='';
		else
		if [[ $MODULEPATH != $MODULENAME  ]];then
			if [[ $changedFile == $MODULENAME* ]];then
				echo "$changedFile" >> $PATCH_PATH/metadata/$MODULENAME.txt
				((fileChanged=fileChanged+1))
				if [[ $changedFile == *operations*.txt ]];then
					mkdir -p $PATCH_PIPELINE
					FILE_NAME=$(basename $changedFile)
					echo "Copying files $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/pipeline/mysql/$FILE_NAME $PATCH_PIPELINE/ "
					cp $BUILD_DIST_PATH/$TOMCAT_VERSION/conf/ase/pipeline/mysql/$FILE_NAME $PATCH_PIPELINE/
					echo "conf/ase/pipeline/mysql/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt	
								elif [[ $changedFile == *.properties && $changedFile == *content*  ]];then
										printf "prop file changed : $changedFile \n"
										mkdir -p $PATCH_CONTENT
										cp $MODULES/$MODULENAME/$changedFile $PATCH_CONTENT/
										FILE_NAME=$(basename $changedFile)
										echo "Copying files $BUILD_DIST_PATH/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content/$FILE_NAME $PATCH_CONTENT/ "
										cp $BUILD_DIST_PATH/$TOMCAT_VERSION/webapps/ROOT/WEB-INF/classes/content/$FILE_NAME $PATCH_CONTENT/
										echo "webapps/ROOT/WEB-INF/classes/content/$FILE_NAME" >> $PATCH_PATH/backup-file-list.txt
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
		ARRAY1+=($module)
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
#printf "A11 ${ARRAY1[@]}}"
