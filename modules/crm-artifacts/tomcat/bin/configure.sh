#!/bin/sh

###########################################################################################
###Function to perform all configuration task(Watchdog, entry in rc.local, log rotation)
###########################################################################################


toUpper() {
   echo $1 | tr  "[:lower:]" "[:upper:]"
}

configure(){
#Creating a WatchDog copy from the default watchdog.
MODULE_NAME=$1
STARTUP_FILE=$2
SERVER_HOME=$3
LAR_FILE=$4

SHUTDOWN_FILE="/bin/shutdown.sh"
WATCHDOG_FILE="watchdog.sh"
EMAILALERT_FILE="EmailAlert.pl"

if [ $MODULE_NAME == "DUNNING" ]; then
	ADMIN_DIST_HOME=$DUNNING_DIST_HOME	
	WATCHDOG_FILE="Watchdog.sh"
elif [ $MODULE_NAME == "WSRC" ]; then
	ADMIN_DIST_HOME=$WSRC_DIST_HOME
	EMAILALERT_FILE="WicketEmailAlert.pl" 
	WATCHDOG_FILE="Wicket_Watchdog.sh"
elif [ $MODULE_NAME == "JMXAGENT" ]; then
	ADMIN_DIST_HOME=$JMXAGENT_DIST_HOME	
fi
if [ $MODULE_NAME == "JMXAGENT" ]; then
   WATCHDOG_FILE=${SERVER_HOME}$WATCHDOG_FILE
   EMAILALERT_FILE=${SERVER_HOME}$EMAILALERT_FILE
else
   WATCHDOG_FILE=${SERVER_HOME}bin/$WATCHDOG_FILE
   EMAILALERT_FILE=${SERVER_HOME}bin/$EMAILALERT_FILE
fi

if [ ! -f $WATCHDOG_FILE ]; then
  	cp -rf $WATCHDOG_FILE.default $WATCHDOG_FILE 2>/dev/null
        echo -en "Please enter Application IP for configuring watchdog : "
        read APP_IP
        sed -i "/^SERVERIP*/c\SERVERIP=\"$APP_IP\"" $WATCHDOG_FILE

        sed -i "/^APPNAME*/c\APPNAME=\"$MODULE_NAME\"" $WATCHDOG_FILE
        
        sed -i "/^APPHOME*/c\APPHOME=\"$SERVER_HOME\"" $WATCHDOG_FILE

        echo -en "Please enter the Application Port (please enter the port where you are planning to run the application, change accordingly in server.xml too): "
        read APP_PORT
        sed -i "/^SERVERPORT*/c\SERVERPORT=\"$APP_PORT\"" $WATCHDOG_FILE

	if [ $MODULE_NAME == "CRM" ]; then
                sed -i "s/port\=\"8080\"/port=\"${APP_PORT}\"/"   ${SERVER_HOME}/conf/server.xml
                sed -i "/^STARTUP_FILE*/c\STARTUP_FILE=\"$STARTUP_FILE\"" $WATCHDOG_FILE
                sed -i "/^SHUTDOWN_FILE*/c\SHUTDOWN_FILE=\"$SHUTDOWN_FILE\"" $WATCHDOG_FILE
        elif [ $MODULE_NAME == "DUNNING" ]; then
                sed -i "/^STARTUP_FILE*/c\STARTUP_FILE=\"$STARTUP_FILE start\"" $WATCHDOG_FILE
                sed -i "/^SHUTDOWN_FILE*/c\SHUTDOWN_FILE=\"$STARTUP_FILE stop\"" $WATCHDOG_FILE
        elif [ $MODULE_NAME == "WSRC" ]; then
                sed -i "/^STARTUP_FILE*/c\STARTUP_FILE=\"$STARTUP_FILE\"" $WATCHDOG_FILE
                sed -i "/^SHUTDOWN_FILE*/c\SHUTDOWN_FILE=\"$SHUTDOWN_FILE\"" $WATCHDOG_FILE
                sed -i "/^SERVERPORT*/c\SERVERPORT=\"$APP_PORT\"" $WATCHDOG_FILE
        elif [ $MODULE_NAME == "JMXAGENT" ]; then
                sed -i "/^STARTUP_FILE*/c\STARTUP_FILE=\"$STARTUP_FILE\"" $WATCHDOG_FILE
                sed -i "/^SHUTDOWN_FILE*/c\SHUTDOWN_FILE=\"/bin/stop.sh\"" $WATCHDOG_FILE
                sed -i "/^EMAILALERT_FILE*/c\EMAILALERT_FILE=\"EMAILALERT_FILE\"" $WATCHDOG_FILE
        fi
        chmod 0666 $WATCHDOG_FILE

fi

if [ ! -f $EMAILALERT_FILE ]; then
	if [ $MODULE_NAME != "WSRC" ]; then        	
		cp -rf $EMAILALERT_FILE.default $EMAILALERT_FILE 2>/dev/null	
	fi
                       
        echo -en "Please enter the SMTP IP/host: "
        read SMTP_HOST
        sed -i "/^use constant SMTPHOST*/c\use constant SMTPHOST                  => '$SMTP_HOST'; #Email Server" $EMAILALERT_FILE

        echo -en "Please enter the Client name: "
        read CLIENT_NAME
        sed -i "/^use constant CLIENT_NAME*/c\use constant CLIENT_NAME            => '$CLIENT_NAME';  #Client Name to appear in subject" $EMAILALERT_FILE

        echo -en "Please enter FROM email address : "
        read FROM_ADD
        sed -i "/^use constant FROM*/c\use constant FROM                          => '$FROM_ADD'; #From Email Address" $EMAILALERT_FILE


        echo -en "Please enter TO email address : "
        read TO_ADD
        sed -i "/^use constant ALEPOMAILID*/c\use constant ALEPOMAILID            => '$TO_ADD'; #To Email Address" $EMAILALERT_FILE

        sed -i "/^\$SERVERIP=*/c\$SERVERIP=\"$APP_IP\";" $EMAILALERT_FILE

        MODULE_NAME1=$MODULE_NAME$MODULE_NO
        sed -i "/^\$APPNAME=*/c\$APPNAME=\"$MODULE_NAME1\";" $EMAILALERT_FILE
        
        chmod 0666 $EMAILALERT_FILE

fi

echo -en "please enter application user: "
read UNAME

#ADDED to check so that only non root user can installed the product.
if [ "$UNAME" == "root" ]; then
   echo -en "\033[31m Product can not be installed with root user,Please create some other user\033[0m \n"
   exit 1 ;
fi

#ADDED to check in case user is left blank.
if [ "$UNAME" == "" ]; then
   echo -en "Please enter user name,cannot be left blank. \n"
   exit 1 ;
fi

##Capturing All the already configured crontab to preserve already configured crons
cron_entry=`crontab -l -u $UNAME >> /tmp/cronentry`

##To Check if Crontab is already present
crontab_exists1= `crontab -l -u $UNAME | grep  "${SERVER_HOME}bin/$WATCHDOG_FILE"`

if [ "${crontab_exists1}" == "" ] ; then
#Alert Configuration in Cron
echo "*/5 * * * * /bin/sh $WATCHDOG_FILE" >> /tmp/cronentry
crontab -u $UNAME /tmp/cronentry

fi

##restart entry

# Setting env and Alepo start on system boot

if [ "$(whoami)" == "root"  ] ; then
        echo `source /etc/bashrc`
        echo `source /etc/profile`

 	Line_Number_obtained=`grep -n -m1 $SERVER_HOME $RCDFILE | cut -d":" -f1`
        #echo $Line_Number_obtained"-------------------------LINE NUMBER"
 	if [ $MODULE_NAME == "DUNNING"  ] ; then
                Line_To_Write="su - $UNAME -c \"sh ${SERVER_HOME}$STARTUP_FILE start\""
        else
                Line_To_Write="su - $UNAME -c \"sh ${SERVER_HOME}$STARTUP_FILE\""
        fi
        if [ "${Line_Number_obtained}" != "" ]; then
                sed -i "$Line_Number_obtained c\ $Line_To_Write" $RCDFILE
        else
                echo "#PORTAL_START" >> $RCDFILE
                echo $Line_To_Write >> $RCDFILE
                echo "#PORTAL_STOP" >> $RCDFILE
        fi
        #Start the application
fi

##log rotation
logFile="Alepo${MODULE_NAME}LogRotate"
logrotateFile="/tmp/Alepo${MODULE_NAME}LogRotate"
if [ ! -f /etc/logrotate.d/$logFile ] ; then
if [ "$(whoami)" == "root"  ] ; then
  echo "\"${SERVER_HOME}/logs/*.log*\" {" >> $logrotateFile 
  echo "copytruncate" >> $logrotateFile
  echo "missingok" >> $logrotateFile
  echo "notifempty" >> $logrotateFile
  echo "compress" >> $logrotateFile
  echo "size 300M" >> $logrotateFile
  echo "start 1" >> $logrotateFile
  echo "rotate 365" >> $logrotateFile
  echo "sharedscripts" >> $logrotateFile
  echo "postrotate" >> $logrotateFile
  echo "/bin/find ${SERVER_HOME}/logs/ -type f -mtime +45 -name \"*.log*\" -exec rm -fr {} \;" >> $logrotateFile
  echo "endscript" >> $logrotateFile
  echo "}" >> $logrotateFile
  cp --backup --force $logrotateFile /etc/logrotate.d/
  rm -rf $logrotateFile
  
  ##To Check if Crontab is already present
  crontab_exists=`crontab -l -u $UNAME | grep  $logFile`
  if [ "${crontab_exists}" == "" ] ; then
     echo "* * * * * nice -n 10 /usr/sbin/logrotate /etc/logrotate.d/$logFile" >> /tmp/cronentry
     crontab -u $UNAME /tmp/cronentry
  fi
fi
fi

if [ $MODULE_NAME == "CRM" ]; then

	#set license expiry
	LICENSE_PATH="${SERVER_HOME}bin/"
	LICENSE_FILE=$LICENSE_PATH"LicenseExpiry.sh"
        SENDMAIL_FILE=$LICENSE_PATH"SendMail_LicenceExpiry.pl"
	sed -e "s|/\usr\/local\/|$SERVER_HOME\/|g" $LICENSE_FILE  > $LICENSE_PATH"LicenseExpiry.sh_temp"
	mv $LICENSE_PATH"LicenseExpiry.sh_temp" $LICENSE_FILE
        
        
	sed -e "s|FROM_EMAIL|$FROM_ADD|g" $SENDMAIL_FILE > $LICENSE_PATH"SendMail_LicenceExpiry.pl_temp"
	sed -e "s|TO_MAIL1|$TO_ADD|g" $LICENSE_PATH"SendMail_LicenceExpiry.pl_temp" > $SENDMAIL_FILE
	sed -e "s|SMTP_HOST|$SMTP_HOST|g" $SENDMAIL_FILE > $LICENSE_PATH"SendMail_LicenceExpiry.pl_temp"
        mv $LICENSE_PATH"SendMail_LicenceExpiry.pl_temp" $SENDMAIL_FILE
         
        crontab_exists3=`crontab -l -u $UNAME | grep  $LICENSE_FILE`
        if [ "${crontab_exists3}" == ""  ] ; then
		echo "30 5 * * *  $LICENSE_FILE" >> /tmp/cronentry
 		echo ""
		crontab -u $UNAME /tmp/cronentry
 	fi
        rm -rf /tmp/cronentry
	
	chmod 0666 $LICENSE_FILE
	chmod 0666 $SENDMAIL_FILE
	
	valid=5
	# Database input chked
	while [ $valid = 5 ]; do
	echo -en "please enter Database [ORACLE/MYSQL]: "
	read DATABASE
	DATABASE=`toUpper $DATABASE`
	if [ "${DATABASE}" == "ORACLE" ] ||  [ "${DATABASE}" == "MYSQL" ] ; then
	    valid=1
	    echo ""
	else
	    echo -en "Incorrect Database provided, please provide Mysql or Oracle\n"
	    valid=5
	fi
	done

	if [ "${DATABASE}" == "MYSQL" ] ; then

	echo -en "Please enter Host name/IP to connect MySQL Server [Please enter localhost if MySQL is installed on same server]: "
	read HOST
	echo -en "Please enter User name to connect MySQL Server: "
	read MYUNAME
	echo -en "Please enter Database Name : "
	read DBNAME
	echo -en "Please enter User Password to connect MySQL Server [Please keep blank in case for No password]:"
	stty -echo
	read MYPASS
	stty echo
	echo -en " "
	if [ "${HOST}" == "" ]; then
	HOST="localhost"
	fi

	  ##Setting username

	`sed -i "/^jdbc.default.username=*/c\jdbc.default.username=$MYUNAME" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.read.username=*/c\jdbc.read.username=$MYUNAME" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.write.username=*/c\jdbc.write.username=$MYUNAME" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	##Setting password

	`sed -i "/^jdbc.default.password=*/c\jdbc.default.password=$MYPASS" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.read.password=*/c\jdbc.read.password=$MYPASS" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.write.password=*/c\jdbc.write.password=$MYPASS" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	##Setting Hostname

	`sed -i "/^jdbc.default.url=*/c\jdbc.default.url=jdbc:mysql://$HOST:3306/$DBNAME?useUnicode=true&characterEncoding=UTF-8&useFastDateParsing=false&zeroDateTimeBehavior=convertToNull" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.read.url=*/c\jdbc.read.url=jdbc:mysql://$HOST:3306/$DBNAME?useUnicode=true&characterEncoding=UTF-8&useFastDateParsing=false&zeroDateTimeBehavior=convertToNull" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.write.url=*/c\jdbc.write.url=jdbc:mysql://$HOST:3306/$DBNAME?useUnicode=true&characterEncoding=UTF-8&useFastDateParsing=false&zeroDateTimeBehavior=convertToNull" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	fi

	if [ "${DATABASE}" == "ORACLE" ] ; then

	   echo "Getting parameters related to Oracle Database:"
	   echo -en "\t\t\t\t\t\t\t[ \e[0;32m 1. On 64 bit we might need to update the LD_LIBRARY_PATH to ORACLE_HOME/lib \e[0m ]\r\n"
	   echo -en "\t\t\t\t\t\t\t[ \e[0;32m 2. Proper permission need to be there for oracle for added user to start the services.\e[0m ]\r\n"
	   echo -en "please enter username to connect:"
	   read DATABASENAME

	DATABASENAME=`toUpper $DATABASENAME`

	   echo -en "Please specify the ORACLE Server IP/Host "
	   read ORA_HOST
	   if [ "$ORA_HOST" == "" ] ; then
	      echo -en "ORACLE HOST can not be empty"
	      exit
	   fi
	  echo -en "Please specify the ORACLE service name[example: orcl] "
	  read  ORA_SNAME

	  if [ "$ORA_SNAME" == "" ] ; then
	    echo -en "ORACLE service name can not be empty"
	    exit
	  fi


	  echo -en "Please specify the Oracle user passsword "
	  stty -echo
	  read  ORA_PASS
	  stty echo

	if [ "$ORA_PASS" == "" ] ; then
	    echo -en "Oracle Password can not be empty"
	    exit
	    exit

	fi

	echo ""
	 `unset ORACLE_SID;export ORACLE_SID=$ORA_SNAME ;export ORACLE_HOME=$ORACLE_HOME;export ORACLE_BASE=$ORACLE_HOME`

	##Commenting Mysql Parameters

	`sed  -i '/# MYSQL Database Configuration/,+4 s/^/#/' ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`



	##Uncommenting Oracle Parameter

	`sed  -i '/# ORACLE Database Configuration/,+4 s/^#//' ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`



	`sed -i "/^jdbc.default.url=jdbc:oracle:thin:*/c\jdbc.read.url=jdbc:oracle:thin:@$ORA_HOST:1521:$ORA_SNAME" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.default.driverClassName=oracle.jdbc.driver.OracleDriver*/c\jdbc.default.driverClassName=oracle.jdbc.driver.OracleDriver" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.default.username=*/c\jdbc.default.username=$DATABASENAME" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`sed -i "/^jdbc.default.password=*/c\jdbc.default.password=$ORA_PASS" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	fi

	## Set Menu file Name
	`sed -i "s|<MENU_FILE>|\$LAR_FILE|g" ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

	`cp -f ${ADMIN_DIST_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties ${SERVER_HOME}/webapps/ROOT/WEB-INF/classes/portal-ext.properties`

fi
cron_entry1=`crontab -l -u root > /tmp/cronentry1`

##To Check if Crontab is already present
crontab_exists2=`crontab -l -u root | grep  "/proc/sys/vm/drop_caches"`
if [ "${crontab_exists2}" = "" ] ; then
	# Set cron for root for cache cleaup
   	echo "0 * * * * sync; echo 3 > /proc/sys/vm/drop_caches" >> /tmp/cronentry1
   	crontab -u root /tmp/cronentry1
   	rm -rf cronentry1
fi

`chown -R $UNAME:$UNAME $SERVER_HOME/../`
if [ $MODULE_NAME == "DUNNING"  ] ; then
	servicestart="${SERVER_HOME}$STARTUP_FILE start"
else
	servicestart="${SERVER_HOME}$STARTUP_FILE"
fi
#change group and  owner of product directory to alepo
`chown -R $UNAME:$UNAME $SERVER_HOME`
#start the services
echo "su - $UNAME -c sh $servicestart"
 `sh $servicestart`
echo "END OF FUNCTION"
}
