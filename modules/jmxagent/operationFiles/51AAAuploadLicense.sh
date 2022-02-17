#!/bin/bash

############################################################################
# Alepo  : Liferay Application Update License Script for AAA
# Update license script is to update license on selected clusters Application 
############################################################################

# Log file for update license script
BACKUPDATE=`date +%d-%m-%Y-%H-%M-%S`
LOG_FILE=UpdateLicense_$BACKUPDATE.log
LOG="$JMX_HOME/$LOG_FILE"

doProcess(){
	retryCount1=0
	retryCount2=0
	echo "Shutting down AAA server." >> $LOG
	sh $JMX_HOME/operationFiles/203StopServer.sh
	sleep 5
	echo "Checking status of AAA server - " >> $LOG
	RESULT=`$AAA_HOME/alepoaaa status | grep stopped |wc -l`
	if [ "$RESULT" = 0 ]
	then
		echo "Failed to stop AAA server.Trying to stop server again." >> $LOG
		while [ $retryCount1 -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/203StopServer.sh
			sleep 5
			retryCount1=`expr $retryCount1 + 1`
			RESULT1=`$AAA_HOME/alepoaaa status | grep stopped |wc -l`
			if [ "$RESULT1" = 1 ] 
			then
				echo "AAA server stopped." >> $LOG
				break;
			else
				echo "Failed to stop server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT" = 1 ]
	then
		echo "AAA server stopped successfully." >> $LOG
	fi
	echo "Starting AAA server.Please wait." >> $LOG
	sh $JMX_HOME/operationFiles/202StartServer.sh
	sleep 5
	echo "Checking status of AAA server - " >> $LOG
	RESULT2=`$AAA_HOME/alepoaaa status | grep running |wc -l`
	if [ "$RESULT2" = 0 ]
	then
		echo "Failed to start AAA server.Trying to start server again." >> $LOG
		while [ $retryCount2 -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/202StartServer.sh
			sleep 5
			retryCount2=`expr $retryCount2 + 1`
			RESULT3=`$AAA_HOME/alepoaaa status | grep running |wc -l`
			if [ "$RESULT3" = 1 ] 
			then
				echo "AAA server started." >> $LOG
				break;
			else 
				echo "Failed to start server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT2" = 1 ]
	then
		echo "AAA server started successfully." >> $LOG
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
echo "---- Start of Apply license on AAA ----" >> $LOG
echo "Copying license file from $JMX_HOME to $AAA_HOME" >> $LOG
lic_dir=$AAA_HOME/
if [ -f "$lic_dir/Alepo-License.lic" ]; 
then
	echo "Taking backup of existing license file as Alepo-License_backup_"$BACKUPDATE".lic at "$lic_dir >> $LOG
	mv $AAA_HOME/Alepo-License.lic   $AAA_HOME/Alepo-License_backup_$BACKUPDATE.lic
	uploadLicense $lic_dir
else
	echo "No backup file as license file does not exist." >> $LOG
	uploadLicense $lic_dir
fi
sleep 35
echo "---- End of Apply license on AAA ----" >> $LOG
echo "-----------------------------------------------------------------" >> $LOG