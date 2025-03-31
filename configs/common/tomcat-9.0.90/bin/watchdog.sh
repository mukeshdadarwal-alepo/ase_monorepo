#!/bin/bash

############################################################################
# Alepo  : Liferay Application Watchdog Script
# Version: 1.0
# Watchdog script to monitor the Application running on Liferay
# If service is down it will try to start service, if failure to start
# then it will broadcast message to logged in system users.
#
#
# ###### Add watchdog for service monitoring to cron jobs
# echo "10 * * * * sh <PATH OF WATCH DOG SCRIPT>/watchdog.sh" >> /var/spool/cron/crontabs/root
#
#
############################################################################
export ORACLE_HOME=/u01/app/oracle/product/11.2.0/db_1
export ORACLE_SID=orcl
export ORACLE_LIB=/opt/oracle/lib32/
export RBS_HOME=/home/alepo/alepoaaa
export JAVA_HOME=/usr/java/jdk1.8.0_101/
export JRE_HOME=/usr/java/jdk1.8.0_101/
export CATALINA_WICKET_BASE=/home/alepo/liferay-portal-5.2.3/tomcat-5.5.35
export CATALINA_WICKET_HOME=/home/alepo/liferay-portal-5.2.3/tomcat-5.5.35
export EMS_HOME=/home/alepo/liferay-portal-5.2.3/tomcat-5.5.35
export LD_LIBRARY_PATH=:/usr/local/alepo/rbsisp/:/opt/oracle/lib32/


# Application Name for Logging Information
APPNAME="Admin Server"

# Tomcat Home should point to the base tomcat directory e.g /opt/liferay/tomcat
APPHOME="/home/alepo/liferay-portal-5.2.3/tomcat-5.5.35"

# URL Of the Application.
APPURL="http://localhost:8080"


# Log file for watchdog script
LOG="$APPHOME/logs/Watchdog.log"
ADMIN="wget -t 5 -T 10 --spider --append-output=$LOG $APPURL"

ADMIN_CHK ()
{
        echo "`date` Checking $APPNAME......" >> $LOG
        echo "-----------------------------------------------------------------" >> $LOG
        $ADMIN
        result=$?
        echo "-----------------------------------------------------------------" >> $LOG
        if [ $result -gt 0 ]; then
             echo "`date` $APPNAME not responding need to restart" >> $LOG
             echo "`date` Trying to stop $APPNAME..." >> $LOG
             sh $APPHOME/bin/shutdown.sh >> $LOG
             sleep 5
             echo "`date` Starting Apache Tomcat...." >> $LOG
             sh $APPHOME/bin/startup.sh >> $LOG
            perl /home/alepo/alepoaaa/Watchdog/Sendmail.pl JAVA_Admin

        else
             echo "`date` Self check is done $APPNAME is working." >> $LOG
#	     data=`curl -k  -H "Content-Type: text/xml; charset=utf-8" -H "SOAPAction:readUserDetails"  -d @$APPHOME/readUserDetails.xml  "http://172.16.100.237:8080/tunnel-web/axis/Portlet_ase_OperationsDomainService"`
#	match=${data#*<lastName }
#	match1=${match%%</lastName*}
#	count=`echo $match1 | grep chand | wc -l`
	#echo $count
#		if [ "$count" -ne "1" ];then
#			echo "`date` Java Service is up but soap response is not ok. Sending mail" >> $LOG
#			perl /home/alepo/alepoaaa/Watchdog/Sendmail_SOAPCheck.pl JAVA_Admin
#		fi
        fi
}
ADMIN_CHK
echo >> $LOG
echo >> $LOG
