#!/bin/bash
RESULT=`$RBS_HOME/rbsisp status | grep rbsserver | grep stopped | wc -l`
if [ "$RESULT" = 1 ]
then
echo "<font color='red'>Server Not RUNNING</font>"
elif [ "$RESULT" != 1 ]
then
sh $RBS_HOME/rbsisp stopone rbsserver > /dev/null &
sleep 5
RESULT1=`$RBS_HOME/rbsisp status | grep rbsserver | grep stopped |wc -l`
if [ "$RESULT1" = 1 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
elif [ "$RESULT1" != 1 ]
then
echo "<font color='red'>Failed to stop rbsserver</font>"
fi 
fi 
