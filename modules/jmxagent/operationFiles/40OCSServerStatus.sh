#!/bin/bash
RESPONSE=`sh $OCS_HOME/ocs status`
echo $RESPONSE | sed 's/\.\.\./ <br \/> /g'