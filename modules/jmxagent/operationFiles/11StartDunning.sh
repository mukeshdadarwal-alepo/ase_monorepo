#!bin/bash
RESULT=`ps auxwwww|grep $JETTY_HOME |grep -v grep|wc -l`
if [ "$RESULT" = 0 ]
then
	sh $JETTY_HOME/bin/jetty.sh start > /dev/null
	sleep 5
	RESULT1=`ps auxwwww|grep $JETTY_HOME |grep -v grep|wc -l`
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