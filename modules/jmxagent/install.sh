#!/bin/sh
###############################################
#### Change these paths as per your Deployment
##############################################

if [ $# -ne 1 ]; then
    echo "Usage: $0 <input_tar_file>"
    exit 1
fi

INPUT_TAR_FILE=$1

if [ ! -f "$INPUT_TAR_FILE" ]; then
    echo "Error: Input file '$INPUT_TAR_FILE' not found."
    exit 1
fi

if [ -z "$JMX_HOME" ] && [ -z "$JMX_HOME" ]; then
  echo "Make sure JMXAgent is installed and JMX_HOME environment variables are set to the JMX intallation path."
  exit 1
else
  echo "JMX_HOME:  $JMX_HOME"
fi

echo Setting Enviornment Variable

JMXAGENT_TAR_DEST_PATH=/tmp/
JMXAGENT_DIST_HOME=/tmp/JMXAGENT

BACKUP_DIR=$JMX_HOME/../backup/backup-`date +%Y%m%d_%H%M%S`;
echo JMX_HOME=$JMX_HOME
echo JMXAGENT_DIST_HOME=$JMXAGENT_DIST_HOME

current_dir=$(pwd)
echo Current Dir: $current_dir

###################################
#### Function to copy libs and war
#####################################

install(){
	
	dos2unix $JMX_HOME/*.sh > /dev/null 2>&1
	
	echo Installing JMX Agent on your System
	echo Copying Files
	
	cp -rf $JMXAGENT_DIST_HOME/*.* $JMX_HOME/
	mkdir $JMX_HOME/lib/
	mkdir $JMX_HOME/probe/
	mkdir $JMX_HOME/operationFiles/
	mkdir $JMX_HOME/classes/
	
	cp -rf $JMXAGENT_DIST_HOME/lib/*.jar $JMX_HOME/lib/
	cp -rf $JMXAGENT_DIST_HOME/probe/* $JMX_HOME/probe/
	cp -rf $JMXAGENT_DIST_HOME/classes/* $JMX_HOME/classes/
	cp -rf $JMXAGENT_DIST_HOME/operationFiles/* $JMX_HOME/operationFiles/
	
	dos2unix $JMX_HOME/operationFiles/*.sh > /dev/null 2>&1
	
	chmod -R +x $JMX_HOME/*.sh
	chmod -R +x $JMX_HOME/operationFiles/*.sh 

	cd $JMX_HOME
	sh $JMX_HOME/stop.sh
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

###################################
#### Function to extract tar items
#####################################

unTarJmxAgentDist(){
        echo "Extracting dunning tar"
		echo Current Dir: $current_dir
        tar -xzvf $INPUT_TAR_FILE -C $JMXAGENT_TAR_DEST_PATH  > /dev/null 2>&1
        if [ $? -eq 0 ]; then
        echo "Extraction completed successfully."
        else
           echo "Extraction failed."
        exit 1
        fi
}


#########################################
### MAIN
########################################
unTarJmxAgentDist
backup
install

echo Application Deployed Successfully!!!