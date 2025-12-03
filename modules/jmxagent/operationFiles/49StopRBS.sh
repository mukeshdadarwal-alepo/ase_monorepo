#!/bin/bash
RESULT=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
if [ "$RESULT" = 1 ]
then
pid=`pgrep rbsbill | grep -v grep`
kill -9 $pid
sleep 2
RESULT=`ps auxwwww|grep rbsbill | grep -v grep|wc -l`
if [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
elif [ "$RESULT" != 0 ]
then
echo "<font color='red'>Failed to stop server</font>"
fi 
elif [ "$RESULT1" != 1 ]
then
echo "<font color='red'>Server is not running</font>"
fi 
