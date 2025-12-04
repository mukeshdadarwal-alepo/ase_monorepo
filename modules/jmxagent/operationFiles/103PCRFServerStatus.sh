#!/bin/bash
RESPONSE=`sh $PCRF_HOME/pcrf status`
echo $RESPONSE | sed 's/\.\.\./ <br \/> /g'