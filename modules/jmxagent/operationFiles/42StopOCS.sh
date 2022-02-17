#!/bin/bash
sh $OCS_HOME/ocs stop
sleep 2
RESULT=`$OCS_HOME/ocs status | grep running |wc -l`
if [ "$RESULT" != 0 ]
then
echo "<font color='red'>Failed to stop server</font>"
elif [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
fi