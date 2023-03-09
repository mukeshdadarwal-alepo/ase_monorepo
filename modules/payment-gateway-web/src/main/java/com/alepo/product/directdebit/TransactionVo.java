package com.alepo.product.directdebit;

import java.math.BigInteger;
import java.util.Date;

import com.alepo.product.ase.model.Bills;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberAccount;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.BillsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberAccountLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.utils.AjaxHelper;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class TransactionVo
{

    private String subscriberId;
    private Long subscriberIndex;
    private String transactionId;
    private Long webPaymentLongIndex;
    private Long gatewayIndex;
    private String version;
    private String transactionDate;
    private Bills bills;
    private SubscriberAccount subscriberAccount;
    private Subscriber subscriber;
    private SubscriberDetail subscriberDetail;


    public TransactionVo()
    {
    }


    public TransactionVo(Object[] debitInvoice) throws PortalException, SystemException
    {
        gatewayIndex = GetterUtil.getLong(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "gatewayIndex"));
        subscriberIndex = ((BigInteger) debitInvoice[0]).longValue();
        subscriberId = (String) debitInvoice[1];
        transactionId = "CRM" + System.currentTimeMillis();
        transactionDate = AjaxHelper.formatDate(new Date());
        bills = BillsLocalServiceUtil.getBills(((Integer) debitInvoice[2]).longValue());
        subscriberAccount = SubscriberAccountLocalServiceUtil.getSubscriberAccount(((Integer) debitInvoice[3]).longValue());
        subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
    }


    public Bills getBills()
    {
        return bills;
    }


    public SubscriberAccount getSubscriberAccount()
    {
        return subscriberAccount;
    }


    @Override
    public String toString()
    {
        return "[subscriberId=" + subscriberId + ", bills=" + bills + ", subscriberAccount= " + subscriberAccount.getAccountIndex() + "]";
    }


    public String getSubscriberId()
    {
        return subscriberId;
    }


    public Long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    public String getTransactionId()
    {
        return transactionId;
    }


    public Long getWebPaymentLongIndex()
    {
        return webPaymentLongIndex;
    }


    public void setWebPaymentLongIndex(Long webPaymentLongIndex)
    {
        this.webPaymentLongIndex = webPaymentLongIndex;
    }


    public Long getGatewayIndex()
    {
        return gatewayIndex;
    }


    public void setGatewayIndex(Long gatewayIndex)
    {
        this.gatewayIndex = gatewayIndex;
    }


    public String getVersion()
    {
        return version;
    }


    public void setVersion(String version)
    {
        this.version = version;
    }


    public String getTransactionDate()
    {
        return transactionDate;
    }


    public void setTransactionDate(String transactionDate)
    {
        this.transactionDate = transactionDate;
    }


    public Subscriber getSubscriber()
    {
        return subscriber;
    }


    public SubscriberDetail getSubscriberDetail()
    {
        return subscriberDetail;
    }
}
