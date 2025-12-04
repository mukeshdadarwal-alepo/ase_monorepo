/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.workflow.utils.AjaxHelper;

import java.util.Date;

/**
 * The extended model implementation for the DiscountPolicies service. Represents a row in
 * the &quot;discountpolicies&quot; database table, with each column mapped to a property
 * of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.model.DiscountPolicies</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class DiscountPoliciesImpl extends DiscountPoliciesBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a discount policies
     * model instance should use the {@link com.alepo.se.crm.pc.model.DiscountPolicies}
     * interface instead.
     */
    public DiscountPoliciesImpl()
    {
    }
    
    @Override
    public Date getStartDate() {
    	return AjaxHelper.getTenantDateTimeAsDate(super.getStartDate());
    }
    
    @Override
    public Date getEndDate() {
    	return AjaxHelper.getTenantDateTimeAsDate(super.getEndDate());
    }
}