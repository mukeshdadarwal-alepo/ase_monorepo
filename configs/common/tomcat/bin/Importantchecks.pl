#!/usr/bin/perl
#use strict;
#####################################################################
#                                                                   #
#               Utility Script                                      #
#               Company - Alepo Technologies Pvt Ltd.               #
#               Author  - Monica Srivastava                         #
#               Date    - 09-17-2013                                #
#               Description - This script will be invoked via cron  #
#                             and will query Database for last      #
#                             billing entry and in case there is no #
#                             entry it will send alert              #
#               Updated By: Dinesh Raghav 29-Sep-2014.              #
#                           Added to read details from operation    #
#                           history,removed file grep logic.
#               Updated By: Sameer Agarwal 04-Jan-2015.             #
#               #            Added for health check                 #
#               #                                                   #
#####################################################################


use DBI;
use DBD::mysql;
my $ARGC = @ARGV;

if ($ARGC < 1) {
 print " Usage: $0 <ConfigFile> \n";
 print " <ConfigFile> - BillingAlert.conf \n";
 exit 0;
}


################################## Parse the Configuration File  ###################################################


my $config_file=$ARGV[0];
my %Config = ();
# Function to Parse the Environment Variables
sub parse_config_file {
    local ($config_line, $Name, $Value, $Config);
    my ($File, $Config) = @_;
    open (CONFIG, "$File") or die "ERROR: Config file not found : $File";
    while (<CONFIG>) {
        $config_line=$_;
        chop ($config_line);          # Remove trailling \n
        $config_line =~ s/^\s*//;     # Remove spaces at the start of the line
        $config_line =~ s/\s*$//;     # Remove spaces at the end of the line
        if ( ($config_line !~ /^#/) && ($config_line ne "") ){    # Ignore lines starting with # and blank lines
            ($Name, $Value) = split (/=/, $config_line);          # Split each line into name value pairs
            $$Config{$Name} = $Value;                             # Create a hash of the name value pairs
        }
    }
    close(CONFIG);
}
parse_config_file ($config_file, \%Config);  # Call the Function to create the Config hash

@date=localtime;
$datestring = sprintf("%4d-%02d-%02d", $date[5]+1900, $date[4]+1,$date[3]);

######### Store the Configuration Variables to the script's local variable. #########################################
my $PlatForm=$Config{PlatForm};
my $Host=$Config{Host};
my $Port=$Config{Port};
my $LogPath=$Config{LogPath};
my $Database=$Config{DatabaseName};
my $DatabaseUser=$Config{DatabaseUser};
my $DatabasePassword=$Config{DatabasePassword};
my $SendMailPath=$Config{SendMailPath};
my $ConfPath=$Config{ConfPath};
my $EmailSubject=$Config{EmailSubject};
my $EmailBody=$Config{EmailBody};
my $Client=$Config{Client};
my $BillingLogPath=$Config{BillingLogPath};
my $FilePath=$Config{FilePath};

my $datetime =localtime();
my ($d,$m,$y) = (localtime)[3,4,5];
my $mdy = sprintf '%d%02d%02d', $y+1900, $m+1,$d;

open(LOGFILE,"+>>$LogPath");
print LOGFILE "\n";
print LOGFILE "*" x 150;
print LOGFILE "\n". localtime()." Starting Process to check Billing Status for Current Date: $datestring";


# Create DATA SOURCE NAME and connect to Database.
my $dsn = "dbi:$PlatForm:$Database:$Host:$Port";
my $DBIconnect = DBI->connect($dsn, $DatabaseUser, $DatabasePassword);

if (!$DBIconnect) {
 print "Status=$Config{FailedStatus}\n";
 print "ErrorMessage=$DBI::errstr\n";
 print LOGFILE "\n". localtime()." Failed to connect to Database, Error :($DBI::errstr)";
 exit;
}
else {
 print LOGFILE "\n". localtime()." Database Connection Successful dsn=$dsn, dbuser=$DatabaseUser, dbpassword=$DatabasePassword";
}


######################## Query DB to get Last Billing Status #############################################
#my $sql = "Select Status  from SystemActionHistory where date(ActionDate) = CURDATE()";
#print LOGFILE "\n". localtime()." Firing query to get Last Billing Status :$sql ";

#my $sth = $DBIconnect->prepare($sql);

#$sth->execute();
#my $Status = $sth->fetchrow_array;
#$sth->finish;

my $scratchcard = 0;
my $RenewalCount = 0;
my $NewRegistration=0;
my $onlinerefill=0;
my $addonservice=0;
my $Suspended=0;
my $ExpiredInvoice=0;
my $ExpiredMEDuser=0;
my $renew_result_count=0;
my $newreg_result_count=0;
my $scratchcd_result_count=0;
my $onlineref_result_count=0;
my $addserv_result_count=0;
my $suspendGEDcrossed_result_count=0;
my $expired_result_count=0;
my $expiredmed_result_count=0;
my $paymentgreaterthan=0;
my $batchbillingtotal=0;
my $gbbalancemore=0;
my $gbbalancemore1=0;
my $twicebankadj=0;
my $twicepaymentposted=0;
my $twiceplanswitch=0;
my $py_unknown=0;
my $py_cash=0;
my $py_voucher=0;
my $py_discount=0;
my $bankadjustapi=0;
my $paymentgreaterthan_result_count=0;
my $batchbillingtotal_result_count=0;
my $gbbalancemore_result_count=0;
my $gbbalancemore1_result_count=0;
my $twicebankadj_result_count=0;
my $twicepaymentposted_result_count=0;
my $twiceplanswitch_result_count=0;
my $py_unknown_result_count=0;
my $py_cash_result_count=0;
my $py_voucher_result_count=0;
my $py_discount_result_count=0;
my $bankadjustapi_result_count=0;

#if (length $Status > 0) {
 #   print LOGFILE "\n". localtime()." Billing executed for Current Date:$datestring with Status:$Status.";
 ###Renewal Count
 my $billing_renewal = "select count(userindex) as RenewalCount from operationshistory where operationseventindex=39 and date(eventdate)=curdate() and operatorid='Batch Billing'";
    my $sth_renewal = $DBIconnect->prepare($billing_renewal);

    $sth_renewal->execute();
    $sth_renewal->bind_columns(undef,\$RenewalCount);
    $renew_result_count=$sth_renewal->rows;
    if($renew_result_count > 0 ) {
        while($sth_renewal->fetchrow_array()){
           print "\n Users Renewed[RenewalCount] = $RenewalCount";
        };
    }
    $sth_renewal->finish;
 ###New registrations
 my $newregistrations = "select count(userindex) as NewRegistration from operationshistory where operationseventindex=26 and date(eventdate)=curdate()-1";
    my $sth_newreg = $DBIconnect->prepare($newregistrations);

     $sth_newreg->execute();
     $sth_newreg->bind_columns(undef,\$NewRegistration);
     $newreg_result_count=$sth_newreg->rows;
     if($newreg_result_count > 0 ) {
         while($sth_newreg->fetchrow_array()){
            print "\n New Registrations last day[NewRegistration] = $NewRegistration";
         };
     }
    $sth_newreg->finish;
  ##Scratch Card refill
  my $scratchcd = "select count(userindex) as scratchcard from operationshistory where operationseventindex=20 and date(eventdate)=curdate()-1";
      my $sth_scratchcd = $DBIconnect->prepare($scratchcd);

       $sth_scratchcd->execute();
       $sth_scratchcd->bind_columns(undef,\$scratchcard);
       $scratchcd_result_count=$sth_scratchcd->rows;
       if($scratchcd_result_count > 0 ) {
           while($sth_scratchcd->fetchrow_array()){
              print "\n Scratch card[scratchcard] = $scratchcard";
           };
       }
    $sth_scratchcd->finish;
   ##Online Refill
   my $onlineref = "select count(userindex) as onlinerefill from operationshistory where operationseventindex=58 and date(eventdate)=curdate()-1";
         my $sth_onlineref = $DBIconnect->prepare($onlineref);

          $sth_onlineref->execute();
          $sth_onlineref->bind_columns(undef,\$onlinerefill);
          $onlineref_result_count=$sth_onlineref->rows;
          if($onlineref_result_count > 0 ) {
              while($sth_onlineref->fetchrow_array()){
                 print "\n Online refills[onlinerefill] = $onlinerefill";
              };
          }
    $sth_onlineref->finish;
    ##Add ON Services purchased
    my $addserv = "select count(userindex) as addonservice from operationshistory where operationseventindex=33 and date(eventdate)=curdate()-1";
             my $sth_addserv = $DBIconnect->prepare($addserv);

              $sth_addserv->execute();
              $sth_addserv->bind_columns(undef,\$addonservice);
              $addserv_result_count=$sth_addserv->rows;
              if($addserv_result_count > 0 ) {
                  while($sth_addserv->fetchrow_array()){
                     print "\n Add on services[addonservice] = $addonservice";
                  };
              }
    $sth_addserv->finish;
    ##Users Susended as GED crossed
    my $suspendGEDcrossed = "select count(userindex) as Suspended from users where date(graceperiodexpiration)=curdate()-1 and date(suspenddate)=curdate()";
                 my $sth_suspendGEDcrossed = $DBIconnect->prepare($suspendGEDcrossed);

                  $sth_suspendGEDcrossed->execute();
                  $sth_suspendGEDcrossed->bind_columns(undef,\$Suspended);
                  $suspendGEDcrossed_result_count=$sth_suspendGEDcrossed->rows;
                  if($suspendGEDcrossed_result_count > 0 ) {
                      while($sth_suspendGEDcrossed->fetchrow_array()){
                         print "\n Users suspended because GED crossed[Suspended] = $Suspended";
                      };
                  }
    $sth_suspendGEDcrossed->finish;
    ##Users expired as outstanding invoice
    my $expired = "select count(userindex) as ExpiredInvoice from operationshistory where operationseventindex=49 and date(eventdate)=curdate() and operatorid='Batch Billing'";
                     my $sth_expired = $DBIconnect->prepare($expired);

                      $sth_expired->execute();
                      $sth_expired->bind_columns(undef,\$ExpiredInvoice);
                      $expired_result_count=$sth_expired->rows;
                      if($expired_result_count > 0 ) {
                          while($sth_expired->fetchrow_array()){
                             print "\n Users expired because of outstanding invoice[ExpiredInvoice] = $ExpiredInvoice";
                          };
                      }
    $sth_expired->finish;
    ##Prepaid users expired as MED crossed
    my $expiredmed = "Select count(UserIndex) as ExpiredMEDuser From Users Where UserExpiryDate IS NULL And Users.SuspendDate IS NULL And ManualExpirationDate IS NOT NULL And date(ManualExpirationDate) = curdate()-1";
                         my $sth_expiredmed = $DBIconnect->prepare($expiredmed);

                          $sth_expiredmed->execute();
                          $sth_expiredmed->bind_columns(undef,\$ExpiredMEDuser);
                          $expiredmed_result_count=$sth_expiredmed->rows;
                          if($expiredmed_result_count > 0 ) {
                              while($sth_expiredmed->fetchrow_array()){
                                 print "\n Prepaid Users expired because of MED crossed[ExpiredMEDuser] = $ExpiredMEDuser";
                              };
                          }
    $sth_expiredmed->finish;
#payment amount is greater than 50000
my $paymentgreaterthan = "select count(userindex) as paymentgreater from payments where Amount > 50000 and date(CreateDate)=curdate()-1";
                     my $sth_paymentgreaterthan = $DBIconnect->prepare($paymentgreaterthan);

                      $sth_paymentgreaterthan->execute();
                      $sth_paymentgreaterthan->bind_columns(undef,\$paymentgreater);
                      $paymentgreaterthan_result_count=$sth_paymentgreaterthan->rows;
                      if($paymentgreaterthan_result_count > 0 ) {
                          while($sth_paymentgreaterthan->fetchrow_array()){
                             print "\n Users having payment greater than 50000[paymentgreaterthan] = $paymentgreater";
                          };
                      }
    $sth_paymentgreaterthan->finish;
#Total number of users billed in batch billing
my $batchbillingtotal = "select count(userindex) as batchtotal from operationshistory where date(eventdate)=curdate() and operatorid='Batch Billing'";
                     my $sth_batchbillingtotal = $DBIconnect->prepare($batchbillingtotal);

                      $sth_batchbillingtotal->execute();
                      $sth_batchbillingtotal->bind_columns(undef,\$batchtotal);
                      $batchbillingtotal_result_count=$sth_batchbillingtotal->rows;
                      if($batchbillingtotal_result_count > 0 ) {
                          while($sth_batchbillingtotal->fetchrow_array()){
                             print "\n Users billed in batch billing[batch billing total] = $batchtotal";
                          };
                      }
    $sth_batchbillingtotal->finish;
#GB balance is greater than 300 GB
my $gbbalancemore = "select count(crmsystemid) as gbbalance from bankinstances where balance > '322122547200'";
                     my $sth_gbbalancemore = $DBIconnect->prepare($gbbalancemore);

                      $sth_gbbalancemore->execute();
                      $sth_gbbalancemore->bind_columns(undef,\$gbbalance);
                      $gbbalancemore_result_count=$sth_gbbalancemore->rows;
                      if($gbbalancemore_result_count > 0 ) {
                          while($sth_gbbalancemore->fetchrow_array()){
                             print "\n Users bank more than 300 GB[gbbalancemore] = $gbbalance";
                          };
                      }
    $sth_gbbalancemore->finish;

#GB balance is greater than 500 GB
my $gbbalancemore1 = "select count(crmsystemid) as gbbalance1 from bankinstances where balance > '536870912000'";
                     my $sth_gbbalancemore1 = $DBIconnect->prepare($gbbalancemore1);

                      $sth_gbbalancemore1->execute();
                      $sth_gbbalancemore1->bind_columns(undef,\$gbbalance1);
                      $gbbalancemore1_result_count=$sth_gbbalancemore1->rows;
                      if($gbbalancemore1_result_count > 0 ) {
                          while($sth_gbbalancemore1->fetchrow_array()){
                             print "\n Users bank more than 500 GB[gbbalancemore] = $gbbalance1";
                          };
                      }
    $sth_gbbalancemore1->finish;
#bank adjustment performed more than 2 times
my $twicebankadj = "select userindex as twicebank from operationshistory where operationseventindex=44 and date(eventdate)=curdate()-1 group by userindex having count(userindex)>1";
                     my $sth_twicebankadj = $DBIconnect->prepare($twicebankadj);

                      $sth_twicebankadj->execute();
                      $sth_twicebankadj->bind_columns(undef,\$twicebank);
                      $twicebankadj_result_count=$sth_twicebankadj->rows;
                      if($twicebankadj_result_count > 0 ) {
                          while($sth_twicebankadj->fetchrow_array()){
                             print "\n Users bank adjusted twice or more[twicebankadjustment] = $twicebank";
                          };
                      }
    $sth_twicebankadj->finish;
#payment posted 2 or more times on the same day
my $twicepaymentposted = "select userindex as twicepayment from operationshistory where operationseventindex=36 and date(eventdate)=curdate()-1 group by userindex having count(userindex) > 1";
                     my $sth_twicepaymentposted = $DBIconnect->prepare($twicepaymentposted);

                      $sth_twicepaymentposted->execute();
                      $sth_twicepaymentposted->bind_columns(undef,\$twicepayment);
                      $twicepaymentposted_result_count=$sth_twicepaymentposted->rows;
                      if($twicepaymentposted_result_count > 0 ) {
                          while($sth_twicepaymentposted->fetchrow_array()){
                             print "\n Users payment posted twice or more[twicepaymentposted] = $twicepayment";
                         };
                      }
    $sth_twicepaymentposted->finish;
#plan switch 2 or more times on the same day
my $twiceplanswitch = "select userindex as twiceswitch from operationshistory where operationseventindex=17 and date(eventdate)=curdate()-1 group by userindex having count(userindex) > 2";
                     my $sth_twiceplanswitch = $DBIconnect->prepare($twiceplanswitch);

                      $sth_twiceplanswitch->execute();
                      $sth_twiceplanswitch->bind_columns(undef,\$twiceswitch);
                      $twiceplanswitch_result_count=$sth_twiceplanswitch->rows;
                      if($twiceplanswitch_result_count > 0 ) {
                          while($sth_twiceplanswitch->fetchrow_array()){
                             print "\n Users switched plan twice on the same day[twiceplanswitch] = $twiceswitch";
                          };
                      }
    $sth_twiceplanswitch->finish;
#payments posted per day, categorized by payment method as unknown
my $py_unknown = "select count(UserIndex) as pyunknown from payments,paymentmethods where payments.PaymentMethod=paymentmethods.METHODINDEX and date(CreateDate)=curdate()-1 and PaymentMethod=0";
                     my $sth_py_unknown = $DBIconnect->prepare($py_unknown);

                      $sth_py_unknown->execute();
                      $sth_py_unknown->bind_columns(undef,\$pyunknown);
                      $py_unknown_result_count=$sth_py_unknown->rows;
                      if($py_unknown_result_count > 0 ) {
                          while($sth_py_unknown->fetchrow_array()){
                             print "\n Paymnets done with method as unknown[unknown_payments] = $pyunknown";
                          };
                      }
    $sth_py_unknown->finish;
#payments posted per day, categorized by payment method as cash
my $py_cash = "select count(UserIndex) as pycash from payments,paymentmethods where payments.PaymentMethod=paymentmethods.METHODINDEX and date(CreateDate)=curdate()-1 and PaymentMethod=3";
                     my $sth_py_cash = $DBIconnect->prepare($py_cash);

                      $sth_py_cash->execute();
                      $sth_py_cash->bind_columns(undef,\$pycash);
                      $py_cash_result_count=$sth_py_cash->rows;
                      if($py_cash_result_count > 0 ) {
                          while($sth_py_cash->fetchrow_array()){
                             print "\n Payments done with method as cash[cash_payments] = $pycash";
                          };
                      }
    $sth_py_cash->finish;
#payments posted per day, categorized by payment method as voucher refill
my $py_voucher = "select count(UserIndex) as pyvoucher from payments,paymentmethods where payments.PaymentMethod=paymentmethods.METHODINDEX and date(CreateDate)=curdate()-1 and PaymentMethod=6";
                     my $sth_py_voucher = $DBIconnect->prepare($py_voucher);

                      $sth_py_voucher->execute();
                      $sth_py_voucher->bind_columns(undef,\$pyvoucher);
                      $py_voucher_result_count=$sth_py_voucher->rows;
                      if($py_voucher_result_count > 0 ) {
                          while($sth_py_voucher->fetchrow_array()){
                             print "\n Payments done with method as voucher refill[voucher_payments] = $pyvoucher";
                          };
                      }
    $sth_py_voucher->finish;
#payments posted per day, categorized by payment method as discount
my $py_discount = "select count(UserIndex) as discount from payments,paymentmethods where payments.PaymentMethod=paymentmethods.METHODINDEX and date(CreateDate)=curdate()-1 and PaymentMethod=20";
                     my $sth_py_discount = $DBIconnect->prepare($py_discount);

                      $sth_py_discount->execute();
                      $sth_py_discount->bind_columns(undef,\$discount);
                      $py_discount_result_count=$sth_py_discount->rows;
                      if($py_discount_result_count > 0 ) {
                          while($sth_py_discount->fetchrow_array()){
                             print "\n Payments done with method as discount[discount_paymnets] = $discount";
                          };
                      }
    $sth_py_discount->finish;
#Bank adjusted by extrnal api
my $bankadjustapi = "select count(userindex) as bankapi from operationshistory where operationseventindex=44 and date(eventdate)=curdate()-1 and OPERATORID in ('cbbadj')";
                     my $sth_bankadjustapi = $DBIconnect->prepare($bankadjustapi);

                      $sth_bankadjustapi->execute();
                      $sth_bankadjustapi->bind_columns(undef,\$bankapi);
                      $bankadjustapi_result_count=$sth_bankadjustapi->rows;
                      if($bankadjustapi_result_count > 0 ) {
                          while($sth_bankadjustapi->fetchrow_array()){
                             print "\n Users bank adjusted by external api[bankadjustedexternalapi] = $bankapi";
                          };
                      }
    $sth_bankadjustapi->finish;

#
    # print LOGFILE "\n". localtime()." TotalBilledUsers=$TotalCount, Users Renewed[RenewalCount] = $RenewalCount, Users Expired[ExpiredCount] = $ExpiredCount, Users Switched[SwitchCount]=$SwitchCount, Users Failed[FailedCount]=$FailedCount";

   SEND_ALERT_STATUS();
#}
#else {
 #  print LOGFILE "\n". localtime()." No Entry found of Billing for Today's date:$datestring in SystemActionHistory Table, hence sending alert.";
  # SEND_ALERT_FAILURE();
#}

#sub SEND_ALERT_FAILURE
#{
 #  my $Subject="$Client Alert !!! Batch Billing not executed for Current Date:$datestring";
  # my $Body="\n\n Hello, \n This is an automatic alert generated at $datetime for Billing not executed.\nPlease consult Alepo Support. \n\n\n( Note : Please mark this sender as safe to avoid getting this alert in Junk Mail).\n";
  # open (OUTPUTFILE, "> $EmailSubject");
  # print OUTPUTFILE "$Subject\n";

   #open (OUTPUTFILE2, "> $EmailBody");
   #print OUTPUTFILE2 "$Body\n";

   #system "perl $SendMailPath $ConfPath $EmailSubject $EmailBody";
   #system "rm -f $EmailSubject $EmailBody";
#}

sub SEND_ALERT_STATUS
{
   my $Subject="$Client Alert !!! Current Date:$datestring Important checks";
   my $Body="\n\n Hello, \n This is an automatic alert generated at $datetime for Important checks of BCL.\n\n Total users billed in today's batch billing =$batchtotal\n Total Users Renewed in today's batch billing= $RenewalCount\n Total users expired in today's because of insufficient balance= $ExpiredInvoice\n Total users expired in today's batchbilling because of MED crossed= $ExpiredMEDuser\n Total users suspended by today's batch billing because of GED crossed= $Suspended\n Total number of Addon services purchased yesterday=$addonservice\n Total number of voucher refill done yesterday by scratch cards =$scratchcard\n Total online refills done yesterday =$onlinerefill \n Total number of new registrations done yesterday =$NewRegistration\n Total number of payments done yesterday where payment is greater than 50000 =$paymentgreater\n Total number of payments done yesterday by mode as unknown =$pyunknown\n Total number of payments done yesterday by mode as cash =$pycash\n Total number of payments done yesterday by mode as voucher =$pyvoucher\n Total number of payments done yesterday by mode as discount =$discount\n Total number of users whose bank balance is more than 300GB =$gbbalance\n Total number of users whose bank balance is more than 500GB =$gbbalance1\n Total number of users whose bank was adjusted twice or more yesterday =$twicebankadj_result_count\n Total number of users whose payment was adjusted twice or more yesterday =$twicepaymentposted_result_count\n Total number of users who did plan switch thrice or more yesterday =$twiceplanswitch_result_count\n Total number of bankadjustments done by external api yesterday =$bankapi\n\n( Note : Please mark this sender as safe to avoid getting this alert in Junk Mail).\n";
   open (OUTPUTFILE, "> $EmailSubject");
   print OUTPUTFILE "$Subject\n";

   open (OUTPUTFILE2, "> $EmailBody");
   print OUTPUTFILE2 "$Body\n";
   system "perl $SendMailPath $ConfPath $EmailSubject $EmailBody";
   system "rm -f $EmailSubject $EmailBody";
}

$DBIconnect->disconnect;
close_LOG();

#######Sub Routine to close log file
sub close_LOG
{
   close(LOGFILE);
}
