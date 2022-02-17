#!/bin/bash
RESULT=`$RBS_HOME/rbsisp status | grep rbspaymentd | grep running | wc -l`
if [ "$RESULT" = 1 ]
then
echo "<font color='red'>Server Already RUNNING</font>"
elif [ "$RESULT" != 1 ]
then
sh $RBS_HOME/rbsisp startone rbspaymentd > /dev/null &
sleep 5
RESULT1=`$RBS_HOME/rbsisp status | grep rbspaymentd | grep running |wc -l`
if [ "$RESULT1" = 1 ]
then
echo "<font color='red'>Server Started Successfully</font>"
elif [ "$RESULT1" != 1 ]
then
echo "<font color='red'>Failed to start rbspaymentd</font>"
fi 
fi 
