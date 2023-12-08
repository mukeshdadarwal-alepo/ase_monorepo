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

package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * The extended model implementation for the Plan service. Represents a row in the &quot;plans&quot; database table, with each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.pc.model.Plan</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class PlanImpl extends PlanBaseImpl {

    /** The Constant _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(PlanImpl.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Plan#validatePlanForPurchase()
     */
    public void validatePlanForPurchase() throws AlepoRollBackException
    {
        if (isActive())
        {
            checkPlanIsAvailableToPurchaseByDate();
            checkPlanIsAvailableToPurchaseByDay();
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INACTIVE_PLAN);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Plan#checkPlanIsAvilableToPurchaseByDay()
     */
    public void checkPlanIsAvailableToPurchaseByDay() throws AlepoRollBackException
    {
        int weekNumber = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
        int currentDay = (int) Math.pow(2, weekNumber);
        List<Integer> planAvailableOn = new ArrayList<Integer>();
        _logger.debug("Current day is " + currentDay);
        int planAvailableDay = getAvailableOnDays();
        for (int i = 1; i <= 7; i++)
        {
            planAvailableOn.add((planAvailableDay & (int) Math.pow(2, i)));
        }
        if (planAvailableOn.contains(currentDay))
        {
            _logger.info("Plan is allowed to purchase on day");
        }
        else
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PLAN_IS_NOT_ALLOWED_ON_THIS_DAY);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Plan#checkPlanIsAvilableToPurchaseByDate()
     */
    public void checkPlanIsAvailableToPurchaseByDate() throws AlepoRollBackException
    {
        Date currentDate = new Date();
        Date startDate = getStartDate();
        Date endDate = getEndDate();
        if (startDate != null)
        {
            if (currentDate.after(startDate))
            {
                _logger.info("current Date " + currentDate + "is after start date " + startDate);
            }
            else
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PLAN_IS_NOT_ALIVALABLE_TO_USE);
            }
        }
        if (startDate != null && endDate != null)
        {
            if (currentDate.compareTo(startDate) >= 0 && currentDate.compareTo(endDate) <= 0)
            {
                _logger.info("current Date " + currentDate + "is between  start date " + startDate + " and end date " + endDate);
            }
            else
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PLAN_IS_NOT_ALIVALABLE_TO_USE);
            }
        }
    }
    
	public void checkIfBillingPolicyIsWithdrawn() throws PortalException, SystemException, AlepoRollBackException {
		BillingPolicy billingPolicy = billingPolicy();
		boolean isWithdrawn = billingPolicy.isIsWithdrawn();
		_logger.info("Billing policy is withdrawn : " + isWithdrawn);
		if (isWithdrawn) {
			throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_BILLING_POLICY_IS_WITHDRAWAN);
		}
	}


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.Plan#billingPolicy()
     */
    public BillingPolicy billingPolicy() throws PortalException, SystemException
    {
        return BillingPolicyLocalServiceUtil.getBillingPolicy(getBillingPolicyIndex());
    }
}