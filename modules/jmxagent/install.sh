#!/bin/sh
###############################################
#### Change these paths as per your Deployment
##############################################

if [ -z "$JMX_HOME" ] && [ -z "$JMX_HOME" ]; then
  echo "Make sure JMXAgent is installed and JMX_HOME environment variables are set to the JMX intallation path."
  exit 1
else
  echo "JMX_HOME: " JMX_HOME
fi


echo Setting Enviornment Variable
BACKUP_DIR=$JMX_HOME/../backup/backup-`date +%Y%m%d_%H%M%S`;
echo JMX_HOME=$JMX_HOME
echo JMXAGENT_DIST_HOME=$JMXAGENT_DIST_HOME

current_dir=$(pwd)
echo Current Dir: $current_dir




###################################
#### Function to copy libs and war
#####################################
install(){
	sh $JMX_HOME/stop.sh > /dev/null
	echo Installing JMX Agent on your System
	cd $current_dir
	#echo Cleaning file
	#rm -rf $JMX_HOME/*.*
	echo Copying JAR File
	cp -rf $JMXAGENT_DIST_HOME/*.* $JMX_HOME/
	mkdir $JMX_HOME/lib/
	mkdir $JMX_HOME/probe/
	mkdir $JMX_HOME/operationFiles/
	
	cp -rf $JMXAGENT_DIST_HOME/lib/*.jar $JMX_HOME/lib/
	cp -rf $JMXAGENT_DIST_HOME/probe/* $JMX_HOME/probe/
	cp -rf $JMXAGENT_DIST_HOME/operationFiles/* $JMX_HOME/operationFiles/
	dos2unix -r $JMX_HOME/*.sh
	dos2unix -r $JMX_HOME/operationFiles/*.sh
	chmod -R +x $JMX_HOME/*.sh
	chmod -R +x $JMX_HOME/operationFiles/*.sh
}



###################################
#### Function to create backup
#####################################


backup(){

	mkdir -p $BACKUP_DIR
	echo Creating Backup of Previous Version to  $BACKUP_DIR Directory
	#check app directory exist in root otherwise create the app directory
	cp -rf $JMX_HOME/*.* $BACKUP_DIR 2>/dev/null
	cp -rf $JMX_HOME/lib/*.* $BACKUP_DIR 2>/dev/null
	echo Cleaning JMX - deleting jar, conf and work ...
	#rm -rf $JMX_HOME/*.*
	echo "Creating Backup Archive."
	cd $BACKUP_DIR
	tar -cf $BACKUP_DIR.tar * 2>/dev/null
	gzip $BACKUP_DIR.tar 2>/dev/null
	rm -rf $BACKUP_DIR 2>/dev/null
}

#########################################
### MAIN
########################################
backup
install
echo Application Deployed Successfully!!!