package com.alepo.se.crm.billing.invoice;

import com.alepo.se.crm.billing.model.Bills;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The InvoiceTemplateInf interface defines the contract for classes that will implement
 * invoice template functionalities.
 *
 * It outlines methods for generating, customizing, and managing invoice templates that
 * adhere to specific business requirements.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface InvoiceTemplateInf
{

    public String getDesignFile(Bills bills) throws PortalException, SystemException;
}
