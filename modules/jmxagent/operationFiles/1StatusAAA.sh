#!/bin/bash
RESPONSE=`sh $AAA_HOME/alepoaaa status`
echo $RESPONSE | sed 's/\.\.\./ <br \/> /g'
