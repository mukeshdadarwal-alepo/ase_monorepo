#!/bin/sh

###############################################
#### Change these paths as per your Deployment
#### The same ase_patch_utility.sh file can be used for rollback as well, just need to provide backupfile as tar input.
##############################################

export DIST_HOME=/tmp/ase_dist_patch_`date +%Y%m%d_%H%M%S`
export ADMIN_DIST_HOME=$DIST_HOME/ase
export TOMCAT_DIR=tomcat-9.0.43

#########################################
### MAIN
########################################
if [ $# != 1 ]
then
	echo "Invalid Command - No File to process"
	echo "Usage: sh ase_patch_utility.sh tar_file"
	exit -1
fi
rm -rf $DIST_HOME
mkdir -p $ADMIN_DIST_HOME
cp $1 $DIST_HOME
cd $DIST_HOME
echo "Extracting $1 to $DIST_HOME"
tar -xf $1 -C $ADMIN_DIST_HOME

###############################################
#### Change these paths as per your Deployment
##############################################
if [ -z "$LIFERAY_HOME" ]; then
  echo "LIFERAY_HOME environment variable is not defined. These environment variable is needed to run this program"
  echo "Make sure LIFERAY_HOME environment variable is set to the Liferay's intallation path."
  exit 1
else
  echo "LIFERAY_HOME: " $LIFERAY_HOME
fi


###################################
#### Function to copy libs and war
#####################################
install(){
	echo "Copying Required libraries and files to deploy path"
	cp -rf $ADMIN_DIST_HOME/* $LIFERAY_HOME/
}
###################################
#### Function to create backup
#####################################
backup(){
	BACKUP_DIR=$LIFERAY_HOME/../backup/`date +%Y%m%d_%H%M%S`/ase;
	echo "Creating backup directory $BACKUP_DIR"
	
	mkdir -p $BACKUP_DIR/$TOMCAT_DIR/conf
	cp -rf $LIFERAY_HOME/$TOMCAT_DIR/conf/ase $BACKUP_DIR/$TOMCAT_DIR/conf/. 2>/dev/null
	
	while read line  || [ -n "$line" ]         
	do           
		if [[ -n "$line" ]] ; then	
			echo -e "$LIFERAY_HOME/$line"
			mkdir -p "$(dirname $BACKUP_DIR/$line)/"
			mv $LIFERAY_HOME/$line "$(dirname $BACKUP_DIR/$line)" 2>/dev/null	
		fi
	done <$ADMIN_DIST_HOME/backup-file-list.txt
	cp $ADMIN_DIST_HOME/backup-file-list.txt $BACKUP_DIR
	echo "creating backup archive."
	cd $BACKUP_DIR
	tar -cf $BACKUP_DIR-backup.tar * 2>/dev/null
	gzip $BACKUP_DIR-backup.tar 2>/dev/null
	rm -rf $BACKUP_DIR 2>/dev/null
	echo "Backup file created $BACKUP_DIR.tar"
}


#########################################
### MAIN
########################################
echo "Cleaning $LIFERAY_HOME/deploy folder before installing patch, as this folder should not be included in backup"
rm -rf $LIFERAY_HOME/deploy/* 2>/dev/null
backup
install

echo  -en "Clean up for Log4j vulnerabilities ..\n"
zip -q -d $LIFERAY_HOME/elasticsearch7/lib/log4j-core-2.11.1.jar org/apache/logging/log4j/core/lookup/JndiLookup.class
zip -q -d $LIFERAY_HOME/elasticsearch7/lib/log4j-core-2.11.1.jar org/apache/logging/log4j/core/net/JndiManager.class

echo "Patch applied successfully" 

