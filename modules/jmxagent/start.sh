#!/bin/bash

if [ -z $JMX_HOME ]
then
        echo "JMX_HOME is not defined, please define it, process terminating..."
        exit
else
        echo "Starting JMX agent using path $JMX_HOME"
fi

RESULT=`ps auxwwww|grep ListenerServer |grep -v grep|wc -l`
if [ "$RESULT" = 0 ]
then
        java -Djmx.home=${JMX_HOME} -Djava.util.logging.config.file=${JMX_HOME}/logging.properties -Xms1024m -Xmx1024m -cp $JMX_HOME/lib/*:$JMX_HOME:$JMX_HOME/listener.jar com.alepo.jmx.main.ListenerServer > /dev/null &
        echo $! >> $JMX_HOME/process.pid
        sleep 4
        RESULT1=`ps auxwwww|grep ListenerServer |grep -v grep|wc -l`
        if [ "$RESULT1" = 0 ]
        then
                echo "Failed to start agent"
        elif [ "$RESULT1" != 0 ]
        then
                echo "Agent Started Successfully"
        fi
elif [ "$RESULT" != 0 ]
then
        echo "Agent Already Running"
fi
