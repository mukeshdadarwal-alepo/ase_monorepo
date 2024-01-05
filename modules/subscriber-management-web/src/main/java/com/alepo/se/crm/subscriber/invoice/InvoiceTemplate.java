package com.alepo.se.crm.subscriber.invoice;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.billing.invoice.InvoiceTemplateInf;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.io.File;

import org.apache.commons.lang.StringUtils;


public class InvoiceTemplate implements InvoiceTemplateInf
{

    public InvoiceTemplate()
    {
    }


    public String getDesignFile(Bills bills) throws PortalException, SystemException
    {
        String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber((long) bills.getUserIndex());
        String designFile = "invoice.rptdesign";
        if (StringUtils.isNotEmpty(subscriber.fetchBillingPolicy().getInvoiceTemplate())
                && subscriber.fetchBillingPolicy().getInvoiceTemplate().endsWith(".rptdesign"))
        {
            designFile = subscriber.fetchBillingPolicy().getInvoiceTemplate();
        }
        String templateFileName = outputfilePath + File.separator + designFile;
        return templateFileName;
    }
}