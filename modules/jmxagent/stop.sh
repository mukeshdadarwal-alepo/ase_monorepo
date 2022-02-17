#!/bin/bash
if [ -f $JMX_HOME/process.pid ]
then
        echo "Killing: `cat $JMX_HOME/process.pid`"
        kill -9 `cat $JMX_HOME/process.pid`
        rm $JMX_HOME/process.pid
else
    echo JMX Agent is not running...
fi
