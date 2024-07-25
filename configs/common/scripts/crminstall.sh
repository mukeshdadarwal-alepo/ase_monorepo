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
  echo "Example : /home/alepo/liferay"
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "LIFERAY_HOME: " $LIFERAY_HOME
fi
####
if [ -z "$ASE_HOME" ]; then
  echo "Make sure ASE_HOME environment variable is set to the Liferay's Tomcat intallation path."
  echo "Example: /home/alepo/liferay/tomcat-9.0.43"
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "ASE_HOME: " $ASE_HOME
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
if [ -z "$JAVA_MAX_MEMORY" ]; then
  echo "Make sure JAVA_MAX_MEMORY environment variable is set to the required max java memory value. The default value in MB is 8192"
  echo "Exiting .... Please set env variable"
  exit 1
else
  echo "JAVA_MAX_MEMORY: " $JAVA_MAX_MEMORY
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

TOMCAT_DIR_NAME=tomcat-9.0.43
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
        cp -rf $ASE_HOME/conf/ase $BACKUP_DIR/$TOMCAT_DIR_NAME/conf/ 2>/dev/null
        cp -rf $ASE_HOME/conf/server.xml $BACKUP_DIR/$TOMCAT_DIR_NAME/conf/ 2>/dev/null
        
        mkdir -p $BACKUP_DIR/$TOMCAT_DIR_NAME/bin
        cp -rf $ASE_HOME/bin/setenv.sh $BACKUP_DIR/$TOMCAT_DIR_NAME/bin/ 2>/dev/null
		cp -rf $ASE_HOME/bin/base_setenv.sh $BACKUP_DIR/$TOMCAT_DIR_NAME/bin/ 2>/dev/null
        cp -rf $ASE_HOME/bin/watchdog.sh $BACKUP_DIR/$TOMCAT_DIR_NAME/bin/ 2>/dev/null
        
		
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
###Function to perform databse configuration for MariaDB
###########################################################################################
configuremariadb(){
	SERVERXML_FILE=${ASE_HOME}/conf/server.xml
	echo -en "Please enter Database IP: "
		read DATABASE_IP
	echo -en "Please enter Database Port: "
		read DATABASE_PORT
	echo -en "Please enter Schema Name: "
		read DATABASE_SCHEMA

	MARIA_DB_URL="jdbc:mariadb://${DATABASE_IP}:${DATABASE_PORT}/${DATABASE_SCHEMA}?useUnicode=true\&amp;characterEncoding=UTF-8\&amp;useFastDateParsing=false\&amp;zeroDateTimeBehavior=convertToNull\&amp;useOldAliasMetadataBehavior=true"

	`sed -i "s,WRITE_DB_URL,${MARIA_DB_URL},g"  $SERVERXML_FILE`
	`sed -i "s,READ_DB_URL,${MARIA_DB_URL},g"  $SERVERXML_FILE`

	echo -en "Please enter Database Username: "
	read DATABASE_USER

	`sed -i "s/WRITE_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`
	`sed -i "s/READ_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`

	echo -en "Please enter Database Password: "
	read -s DATABASE_PWD

	`sed -i "s/WRITE_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`
	`sed -i "s/READ_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`
	
	echo -en "\nPlease enter Secondary Database IP: "
	read DATABASE_IP

	echo -en "Please enter Secondary Database Port: "
	read DATABASE_PORT

	echo -en "Please enter Secondary Database Schema Name: "
	read DATABASE_SCHEMA

	MARIA_DB_URL="jdbc:mariadb://${DATABASE_IP}:${DATABASE_PORT}/${DATABASE_SCHEMA}?useUnicode=true\&amp;characterEncoding=UTF-8\&amp;useFastDateParsing=false\&amp;zeroDateTimeBehavior=convertToNull\&amp;useOldAliasMetadataBehavior=true"
	`sed -i "s,SECONDARY_DB_URL,${MARIA_DB_URL},g"  $SERVERXML_FILE`

	echo -en "Please enter Secondary Database Username: "
	read DATABASE_USER

	`sed -i "s/SECONDARY_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`

	echo -en "Please enter Secondry Database Password: "
	read -s DATABASE_PWD

	`sed -i "s/SECONDARY_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`

	echo -en "\nDatabase Properties Configured Successfully."
}

###########################################################################################
###Function to perform databse configuration for Oracle
###########################################################################################
configureoracledb(){
	SERVERXML_FILE=${ASE_HOME}/conf/server.xml
	echo -en "Please enter Database IP: "
		read DATABASE_IP
	echo -en "Please enter Database Port: "
		read DATABASE_PORT
	echo -en "Please enter SID Name: "
		read PRIMARY_SID_NAME

	ORACLE_DB_URL="jdbc:oracle:thin:@${DATABASE_IP}:${DATABASE_PORT}/${PRIMARY_SID_NAME}"

	`sed -i "s,WRITE_DB_URL,${ORACLE_DB_URL},g"  $SERVERXML_FILE`
	`sed -i "s,READ_DB_URL,${ORACLE_DB_URL},g"  $SERVERXML_FILE`

	echo -en "Please enter Database Username: "
	read DATABASE_USER

	`sed -i "s/WRITE_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`
	`sed -i "s/READ_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`

	echo -en "Please enter Database Password: "
	read -s DATABASE_PWD

	`sed -i "s/WRITE_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`
	`sed -i "s/READ_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`
	
	echo -en "\nPlease enter Secondary Database IP: "
	read DATABASE_IP

	echo -en "Please enter Secondary Database Port: "
	read DATABASE_PORT

	echo -en "Please enter Secondary SID Name: "
	read SECONDARY_SID_NAME

	ORACLE_DB_URL="jdbc:oracle:thin:@${DATABASE_IP}:${DATABASE_PORT}/${SECONDARY_SID_NAME}"
	`sed -i "s,SECONDARY_DB_URL,${MARIA_DB_URL},g"  $SERVERXML_FILE`

	echo -en "Please enter Secondary Database Username: "
	read DATABASE_USER

	`sed -i "s/SECONDARY_DB_USER/${DATABASE_USER}/g"  $SERVERXML_FILE`

	echo -en "Please enter Secondry Database Password: "
	read -s DATABASE_PWD

	`sed -i "s/SECONDARY_DB_PASSWORD/${DATABASE_PWD}/g"  $SERVERXML_FILE`

	echo -en "\nDatabase Properties Configured Successfully."
}

#####################################################
#### Function to install database using liquibase
#####################################################
preparedatabase() {
echo -en "Do you want to configure Database : [y/n]"
read DB_CONF_FLAG
if [ "$DB_CONF_FLAG" == "y" ]; then
  echo -en "Please specify database vendor (MARIADB/ORACLE) :"
  read DATABASE_VENDOR
  
  if [ "$DATABASE_VENDOR" == "MARIADB" ]; then
    cp -rf "$ASE_HOME/conf/server.xml.MariaDB" "$ASE_HOME/conf/server.xml"
    configuremariadb
  elif [ "$DATABASE_VENDOR" == "ORACLE" ]; then
    cp -rf "$ASE_HOME/conf/server.xml.Oracle" "$ASE_HOME/conf/server.xml"
    configureoracledb
  else
    preparedatabase
  fi
fi  
}


###########################################################################################
###Function to perform all configuration task(Watchdog, entry in rc.local, log rotation)
###########################################################################################
configure() {
#Application server configuration 
echo -en "Do you want to configure Server Port : [y/n]"
read SERV_CONF_FLAG
#echo "Input for applicaiton server configuration starts "
APPLICATION_PORT=""
if [ "$SERV_CONF_FLAG" == "y" ]; then
	SERVERXML_FILE=${ASE_HOME}/conf/server.xml
    echo -en "Please enter the Application Port (Please enter the Port where you are planning to run the application): "
    read APP_PORT
	APPLICATION_PORT=$APP_PORT
	sed -i "s/port\=\"8080\"/port=\"${APP_PORT}\"/"   $SERVERXML_FILE
	
	
	##Capturing All the already configured crontab to preserver already configured crons
	#cron_entry=`crontab -l -u $UNAME > /tmp/cronentry`
	cron_entry=`crontab -l > /tmp/cronentry`
	##To Check if Crontab is already present
	crontab_exists() {
		# `crontab -l -u $UNAME | grep  "${ASE_HOME}/bin/watchdog.sh" >/dev/null 2>/dev/null`
		`crontab -l | grep  "${ASE_HOME}/bin/watchdog.sh" >/dev/null 2>/dev/null`
	}

	if ! crontab_exists; then
	#Alert Configuration in Cron
	echo "*/5 * * * * ${ASE_HOME}/bin/watchdog.sh" >> /tmp/cronentry
	crontab /tmp/cronentry
	fi
		
fi

echo "Application port configured $APPLICATION_PORT"
#Creating a WatchDog copy from the default watchdog.
#echo "WatchDog Configuration :  "
if [ ! -f ${ASE_HOME}/bin/watchdog.sh ]; then
        cp ${ASE_HOME}/bin/watchdog.sh.default ${ASE_HOME}/bin/watchdog.sh 2>/dev/null

        echo -en "Please enter Application IP: "
        read APP_IP
        sed -i "/^SERVERIP*/c\SERVERIP=\"$APP_IP\"" ${ASE_HOME}/bin/watchdog.sh

        echo -en "Please enter the Application Port (please enter the port where you are planning to run the application): "
		if [ "$APPLICATION_PORT" == "" ]; then
			echo -en "Application port is not provided , please enter the value"
			read APP_PORT
			APPLICATION_PORT=$APP_PORT
        fi
		sed -i "/^SERVERPORT*/c\SERVERPORT=\"$APPLICATION_PORT\"" ${ASE_HOME}/bin/watchdog.sh
		

fi
echo "WatchDog Configuration Completed"

#Creating a EmailAlert copy from the default EmailAlert.
echo "Input for EmailAlert configuration : "
if [ ! -f ${ASE_HOME}/bin/EmailAlert.pl ]; then

        cp ${ASE_HOME}/bin/EmailAlert.pl.default ${ASE_HOME}/bin/EmailAlert.pl 2>/dev/null

        echo -en "Please enter the SMTP IP/host: "
        read SMTP_HOST
        sed -i "/^use constant SMTPHOST*/c\use constant SMTPHOST                   => '$SMTP_HOST'; #Email Server" ${ASE_HOME}/bin/EmailAlert.pl

        echo -en "Please enter the Client name: "
        read CLIENT_NAME
        sed -i "/^use constant CLIENT_NAME*/c\use constant CLIENT_NAME              => '$CLIENT_NAME';  #Client Name to appear in subject" ${ASE_HOME}/bin/EmailAlert.pl


        echo -en "Please enter FROM email address : "
        read FROM_ADD
        sed -i "/^use constant FROM*/c\use constant FROM                          => '$FROM_ADD'; #From Email Address" ${ASE_HOME}/bin/EmailAlert.pl


        echo -en "Please enter TO email address : "
        read TO_ADD
        sed -i "/^use constant ALEPOMAILID*/c\use constant ALEPOMAILID                 => '$TO_ADD'; #To Email Address" ${ASE_HOME}/bin/EmailAlert.pl

        sed -i "/^\$SERVERIP=*/c\$SERVERIP=\"$APP_IP\"" ${ASE_HOME}/bin/EmailAlert.pl


fi

}

###########################################################################################
### Function to configure reporting DB credentials
###########################################################################################
configure_reporting_db() {
    local portal_ext_file="${LIFERAY_HOME}/portal-ext.properties"
    
    echo -en "Do you want to configure the reporting DB credentials? [y/n]: "
    read configure_db

    if [ "$configure_db" == "y" ]; then
        echo -en "Please enter the DB Host address: "
        read DB_HOST

        echo -en "Please enter the DB Port: "
        read DB_PORT

        echo -en "Please enter the DB Name: "
        read DB_NAME

        echo -en "Please enter the DB Username: "
        read DB_USER

        echo -en "Please enter the DB Password: "
        read -s DB_PASSWORD
        echo ""

        # Update the portal-ext.properties file
        sed -i "s|jdbc:mariadb://<DB_HOST>:<DB_PORT>/<DB_NAME>|jdbc:mariadb://${DB_HOST}:${DB_PORT}/${DB_NAME}|g" "$portal_ext_file"
        sed -i "s|jdbc.read.username=<DB_USER>|jdbc.read.username=${DB_USER}|g" "$portal_ext_file"
        sed -i "s|jdbc.read.password=<DB_PASSWORD>|jdbc.read.password=${DB_PASSWORD}|g" "$portal_ext_file"

        echo "Reporting DB credentials have been updated in portal-ext.properties."
    else
        echo "Skipping reporting DB configuration."
    fi
}
#########################################
### MAIN
########################################
backup
install
preparedatabase
configure
configure_reporting_db

## Cleanup
echo  -en "Cleaning up add-on liferay plugins..\n"
sh $LIFERAY_HOME/scripts/remove_commerce_bundle_and_clean_osgi_state.sh

echo  -en "Clean up for Log4j vulnerabilities ..\n"
sh $LIFERAY_HOME/scripts/remove_log4j_vulnerabilities.sh

echo  -en "Installation completed successfully..\n"

