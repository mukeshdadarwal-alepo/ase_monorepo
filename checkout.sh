#! /bin/bash

input="./EMS.properties"
while IFS= read -r line
do
   line=$(echo $line | tr -d '\r') 
   IFS=: read -r module branch <<< "$line"
   echo module "#$module#"
   echo branch "#$branch#"
   finalModuleName=$(echo $module | sed 's/_lbss//g')
   echo finalModuleName $finalModuleName
   rm -rf ./modules/$finalModuleName
   echo "#https://bitbucket.org/alepolab/$module#"
   git clone --branch $branch https://bitbucket.org/alepolab/$module ./modules/$finalModuleName
done < "$input"