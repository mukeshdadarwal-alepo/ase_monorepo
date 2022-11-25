#!/bin/sh

###############################################
#### Change these paths as per your Deployment
##############################################
if [ -z "$INSTANCE_ID" ]; then
  echo "Make sure INSTANCE_ID environment variable is set, with unique value to identify the portal server (used in logs) "
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "INSTANCE_ID: " $INSTANCE_ID
fi
####
if [ -z "$LIFERAY_HOME" ]; then
  echo "Make sure LIFERAY_HOME environment variable is set, to Liferay's home path"
  echo "Example : /home/aaaems/liferay"
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "LIFERAY_HOME: " $LIFERAY_HOME
fi
####
if [ -z "$EMS_HOME" ]; then
  echo "Make sure EMS_HOME environment variable is set to the Liferay's Tomcat intallation path."
  echo "Example: /home/aaaems/liferay/tomcat-9.0.43"
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "EMS_HOME: " $EMS_HOME
fi
####
if [ -z "$LIFERAY_COMPANY_PERIOD_DEFAULT_PERIOD_TIME_PERIOD_ZONE" ]; then
  echo "Make sure LIFERAY_COMPANY_PERIOD_DEFAULT_PERIOD_TIME_PERIOD_ZONE environment variable is set to the required timezone value."
  echo "The default is GMT, Example : GMT+5:30"
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "LIFERAY_COMPANY_PERIOD_DEFAULT_PERIOD_TIME_PERIOD_ZONE: " $LIFERAY_COMPANY_PERIOD_DEFAULT_PERIOD_TIME_PERIOD_ZONE
fi
####
if [ -z "$MAX_MEMORY" ]; then
  echo "Make sure MAX_MEMORY environment variable is set to the required max java memory value. The default value in MB is 4096"
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "MAX_MEMORY: " $MAX_MEMORY
fi
####
if [ -z "$LIFERAY_CLUSTER_PERIOD_LINK_PERIOD_ENABLED" ]; then
  echo "(Optional) The parameter enable/disable the cluster link. Cluster link is recommended for cache synchronization across cluster instances."
  echo "For more detail https://alepo.atlassian.net/wiki/spaces/SLU/pages/794650083353/Cluster+Configuration  "
  echo "Continuing ...."
else
  echo "LIFERAY_CLUSTER_PERIOD_LINK_PERIOD_ENABLED: " $LIFERAY_CLUSTER_PERIOD_LINK_PERIOD_ENABLED
fi
####

#$ADMIN_DIST_HOME=/tmp/ase_dist_`date +%Y%m%d_%H%M%S`
TOMCAT_DIR_NAME=tomcat-9.0.43
ADMIN_DIST_HOME_1=$1

echo "Installation temp dir is: $ADMIN_DIST_HOME"

###################################
#### Function to copy libs and war
#####################################
install(){
        echo "Copying Required libraries and files"
        cp -rf $ADMIN_DIST_HOME/* $LIFERAY_HOME/
}


###################################
#### Function to create backup
#####################################
backup(){
        BACKUP_DIR=$LIFERAY_HOME/../backup/`date +%Y%m%d_%H%M%S`;
        echo "Creating backup directory $BACKUP_DIR"
        mkdir -p $BACKUP_DIR/$TOMCAT_DIR_NAME/conf
        cp -rf $EMS_HOME/conf/ase $BACKUP_DIR/$TOMCAT_DIR_NAME/conf/ 2>/dev/null
        cp -rf $EMS_HOME/conf/server.xml $BACKUP_DIR/$TOMCAT_DIR_NAME/conf/ 2>/dev/null
        
        mkdir -p $BACKUP_DIR/$TOMCAT_DIR_NAME/bin
        cp -rf $EMS_HOME/bin/setenv.sh $BACKUP_DIR/$TOMCAT_DIR_NAME/bin/ 2>/dev/null
		cp -rf $EMS_HOME/bin/base_setenv.sh $BACKUP_DIR/$TOMCAT_DIR_NAME/bin/ 2>/dev/null
        cp -rf $EMS_HOME/bin/watchdog.sh $BACKUP_DIR/$TOMCAT_DIR_NAME/bin/ 2>/dev/null
        
		
		mkdir -p $BACKUP_DIR/osgi/configs
        cp -rf $LIFERAY_HOME/osgi/configs/* $BACKUP_DIR/osgi/configs/. 2>/dev/null
		
		mkdir -p $BACKUP_DIR/osgi/modules
        cp -rf $LIFERAY_HOME/osgi/modules/* $BACKUP_DIR/osgi/modules/. 2>/dev/null
		
		mkdir -p $BACKUP_DIR/osgi/war
        cp -rf $LIFERAY_HOME/osgi/war/* $BACKUP_DIR/osgi/war/. 2>/dev/null
        
		mkdir -p $BACKUP_DIR/data/document_library
        cp -rf $LIFERAY_HOME/data/document_library/* $BACKUP_DIR/data/document_library/. 2>/dev/null

        
        echo "creating backup archive."
        cd $BACKUP_DIR
        tar -cf $BACKUP_DIR.tar * 2>/dev/null
        gzip $BACKUP_DIR.tar 2>/dev/null
        rm -rf $BACKUP_DIR 2>/dev/null
}

###########################################################################################
###Function to perform database configuration
###########################################################################################
configuremariadb(){
	SERVERXML_FILE=${EMS_HOME}/conf/server.xml
	echo -en "Please enter database IP: "
		read DATABASE_IP
	echo -en "Please enter database port: "
		read DATABASE_PORT
	echo -en "Please enter schema name: "
		read DATABASE_SCHEMA
	MARIA_DB_URL="jdbc:mariadb://${DATABASE_IP}:${DATABASE_PORT}/${DATABASE_SCHEMA}?useUnicode=true&amp;characterEncoding=UTF-8&amp;useFastDateParsing=false&amp;zeroDateTimeBehavior=convertToNull&amp;useOldAliasMetadataBehavior=true"
	`sed -i "s,WRITE_DB_URL,${MARIA_DB_URL},g"  $SERVERXML_FILE`
	`sed -i "s,READ_DB_URL,${MARIA_DB_URL},g"  $SERVERXML_FILE`
	echo -en "Please enter secondry database username: "
	read DATABASE_USER
	`sed -i "s/WRITE_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`
	`sed -i "s/READ_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`
	echo -en "Please enter database password: "
	read DATABASE_PWD
	`sed -i "s/WRITE_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`
	`sed -i "s/WRITE_DB_PASSWORD/${DATABASE_USER}/g"  $SERVERXML_FILE`
	
	echo -en "Please enter secondry database IP: "
		read DATABASE_IP
	echo -en "Please enter secondry database port: "
		read DATABASE_PORT
	echo -en "Please enter secondry database schema name: "
		read DATABASE_SCHEMA
	MARIA_DB_URL="jdbc:mariadb://${DATABASE_IP}:${DATABASE_PORT}/${DATABASE_SCHEMA}?useUnicode=true&amp;characterEncoding=UTF-8&amp;useFastDateParsing=false&amp;zeroDateTimeBehavior=convertToNull&amp;useOldAliasMetadataBehavior=true"
	`sed -i "s,SECONDARY_DB_URL,${MARIA_DB_URL},g"  $SERVERXML_FILE`
	echo -en "Please enter secondry database username: "
	read DATABASE_USER
	`sed -i "s/SECONDARY_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`
	echo -en "Please enter secondry database password: "
	read DATABASE_PWD
	`sed -i "s/SECONDARY_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`
	echo -en "Database properties configured successfully."
}

###########################################################################################
###Function to perform all configuration task(Watchdog, entry in rc.local, log rotation)
###########################################################################################
configure() {
#Application server configuration 
echo -en "Do you want to configure server port and database connection: [y/n]"
read SERV_CONF_FLAG
echo "Input for applicaiton server configuration starts "
APPLICATION_PORT=""
#setting WRITEDB 
#setting SecondaryDB
if [ "$SERV_CONF_FLAG" == "y" ]; then
	SERVERXML_FILE=${EMS_HOME}/conf/server.xml
    echo -en "Please enter the Application Port (please enter the port where you are planning to run the application): "
    read APP_PORT
	APPLICATION_PORT=$APP_PORT
	sed -i "s/port\=\"8080\"/port=\"${APP_PORT}\"/"   $SERVERXML_FILE
	configuremariadb
	
	
	##Capturing All the already configured crontab to preserver already configured crons
	cron_entry=`crontab -l -u $UNAME > /tmp/cronentry`
	##To Check if Crontab is already present
	crontab_exists1() {
		`crontab -l -u $UNAME | grep  "${EMS_HOME}/bin/watchdog.sh" >/dev/null 2>/dev/null`
	}
	if ! crontab_exists1; then
	
	
	
	#Alert Configuration in Cron
	echo "*/5 * * * * ${EMS_HOME}/bin/watchdog.sh" >> /tmp/cronentry
	crontab -u $UNAME /tmp/cronentry
	
	fi
		
fi

echo "Application port configured $APPLICATION_PORT"
#Creating a WatchDog copy from the default watchdog.
echo "Input for WatchDog configuration starts "
if [ ! -f ${EMS_HOME}/bin/watchdog.sh ]; then
        cp ${EMS_HOME}/bin/watchdog.sh.default ${EMS_HOME}/bin/watchdog.sh 2>/dev/null

        echo -en "Please enter Application IP: "
        read APP_IP
        sed -i "/^SERVERIP*/c\SERVERIP=\"$APP_IP\"" ${EMS_HOME}/bin/watchdog.sh

        echo -en "Please enter the Application Port (please enter the port where you are planning to run the application): "
		if [ "$APPLICATION_PORT" == "" ]; then
			echo -en "Application port is not provided , please enter the value"
			read APP_PORT
			APPLICATION_PORT=$APP_PORT
        fi
		sed -i "/^SERVERPORT*/c\SERVERPORT=\"$APPLICATION_PORT\"" ${EMS_HOME}/bin/watchdog.sh
		

fi


#Creating a EmailAlert copy from the default EmailAlert.
echo "Input for EmailAlert configuration starts "
if [ ! -f ${EMS_HOME}/bin/EmailAlert.pl ]; then

        cp ${EMS_HOME}/bin/EmailAlert.pl.default ${EMS_HOME}/bin/EmailAlert.pl 2>/dev/null

        echo -en "Please enter the SMTP IP/host: "
        read SMTP_HOST
        sed -i "/^use constant SMTPHOST*/c\use constant SMTPHOST                   => '$SMTP_HOST'; #Email Server" ${EMS_HOME}/bin/EmailAlert.pl

        echo -en "Please enter the Client name: "
        read CLIENT_NAME
        sed -i "/^use constant CLIENT_NAME*/c\use constant CLIENT_NAME              => '$CLIENT_NAME';  #Client Name to appear in subject" ${EMS_HOME}/bin/EmailAlert.pl


        echo -en "Please enter FROM email address : "
        read FROM_ADD
        sed -i "/^use constant FROM*/c\use constant FROM                          => '$FROM_ADD'; #From Email Address" ${EMS_HOME}/bin/EmailAlert.pl


        echo -en "Please enter TO email address : "
        read TO_ADD
        sed -i "/^use constant ALEPOMAILID*/c\use constant ALEPOMAILID                 => '$TO_ADD'; #To Email Address" ${EMS_HOME}/bin/EmailAlert.pl

        sed -i "/^\$SERVERIP=*/c\$SERVERIP=\"$APP_IP\"" ${EMS_HOME}/bin/EmailAlert.pl


fi

}
#########################################
### MAIN
########################################
backup
install
configure
echo  -en "Installation completed successfully..\n"

