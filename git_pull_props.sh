#! /bin/bash
PRODUCT=$1
printHelp(){
   echo "usage: sh checkout.sh [PRODUCT]"
   echo ""
   echo "Following are the options for the PRODUCT ."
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
   echo "Please ensure your code is committed, before proceeding....."
   echo "Current directory $(pwd)"
   while IFS= read -r line
   do
      line=$(echo $line | tr -d '\r') 
      IFS=: read -r module branch <<< "$line"
      if [[ $module == *"database"* ]]; then
         finalModuleName="database"
      else
         IFS='_' read -r -a array <<< "$module"
         finalModuleName=${array[0]}
      fi
      echo "Directory $finalModuleName branch $branch"
      cd ./modules/$finalModuleName
      #echo "Current directory $(pwd)"
      git pull origin $branch
      cd ../..
      #git clone --branch $branch git@bitbucket.org:alepolab/$module ./modules/$finalModuleName
	   #git fetch  
      ((COUNT=COUNT+1))
   done < "$input"
   echo "$COUNT modules cloned into modules folder, You are all set to start development!"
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