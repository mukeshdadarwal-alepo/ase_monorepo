#!/bin/bash
sh $PCRF_HOME/pcrf stop
sleep 2
RESULT=`$PCRF_HOME/pcrf status | grep running |wc -l`
if [ "$RESULT" != 0 ]
then
echo "<font color='red'>Failed to stop server</font>"
elif [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
fi