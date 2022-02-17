#!bin/bash
sh $ASE_HOME/bin/shutdown.sh start > /dev/null &
sleep 5
RESULT=`ps auxwwww|grep $ASE_HOME | grep -v grep|wc -l`
if [ "$RESULT" = 0 ];
then
echo "<font color='red'>Server Stopped successfully</font>"
elif [ "$RESULT" != 0 ]; 
then
echo "<font color='green'>Failed to stop server</font>"
fi

