#!bin/bash
sh $CATALINA_WICKET_BASE/bin/shutdown.sh > /dev/null &
sleep 1	
sh $CATALINA_WICKET_BASE/bin/shutdown.sh > /dev/null &
sleep 5
RESULT=`ps auxwwww|grep $CATALINA_WICKET_BASE | grep -v grep|wc -l`
if [ "$RESULT" = 0 ];
then
echo "<font color='red'>Server Stopped successfully</font>"
elif [ "$RESULT" != 0 ]; 
then
echo "<font color='green'>Failed to stop server</font>"
fi
