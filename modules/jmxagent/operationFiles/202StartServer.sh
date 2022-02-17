#!/bin/bash
RESULT=`$AAA_HOME/alepoaaa status | grep stopped |wc -l`
if [ "$RESULT" = 0 ]
then
echo "<font color='red'>Server Already RUNNING</font>"
elif [ "$RESULT" != 0 ]
then
sh $AAA_HOME/alepoaaa start
sleep 5
RESULT1=`$AAA_HOME/alepoaaa status | grep stopped |wc -l`
if [ "$RESULT1" = 0 ]
then
echo "<font color='red'>Server Started Successfully</font>"
elif [ "$RESULT1" != 0 ]
then
echo "<font color='red'>Failed to start some services</font>"
fi
fi
