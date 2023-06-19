#!/bin/sh

###############################################
#### Change these paths as per your Deployment
##############################################

#ADDED to check so that only non root user can installed the product.
if [ $USER == "root" ]; then
   echo -en "\033[31m Product can not be installed with root user,Please create some other user\033[0m \n"
   exit 1 ;
fi
export DIST_HOME=/tmp/ase_dist_`date +%Y%m%d_%H%M%S`
export ADMIN_DIST_HOME=$DIST_HOME/ase
#########################################
### MAIN
########################################
if [ $# != 1 ]
then
	echo "Invalid Command - No File to process"
	echo "Usage: sh ase_install.sh tar_file"
	exit -1
fi
rm -rf $DIST_HOME
mkdir -p $DIST_HOME/ase
cp $1 $DIST_HOME
cd $DIST_HOME
echo "Extracting $1 to $DIST_HOME/ase"
tar -xzf $1 -C ./ase


#########################################
### Check For User Input. 
#########################################
echo "Please Select Option To Do Installation. Before proceeding please make sure the database is setup properly"
echo "Options:"
echo "1 For ADMIN Installation."
echo "2 To Exit."

while read inputline
do
WHATCOMPT="$inputline"
#echo $WHATCOMPT;
if [ -z "${WHATCOMPT}" ];
then
	exit
fi


#####################################################
### Invoke The Install Script Based on User Input.
#####################################################
case $WHATCOMPT in
  1) 
		dos2unix ase/scripts/crminstall.sh
		sh ase/scripts/crminstall.sh $DIST_HOME 
		echo "Deleting $DIST_HOME after installation"
		rm -rf $DIST_HOME
		exit
		;;
  2)	exit -1;;
  *) echo "Invalid Option Selected."
esac
done
