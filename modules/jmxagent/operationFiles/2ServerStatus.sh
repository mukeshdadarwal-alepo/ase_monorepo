#!/bin/bash
RESPONSE=`sh $RBS_HOME/rbsisp status`
echo $RESPONSE | sed 's/\.\.\./ <br \/> /g'
