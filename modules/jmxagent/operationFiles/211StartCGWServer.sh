#!bin/bash
RESULT=`ps auxwwww|grep $CGW_HOME |grep -v grep|wc -l`
if [ "$RESULT" = 0 ]
then
	sh $CGW_HOME/bin/startup.sh > /dev/null &
	sleep 5
	RESULT1=`ps auxwwww|grep $CGW_HOME |grep -v grep|wc -l`
	if [ "$RESULT1" = 0 ]
	then
	echo "<font color='red'>Failed to start server</font>"
	elif [ "$RESULT1" != 0 ]
	then
	echo "<font color='green'>Server Started Successfully</font>"
	fi
elif [ "$RESULT" != 0 ]
then
echo "<font color='green'>Server Already Running</font>"
fi