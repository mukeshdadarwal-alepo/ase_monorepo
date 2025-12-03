#!/bin/bash
sh $RBS_HOME/rbsisp stop
sleep 2
RESULT=`$RBS_HOME/rbsisp status | grep running |wc -l`
if [ "$RESULT" != 0 ]
then
echo "<font color='red'>Failed to stop server</font>"
elif [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
fi 
