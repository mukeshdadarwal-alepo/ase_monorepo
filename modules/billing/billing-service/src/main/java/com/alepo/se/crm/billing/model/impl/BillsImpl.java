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
package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.workflow.utils.AjaxHelper;

import java.text.DecimalFormat;
import java.util.Map;


/**
 * The extended model implementation for the Bills service. Represents a row in the
 * &quot;bills&quot; database table, with each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.billing.model.Bills</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class BillsImpl extends BillsBaseImpl
{

    private Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    private DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    private String currencySymbol = constantsMap.get("CurrencySymbol");


    public String getCreateDateString()
    {
        if (super.getCreateDate() != null)
        {
            return AjaxHelper.formatDate(super.getCreateDate());
        }
        return "";
    }


    public String getTotalString()
    {
        return currencySymbol + " " + df.format(getTotal());
    }
}
