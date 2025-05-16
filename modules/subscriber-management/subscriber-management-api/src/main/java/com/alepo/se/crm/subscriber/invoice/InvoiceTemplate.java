package com.alepo.se.crm.subscriber.invoice;

import com.alepo.se.crm.billing.invoice.InvoiceTemplateInf;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.AdminConstants;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.io.File;

import org.apache.commons.lang.StringUtils;


/**
 * Represents an invoice template that implements the InvoiceTemplateInf interface. This
 * class provides the structure and functionality to manage invoice templates, including
 * the creation and retrieval of design files for bills.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InvoiceTemplate implements InvoiceTemplateInf
{

    /**
     * Constructor for InvoiceTemplate. Initializes a new instance of the InvoiceTemplate
     * class.
     *
     * @AIGeneratedComment.
     */
    public InvoiceTemplate()
    {
    }


    /**
     * Retrieves the design file associated with the provided Bills object. This method is
     * responsible for fetching the file that defines the visual layout of the bill.
     * 
     * @param bills The Bills object for which the design file is to be retrieved.
     * @return The path to the design file as a String.
     * @throws PortalException If there is an issue within the portal's framework.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public String getDesignFile(Bills bills) throws PortalException, SystemException
    {
        String outputfilePath = AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator + "templates"
                + File.separator;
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