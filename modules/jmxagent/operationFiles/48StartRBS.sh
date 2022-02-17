#!/bin/bash
RESULT=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
if [ "$RESULT" = 1 ]
then
echo "<font color='red'>Server Already RUNNING</font>"
elif [ "$RESULT" != 1 ]
then
$RBS_HOME/rbsbill -d
sleep 5
RESULT1=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
if [ "$RESULT1" = 1 ]
then
echo "<font color='red'>Server Started Successfully</font>"
elif [ "$RESULT1" != 1 ]
then
echo "<font color='red'>Failed to start server</font>"
fi
fi
