#!/bin/bash
sh $JETTY_HOME/bin/jetty.sh stop
sleep 5
RESULT=`ps auxwwww|grep $JETTY_HOME |grep -v grep | wc -l`
if [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Stopped Successfully</font>"
elif [ "$RESULT" != 0 ]
then
echo "<font color='green'>Failed to stop server</font>"
fi