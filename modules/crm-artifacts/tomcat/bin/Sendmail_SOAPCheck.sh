#!/usr/bin/perl 

use constant FROM                       => 'WimaxFijiAlerts@digicelgroup.com'; #From Email Address
#use constant SMTPHOST                   => '10.150.102.244'; #Email Server / SMTP Host IP
use constant SMTPHOST                   => '127.0.0.1'; #Email Server / SMTP Host IP
use Net::SMTP;
use MIME::Base64;
use constant ALEPOMAILID1               => 'alarms@alepo.com';  #To Email Address
#Bug 5925 - All the alert files responsible for sending mails, need to have check for SMTP authentication.ALP_RAG.14-Oct-2011
use constant SMTPAUTHUSER               => 'fjwmxa'; #SMTP User for Authentication
use constant SMTPAUTHPASS               => 'digicel12'; #SMTP User password for Authentication
use constant SMTPDOMAIN                => 'digicelgroup.com'; #SMTP Client Domain

# $ARGV[0] =  Service Name passed as Arugment
$ServicesName=$ARGV[0];
$first=$ARGV[1];

##################################################################################
##
## Send Alert if Alepo Services are down
##
##################################################################################


  if (SMTPAUTHUSER!="SMTP_AUTH_USER" || SMTPAUTHPASS != "SMTP_AUTH_PASS")
   {
         $smtp = Net::SMTP->new(SMTPHOST,
         port => 25,
         Hello => SMTPDOMAIN,
         Timeout => 30,
	debug => 1
         );

         $smtp->datasend("AUTH LOGIN\n");
         $smtp->response();

         $encoded_smtp_user = encode_base64(SMTPAUTHUSER);
         $encoded_smtp_pass = encode_base64(SMTPAUTHPASS);

         $smtp->datasend("$encoded_smtp_user\n");
         $smtp->response();

         $smtp->datasend("$encoded_smtp_pass\n");
         $smtp->response();
  }
  else{
    	 $smtp = Net::SMTP->new(SMTPHOST,debug => 1);
  }

  $smtp->mail(FROM);

  $smtp->recipient(ALEPOMAILID1);

  $smtp->data();

  $smtp->datasend("From:".FROM."\n");
  $smtp->datasend("Content-Type: text/html \n");

  $smtp->datasend("Subject: Alert Digicel FIJI Staging Server !!! $ServicesName service is Up but not able to get Soap response");
  $smtp->datasend("\n");
  $smtp->datasend("\n");
  $smtp->datasend("Kindly login to Admin urls and check if you are able to get the data on interface");
  $smtp->datasend("\( Note : Please mark this sender as safe to avoid getting this alert in Junk Mail\)\.\n");
  $smtp->datasend("\n");
  $smtp->dataend();
  $smtp->quit();