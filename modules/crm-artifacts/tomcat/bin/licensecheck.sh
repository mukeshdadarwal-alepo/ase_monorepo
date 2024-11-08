#!/bin/bash

############################################################################
# Alepo  : Liferay Application License check Script
# Version: 1.0
# License check script to monitor the Application License File on Liferay
# If expiry date is near it will broadcast message to system user(s).
#
#
# ###### Add license check for license checking to cron jobs
# echo "10 * * * * sh <PATH OF LICENSE CHECK SCRIPT>/licensecheck.sh" >> /var/spool/cron/crontabs/root
#
#
############################################################################

# Application Name for Logging Information
APPNAME="CRM1 Portal"

# Tomcat Home should point to the base tomcat directory e.g /opt/liferay/tomcat
APPHOME="<APP_HOME>"
export PYTHONIOENCODING=utf8

# URL Of the Application.
SERVERIP=<HOST_IP>
SERVERPORT=<HOST_PORT>
CRM_RESPONSE=200

#!/bin/bash                                                                                                                                                                                     
CURL='/usr/bin/curl'
HTTPURL="http://$SERVERIP:$SERVERPORT/rest-services/crm/statuscheck/getLicenseInfo"
CURLARGS="--silent --connect-timeout 10 --max-time 20 -u "external:password" -i -H "Accept:application/json" -X GET"

# Log file for license check script
LOG="$APPHOME/logs/licensecheck.log"
ALERT_THREHOLD="<ALERT_THREHOLD>"
SubjectFile="Subject.txt"
BodyFile="Body.txt"
CLIENT_NAME=<CLIENT_NAME>

LICENSE_CHK ()
{
    echo "`date` Checking License for $APPNAME......"
    echo "-----------------------------------------------------------------"
	jsonResponse=$( $CURL $CURLARGS $HTTPURL | grep DaysRemaining )
    echo "jsonResponse": $jsonResponse
    if [ ! "$jsonResponse" == "" ]; then
        DaysRemaining=$( $CURL $CURLARGS $HTTPURL | grep DaysRemaining | python -c "import sys, json; print json.load(sys.stdin)['DaysRemaining']" )
		echo $DaysRemaining
        GAP=`expr $DaysRemaining - $ALERT_THREHOLD`
		echo "Gap:" $GAP >> $LOG
		echo "Safe Threshold:" $ALERT_THREHOLD >> $LOG
		if [ $GAP -gt 0 ]; then
			echo "License will expire in "$DaysRemaining" Day(s) - SAFE."
		else
			echo "License will expire in "$DaysRemaining" Day(s). - UNSAFE"
	        	echo "sending mail" >> $LOG
		        #perl $APPHOME/bin/EmailAlert_license_expired.pl $DaysRemaining
                
        	        echo -en  ${Subject} > ${APPHOME}/bin/$SubjectFile
                	echo -en ${Body} > ${APPHOME}/bin/$BodyFile
                
			Subject="$CLIENT_NAME Alert !!! License expiry date is near of CRM : $SERVERIP"
        	        Body="Hello,\n This is an automatic alert due to license expiry date is approaching near for CRM at server = $SERVERIP. \n License will expire in $DaysRemaining days.\n \n\n( Note : Please mark this sender as safe to avoid getting this alert in Junk Mail\)\.\n"               
			 /usr/bin/perl $APPHOME/bin/Sendmail.pl $APPHOME/bin/alepoalert.conf $APPHOME/bin/$SubjectFile $APPHOME/bin/$BodyFile
		 
		fi
    else
		CURLARGS="--connect-timeout 10 --max-time 20 -u "external:password" -i -H "Accept:application/json" -X GET"
		response=$( $CURL $CURLARGS $HTTPURL )
		echo "Error!! Server Response" >> $LOG
    fi
    echo "-----------------------------------------------------------------"
}
LICENSE_CHK
echo >> $LOG
echo >> $LOG
