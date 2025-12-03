#!/bin/bash
sh $AAA_HOME/alepoaaa stop
sleep 2
RESULT=`$AAA_HOME/alepoaaa status | grep running |wc -l`
if [ "$RESULT" != 0 ]
then
echo "<font color='red'>Failed to stop server</font>"
elif [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
fi