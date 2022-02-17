#!/bin/bash
SIGNALVAL=1
PID=`ps -e | grep alepoaaaserver | grep -v grep | awk '{print $1}'`
$AAA_HOME/SignalGenerator $PID
echo "Signal " $SIGNALVAL " sent to process" $PID "Returned output" $OUTPUT