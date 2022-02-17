#!/bin/bash

############################################################################
# Alepo  : Liferay Application Update License Script for HSS
# Update license script is to update license on selected clusters Application 
############################################################################

# Log file for update license script
BACKUPDATE=`date +%d-%m-%Y-%H-%M-%S`
LOG_FILE=UpdateLicense_$BACKUPDATE.log
LOG="$JMX_HOME/$LOG_FILE"

doProcess(){
	retryCount1=0
	retryCount2=0
	echo "Shutting down HSS server." >> $LOG
	sh $JMX_HOME/operationFiles/54StopHSS.sh
	sleep 5
	echo "Checking status of HSS server - " >> $LOG
	RESULT=`$HSS_HOME/hss status | grep stopped |wc -l`
	if [ "$RESULT" = 0 ]
	then
		echo "Failed to stop HSS server.Trying to stop server again." >> $LOG
		while [ $retryCount1 -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/54StopHSS.sh
			sleep 5
			retryCount1=`expr $retryCount1 + 1`
			RESULT1=`$HSS_HOME/hss status | grep stopped |wc -l`
			if [ "$RESULT1" = 1 ] 
			then
				echo "HSS server stopped." >> $LOG
				break;
			else
				echo "Failed to stop server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT" = 1 ]
	then
		echo "HSS server stopped successfully." >> $LOG
	fi
	echo "Starting HSS server.Please wait." >> $LOG
	sh $JMX_HOME/operationFiles/53StartHSS.sh
	sleep 5
	echo "Checking status of HSS server - " >> $LOG
	RESULT2=`$HSS_HOME/hss status | grep running |wc -l`
	if [ "$RESULT2" = 0 ]
	then
		echo "Failed to start HSS server.Trying to start server again." >> $LOG
		while [ $retryCount2 -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/53StartHSS.sh
			sleep 5
			retryCount2=`expr $retryCount2 + 1`
			RESULT3=`$HSS_HOME/hss status | grep running |wc -l`
			if [ "$RESULT3" = 1 ] 
			then
				echo "HSS server started." >> $LOG
				break;
			else 
				echo "Failed to start server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT2" = 1 ]
	then
		echo "HSS server started successfully." >> $LOG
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
echo "---- Start of Apply license on HSS ----" >> $LOG
echo "Copying license file from $JMX_HOME to $HSS_HOME" >> $LOG
lic_dir=$HSS_HOME/
if [ -f "$lic_dir/Alepo-License.lic" ]; 
then
	echo "Taking backup of existing license file as Alepo-License_backup_"$BACKUPDATE".lic at "$lic_dir >> $LOG
	mv $HSS_HOME/Alepo-License.lic   $HSS_HOME/Alepo-License_backup_$BACKUPDATE.lic
	uploadLicense $lic_dir
else
	echo "No backup file as license file does not exist." >> $LOG
	uploadLicense $lic_dir
fi
sleep 35
echo "---- End of Apply license on HSS ----" >> $LOG
echo "-----------------------------------------------------------------" >> $LOG