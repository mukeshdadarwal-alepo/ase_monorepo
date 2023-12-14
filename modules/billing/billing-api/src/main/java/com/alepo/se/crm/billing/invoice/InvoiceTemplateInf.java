package com.alepo.se.crm.billing.invoice;

import com.alepo.se.crm.billing.model.Bills;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


public interface InvoiceTemplateInf
{

    public String getDesignFile(Bills bills) throws PortalException, SystemException;
}
