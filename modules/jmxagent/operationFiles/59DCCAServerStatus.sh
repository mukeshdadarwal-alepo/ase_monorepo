#!/bin/bash
RESPONSE=`sh $DCCA_HOME/dcca status`
echo $RESPONSE | sed 's/\.\.\./ <br \/> /g'