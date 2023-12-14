package com.alepo.se.crm.billing.invoice;

import com.alepo.product.ase.model.Bills;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


public interface InvoiceTemplateInf
{

    public String getDesignFile(Bills bills) throws PortalException, SystemException;
}
