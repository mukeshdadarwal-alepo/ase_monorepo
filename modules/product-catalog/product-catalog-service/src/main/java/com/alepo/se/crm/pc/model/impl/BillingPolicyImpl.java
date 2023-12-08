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

import java.util.Calendar;

/**
 * The extended model implementation for the BillingPolicy service. Represents a row in the &quot;billingPolicies&quot; database table, with each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.pc.model.BillingPolicy</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class BillingPolicyImpl extends BillingPolicyBaseImpl {

    /**
     * Returns the number of days in a billing cycle duration.
     * 
     * @return the billing policy duration
     */
    public int getBillingPolicyDuration()
    {
        int billingDuration = getCycleDuration();
        if (billingDuration == 2)
        {
            return 7;
        }
        else if (billingDuration == 3)
        {
            Calendar now = Calendar.getInstance();
            return now.getActualMaximum(Calendar.DAY_OF_MONTH);
        }
        else
        {
            return 0;
        }
    }
}