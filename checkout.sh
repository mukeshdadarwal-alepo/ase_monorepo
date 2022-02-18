#! /bin/bash
PRODUCT=$1
printHelp(){
   echo "usage: sh checkout.sh [PRODUCT]"
   echo ""
   echo "Following are the options for the PRODUCT variable."
   echo "	AAAEMS   : Clone all the repositories specified in the AAAEMS.propeties"
   echo "	CRM	   : Clone all the repositories specified in the CRM.propeties"
   echo "	PCRFEMS  : Clone all the repositories specified in the PCRFEMS.propeties"
   echo "-------------------------------Example Command-------------------------------"
   echo "sh checkout.sh AAAEMS"
   echo "-----------------------------------------------------------------------------"
}
cloneRepos(){
   input="./$PRODUCT.properties"
   COUNT=0;
   while IFS= read -r line
   do
      line=$(echo $line | tr -d '\r') 
      IFS=: read -r module branch <<< "$line"
      finalModuleName=$(echo $module | sed 's/_lbss//g')
      echo "Cloning $module"
      rm -rf ./modules
      git clone --branch $branch https://bitbucket.org/alepolab/$module ./modules/$finalModuleName
      ((COUNT=COUNT+1))
   done < "$input"
   echo "$COUNT modules cloned into modules folder, You are all set to start developing!"
}
if [ -z "$PRODUCT" ]; 
   then
   echo "Invalid input, Please specify the product you want to build!"
   printHelp 
   exit 1
   elif [ "${PRODUCT^^}" == 'HELP' ];
	then	printHelp
	else	cloneRepos 
fi