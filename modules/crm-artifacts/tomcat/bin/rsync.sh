#!/bin/sh
LOGFILE="<APP_HOME>/logs/rsync.log"
echo "RSYNC Started at: `/bin/date`" >> $LOGFILE

rsync -avz --update -r -e "ssh -p2030" $ASE_HOME/conf/ase/templates/invoices/ alepo@HOST_IP:$ASE_HOME/conf/ase/templates/invoices/ >> $LOGFILE
rsync -avz --update -r -e "ssh -p2030" $ASE_HOME/conf/ase/templates/payment_receipt/ alepo@HOST_IP:$ASE_HOME/conf/ase/templates/payment_receipt/ >> $LOGFILE
rsync -avz --update -r -e "ssh -p2030" $ASE_HOME/conf/ase/templates/Ticket_Attachments/ alepo@HOST_IP:$ASE_HOME/conf/ase/templates/Ticket_Attachments/ >> $LOGFILE

echo "RSYNC Completed at: `/bin/date`" >> $LOGFILE
echo "------------------------------------------------------------" >> $LOGFILE
