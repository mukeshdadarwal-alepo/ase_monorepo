#!/bin/bash

############################################################################
# Alepo  : Liferay Application Update License Script for EMS
# Update license script is to update license on selected clusters Application 
# running on Liferay
############################################################################

# Log file for update license script
BACKUPDATE=`date +%d-%m-%Y-%H-%M-%S`
LOG_FILE=UpdateLicense_$BACKUPDATE.log
LOG="$JMX_HOME/$LOG_FILE"

doProcess(){
	retryCount=0
	echo "Shutting down EMS server." >> $LOG
	sh $JMX_HOME/operationFiles/205StopEMS.sh
	sleep 5
	echo "Checking status of EMS server - " >> $LOG
	RESULT=`ps auxwwww|grep $EMS_HOME | grep -v grep|wc -l`
	if [ "$RESULT" != 0 ]
	then
		echo "Failed to stop EMS server.Trying to stop server again." >> $LOG
		while [ $retryCount -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/205StopEMS.sh
			sleep 5
			retryCount=`expr $retryCount + 1`
			RESULT1=`ps auxwwww|grep $EMS_HOME | grep -v grep|wc -l`
			if [ "$RESULT1" = 0 ] 
			then
				echo "EMS server stopped." >> $LOG
				break;
			else
				echo "Failed to stop server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT" = 0 ]
	then
		echo "EMS server stopped successfully." >> $LOG
	fi
	echo "Starting EMS server.Please wait." >> $LOG
	sh $JMX_HOME/operationFiles/204StartEMS.sh
	sleep 5
	echo "Checking status of EMS server - " >> $LOG
	RESULT2=`ps auxwwww|grep $EMS_HOME | grep -v grep|wc -l`
	if [ "$RESULT2" != 1 ]
	then
		echo "Failed to start EMS server.Trying to start server again." >> $LOG
		while [ $retryCount2 -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/204StartEMS.sh
			sleep 5
			retryCount2=`expr $retryCount2 + 1`
			RESULT3=`ps auxwwww|grep $EMS_HOME | grep -v grep|wc -l`
			if [ "$RESULT3" = 1 ] 
			then
				echo "EMS server started." >> $LOG
				break;
			else 
				echo "Failed to start server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT2" = 1 ]
	then
		echo "EMS server started successfully." >> $LOG
	fi
}

uploadLicense(){
	lic_dir = $1
	mv $JMX_HOME/Alepo-License.lic $lic_dir
	RESULT=$?
	if [ $RESULT -eq 0 ]; then
		echo "Copied license file successfully." >> $LOG
		doProcess;
	else
		echo "Error while copying license file" >> $LOG
		echo "<statuscode>1</statuscode>"
	fi
}

echo "-----------------------------------------------------------------" >> $LOG
echo "---- Start of Apply license on EMS ----" >> $LOG
echo "Copying license file from $JMX_HOME to $EMS_HOME" >> $LOG
lic_dir=$EMS_HOME/conf/ase
if [ -f "$lic_dir/Alepo-License.lic" ]; 
then
	echo "Taking backup of existing license file as Alepo-License_backup_"$BACKUPDATE".lic at "$lic_dir >> $LOG
	mv $EMS_HOME/conf/ase/Alepo-License.lic   $EMS_HOME/conf/ase/Alepo-License_backup_$BACKUPDATE.lic
	uploadLicense $lic_dir
else
	echo "No backup file as license file does not exist." >> $LOG
	uploadLicense $lic_dir
fi
sleep 35
echo "---- End of Apply license on EMS ----" >> $LOG
echo "-----------------------------------------------------------------" >> $LOG