/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.crm.billing.model.ManualBilling;
import com.alepo.se.crm.billing.service.ManualBillingLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.ManualBillingLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the manual billing local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.ManualBillingLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ManualBillingLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.billing.model.ManualBilling",
	service = AopService.class
)
public class ManualBillingLocalServiceImpl
	extends ManualBillingLocalServiceBaseImpl {

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ManualBillingLocalService#addManualBilling(int, java.lang.String, int, java.lang.String, float)
     */
    public ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount)
            throws SystemException
    {
        int glCode = 512; // Default GLCODE for Debit
        if (transactionType.equalsIgnoreCase("Credit"))
        {
            amount = -amount;
            glCode = 503; // GLCODE for Credit
        }
        return addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount, glCode);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ManualBillingLocalService#addManualBilling(int, java.lang.String, int, java.lang.String, float)
     */
    public ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount,
            int glcode) throws SystemException
    {
        ManualBilling manualBilling = ManualBillingLocalServiceUtil.createManualBilling(/* TODO: FIX PRIMARY KEY*/);
        manualBilling.setManualBillingIndex(0l);
        manualBilling.setType(1);
        manualBilling.setCreateDate(new Date());
        manualBilling.setCreator(loggedInUserid);
        manualBilling.setUserIndex(subscriberIndex);
        manualBilling.setRemark(description);
        manualBilling.setCharge(amount);
        manualBilling.setChargeGlCode(glcode);
        return super.addManualBilling(manualBilling);
    }
}