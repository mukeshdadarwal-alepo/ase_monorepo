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

package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.workflow.utils.AjaxHelper;

import java.text.DecimalFormat;
import java.util.Map;

/**
 * The extended model implementation for the Payments service. Represents a row in the &quot;payments&quot; database table, with each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.model.Payments</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class PaymentsImpl extends PaymentsBaseImpl {

    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected String currencySymbol = constantsMap.get("CurrencySymbol");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));


    public String getCreateDateString()
    {
        if (getCreateDate() != null)
        {
            return AjaxHelper.formatDate(getCreateDate());
        }
        return "";
    }


    public String getAmountString()
    {
        return currencySymbol + " " + df.format(super.getAmount());
    }
}