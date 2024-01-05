package com.alepo.product.invoice;

import java.io.File;

import org.apache.commons.lang.StringUtils;

import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.Bills;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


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
