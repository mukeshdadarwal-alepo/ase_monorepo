#******************* Encryption Utility ********************#
if [ $# != 1 ]
then
	echo "Invalid Command - No inputs received"
	echo "Usage: sh encrypt.sh <PLAIN_TEXT>"
	exit -1
fi
java -jar $EMS_HOME/lib/ext/alepo-db-security.jar encrypt $1
