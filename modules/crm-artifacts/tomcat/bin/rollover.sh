#!/bin/sh

################################################
######### Check if arguments are valid #########
###############################################

if [ $# != 2 ]
then
        echo "Invalid Command usage: "
        echo "sh rollover.sh <file name> <max file size>"
        exit -1
fi

FILE_NAME=`basename $1`
DIR_NAME=`dirname $1`
echo "checking file $FILE_NAME at $DIR_NAME for size $2"

################################################
### create a backup directory if not exists
################################################
mkdir -p $DIR_NAME/backup

################################################
####### calculate the size of the file
################################################
SIZE=`ls -lart $1 | awk '{ print $5}'`

if [ $SIZE -gt  $2 ]
then
        echo "file $1 is more than $2 creating a backup and cleaning it"
	#cp $1 $DIR_NAME/backup/$FILE_NAME.`date +%Y%m%d_%H%M%S`
        >$1
fi
