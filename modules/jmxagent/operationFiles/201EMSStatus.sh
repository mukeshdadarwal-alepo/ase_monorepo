#!/bin/bash
RESULT=`ps auxwwww|grep $EMS_HOME | grep -v grep|wc -l`
if [ "$RESULT" = 0 ]
then
echo "<font color='red'>NOT RUNNING</font>"
elif [ "$RESULT" != 0 ]
then
echo "<font color='green'>RUNNING</font>"
fi 