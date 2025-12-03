#!/bin/bash
sh $HSS_HOME/hss stop
sleep 2
RESULT=`$HSS_HOME/hss status | grep running |wc -l`
if [ "$RESULT" != 0 ]
then
echo "<font color='red'>Failed to stop server</font>"
elif [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
fi