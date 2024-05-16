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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.liferay.portal.kernel.service.UserGroupLocalServiceUtil;


/**
 * The extended model implementation for the TroubleTickets service. Represents a row in
 * the &quot;troubletickets&quot; database table, with each column mapped to a property of
 * this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.tt.model.TroubleTickets</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class TroubleTicketsImpl extends TroubleTicketsBaseImpl
{

    private int oldStatus;


    public TroubleTicketsImpl()
    {
    }


    public void setOldStatus(int oldStatus)
    {
        this.oldStatus = oldStatus;
    }


    public int getOldStatus()
    {
        return oldStatus;
    }


    public String getDepartmentName()
    {
        try
        {
            return UserGroupLocalServiceUtil.getUserGroup(getUserGroupIndex()).getName();
        }
        catch (Exception e)
        {
            return "";
        }
    }


    public String getTicketPriority()
    {
        return ConfUtil.getInstance().getKeyValue("[TTpriority]", String.valueOf(getPriority()), "");
    }


    public String getTicketStatus()
    {
        return ConfUtil.getInstance().getKeyValue("[TTStatus]", String.valueOf(getStatus()), "");
    }


    public String getTicketOldStatus()
    {
        return ConfUtil.getInstance().getKeyValue("[TTStatus]", String.valueOf(getOldStatus()), "");
    }


    public String getCategory()
    {
        try
        {
            return TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(getTtCategoryIndex()).getTtCategoryName();
        }
        catch (Exception e)
        {
            return "";
        }
    }


    public String getSubCategory()
    {
        try
        {
            return TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(getTtSubCategoryIndex()).getTtSubcategoryName();
        }
        catch (Exception e)
        {
            return "";
        }
    }
}