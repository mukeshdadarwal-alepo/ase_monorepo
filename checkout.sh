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
   echo -en "This will delete the modules folder, Do you really want proceed! [Y/N] :"
   read DELETE_FLAG
   if [ "${DELETE_FLAG^^}" == 'Y' ];
	then
      echo "'modules' folder deletion is in progress, please wait"	
      if [ -f "./modules/init.gradle" ]; then
         # Create backup of init.gradle
         cp ./modules/init.gradle ./init.gradle.bak
         # Delete modules folder
         rm -rf ./modules
         # Recreate modules folder
         mkdir -p ./modules
         # Restore init.gradle
         mv ./init.gradle.bak ./modules/init.gradle
      else
         # No init.gradle to preserve, just recreate the folder
         rm -rf ./modules
         mkdir -p ./modules
      fi
      echo "Deletion completed, proceeding....."
	else	
      echo "Exiting the clone module process"
      exit 1 
	fi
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
      echo "Cloning $module"
      git clone --branch $branch git@bitbucket.org:alepolab/$module ./modules/$finalModuleName
	   git fetch  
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