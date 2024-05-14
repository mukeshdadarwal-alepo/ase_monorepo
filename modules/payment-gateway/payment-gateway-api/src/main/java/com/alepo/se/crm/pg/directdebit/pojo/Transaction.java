package com.alepo.se.crm.pg.directdebit.pojo;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * 
 * @author JitendraJaware
 * @description This is the transaction POJO to be used for parsing the debit api xml to
 *              pojo. Such type of custom pojo needs to created for parsing the different
 *              pojo. This class name will be used as first parameter to
 *              UIHelper.convertXMLToObject(className, xmlString)
 */
@XmlRootElement(name = "root")
@XmlType(propOrder = {"date", "fromacct", "transactiontypecode", "crmtransactionid", "transactionstatuscode", "transactionstatusmessage"})
public class Transaction
{

    private String date, fromacct, transactiontypecode, crmtransactionid, transactionstatuscode, transactionstatusmessage;


    @XmlElement(name = "DATE")
    public String getDate()
    {
        return date;
    }


    public void setDate(String date)
    {
        this.date = date;
    }


    @XmlElement(name = "fromacct")
    public String getFromacct()
    {
        return fromacct;
    }


    public void setFromacct(String fromacct)
    {
        this.fromacct = fromacct;
    }


    @XmlElement(name = "TransactionTypeCode")
    public String getTransactiontypecode()
    {
        return transactiontypecode;
    }


    public void setTransactiontypecode(String transactiontypecode)
    {
        this.transactiontypecode = transactiontypecode;
    }


    @XmlElement(name = "CRMTransactionId")
    public String getCrmtransactionid()
    {
        return crmtransactionid;
    }


    public void setCrmtransactionid(String crmtransactionid)
    {
        this.crmtransactionid = crmtransactionid;
    }


    @XmlElement(name = "TransactionStatusCode")
    public String getTransactionstatuscode()
    {
        return transactionstatuscode;
    }


    public void setTransactionstatuscode(String transactionstatuscode)
    {
        this.transactionstatuscode = transactionstatuscode;
    }


    @XmlElement(name = "TransactionStatusMessage")
    public String getTransactionstatusmessage()
    {
        return transactionstatusmessage;
    }


    public void setTransactionstatusmessage(String transactionstatusmessage)
    {
        this.transactionstatusmessage = transactionstatusmessage;
    }


    @Override
    public String toString()
    {
        return "[date=" + date + ", fromacct=" + fromacct + ", transactiontypecode=" + transactiontypecode + ", crmtransactionid=" + crmtransactionid
                + ", transactionstatuscode=" + transactionstatuscode + ", transactionstatusmessage=" + transactionstatusmessage + "]";
    }
}