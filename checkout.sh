#! /bin/bash

input="./EMS.properties"
while IFS= read -r line
do
   line=$(echo $line | tr -d '\r') 
   IFS=: read -r module branch <<< "$line"
   finalModuleName=$(echo $module | sed 's/_lbss//g')
   #rm -rf ./modules/$finalModuleName
   git clone --branch $branch https://bitbucket.org/alepolab/$module ./modules/$finalModuleName
done < "$input"