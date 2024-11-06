#!/usr/bin/perl

# perl -w
#use strict;


use Net::SMTP;
use MIME::Base64;

use constant SMTPHOST                   => '<SMTP_HOST>';   #Email Server / SMTP Host IP : relay-out.utande.co.zw
use constant FROM                       => '<FROM_EMAIL_ID>'; #From Email Address : WicketEmailAlert@utande.co.zw
use constant ALEPOMAILID                => '<TO_EMAIL_ID>'; #To Email Address : alarms@alepo.com
#use constant ALEPOMAILID1               => 'noreply@alepo.com'; #To Email Address
use constant SMTPAUTHUSER               => '<SMTP_AUTH_USER>'; #SMTP User for Authentication - fjwmxa
use constant SMTPAUTHPASS               => '<SMTP_AUTH_PASS>'; #SMTP User password for Authentication - digicel12
use constant SMTPDOMAIN                 => '<SMTP_DOMAIN>'; #SMTP Client Domain - digicelgroup.com
use constant CLIENT_NAME              => '<CLIENT_NAME>';  #Client Name to appear in subject

#######################################################################################

    # IP of EMS Server.
    $SERVERIP="<SERVER_IP>";

    #Days Left for License Expiry
    # (1) quit unless we have the correct number of command-line args
    $NUM_ARGS = $#ARGV + 1;
    if ($NUM_ARGS != 1) {
        print "\nUsage: EmailAlert_license_expired.pl 50 - where 50 : Days Remaining\n";
        exit;
    } else {
		$DAYSREMAINING=$ARGV[0];
	}
	
    $smtp = Net::SMTP->new(SMTPHOST,
        port => 587,
        Hello => SMTPDOMAIN,
        Timeout => 30,
    );

    $smtp->datasend("AUTH LOGIN\n");
    $smtp->response();

    $smtp->datasend(encode_base64(SMTPAUTHUSER));
    $smtp->response();
    $smtp->datasend(encode_base64(SMTPAUTHPASS));
    $smtp->response();

    $smtp->mail(FROM);
    $smtp->to(ALEPOMAILID);
    $smtp->recipient(ALEPOMAILID);
    #$smtp->recipient(ALEPOMAILID1);

    $smtp->data();
    $smtp->datasend("From:".FROM."\n");
    $smtp->datasend("Content-type: multipart/mixed;  boundary=\"alepo\"\n");

    #################################################################################
    ###########     Change the Subject and Body of Alert accordingly      ###########
    #################################################################################

    $smtp->datasend("Subject: $CLIENT_NAME Alert !!! License expiry date is near of CRM : $SERVERIP");
    $smtp->datasend("\n");
    $smtp->datasend("Hello, this is an automatic alert due to license expiry date is approaching near for CRM at server = $SERVERIP" );
    $smtp->datasend("\nLicense will expire in $DAYSREMAINING days.\n");
    $smtp->datasend("\n");
    $smtp->datasend("\n");
    $smtp->datasend("\( Note : Please mark this sender as safe to avoid getting this alert in Junk Mail\)\.\n");
    $smtp->datasend("\n");

    $smtp->dataend();
    $smtp->quit();

