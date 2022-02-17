#!/bin/bash
RESPONSE=`sh $HSS_HOME/hss status`
echo $RESPONSE | sed 's/\.\.\./ <br \/> /g'