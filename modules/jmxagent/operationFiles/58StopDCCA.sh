#!/bin/bash
sh $DCCA_HOME/dcca stop
sleep 2
RESULT=`$DCCA_HOME/dcca status | grep running |wc -l`
if [ "$RESULT" != 0 ]
then
echo "<font color='red'>Failed to stop server</font>"
elif [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
fi