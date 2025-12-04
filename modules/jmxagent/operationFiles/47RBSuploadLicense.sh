#!/bin/bash

############################################################################
# Alepo  : Liferay Application Update License Script for RBS
# Update license script is to update license on selected clusters Application 
############################################################################

# Log file for update license script
BACKUPDATE=`date +%d-%m-%Y-%H-%M-%S`
LOG_FILE=UpdateLicense_$BACKUPDATE.log
LOG="$JMX_HOME/$LOG_FILE"

doProcess(){
	retryCount1=0
	retryCount2=0
	echo "Shutting down RBS server." >> $LOG
	sh $JMX_HOME/operationFiles/49StopRBS.sh
	sleep 5
	echo "Checking status of RBS server - " >> $LOG
	RESULT=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
	if [ "$RESULT" = 1 ]
	then
		echo "Failed to stop RBS server.Trying to stop server again." >> $LOG
		while [ $retryCount1 -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/49StopRBS.sh
			sleep 5
			retryCount1=`expr $retryCount1 + 1`
			RESULT1=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
			if [ "$RESULT1" = 0 ] 
			then
				echo "RBS server stopped." >> $LOG
				break;
			else
				echo "Failed to stop server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT" = 0 ]
	then
		echo "RBS server stopped successfully." >> $LOG
	fi
	echo "Starting RBS server.Please wait." >> $LOG
	sh $JMX_HOME/operationFiles/48StartRBS.sh
	sleep 5
	echo "Checking status of RBS server - " >> $LOG
	RESULT2=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
	if [ "$RESULT2" != 1 ]
	then
		echo "Failed to start RBS server.Trying to start server again." >> $LOG
		while [ $retryCount2 -lt 1 ]
		do	
			sh $JMX_HOME/operationFiles/48StartRBS.sh
			sleep 5
			retryCount2=`expr $retryCount2 + 1`
			RESULT3=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
			if [ "$RESULT3" = 1 ] 
			then
				echo "RBS server started." >> $LOG
				break;
			else 
				echo "Failed to start server" >> $LOG
				echo "<statuscode>1</statuscode>"
			fi
		done
	elif [ "$RESULT2" = 1 ]
	then
		echo "RBS server started successfully." >> $LOG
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
echo "---- Start of Apply license on RBS ----" >> $LOG
echo "Copying license file from $JMX_HOME to $RBS_HOME" >> $LOG
lic_dir=$RBS_HOME/
if [ -f "$lic_dir/Alepo-License.lic" ]; 
then
	echo "Taking backup of existing license file as Alepo-License_backup_"$BACKUPDATE".lic at "$lic_dir >> $LOG
	mv $RBS_HOME/Alepo-License.lic   $RBS_HOME/Alepo-License_backup_$BACKUPDATE.lic
	uploadLicense $lic_dir
else
	echo "No backup file as license file does not exist." >> $LOG
	uploadLicense $lic_dir
fi
sleep 35
echo "---- End of Apply license on RBS ----" >> $LOG
echo "-----------------------------------------------------------------" >> $LOG