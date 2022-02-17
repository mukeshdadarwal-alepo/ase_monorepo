#!/bin/bash
SIGNALVAL=3
PID=`ps -e | grep rbsserver | grep -v grep | awk '{print $1}'`
$RBS_HOME/SignalGenerator $PID $SIGNALVAL
echo "Signal " $SIGNALVAL " sent to process" $PID "Returned output" $OUTPUT