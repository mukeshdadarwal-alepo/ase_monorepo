#!/bin/bash
RESULT=`$RBS_HOME/rbsisp status | grep stopped |wc -l`
if [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Already RUNNING</font>"
elif [ "$RESULT" != 0 ]
then
sh $RBS_HOME/rbsisp start
sleep 5
RESULT1=`$RBS_HOME/rbsisp status | grep stopped |wc -l`
if [ "$RESULT1" = 0 ]
then
echo "<font color='red'>Server Started Successfully</font>"
elif [ "$RESULT1" != 0 ]
then
echo "<font color='red'>Failed to start some services</font>"
fi 
fi 
