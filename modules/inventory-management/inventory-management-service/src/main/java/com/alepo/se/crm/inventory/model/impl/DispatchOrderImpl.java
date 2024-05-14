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
package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.ArrayList;
import java.util.List;


/**
 * The extended model implementation for the DispatchOrder service. Represents a row in
 * the &quot;DispatchOrder&quot; database table, with each column mapped to a property of
 * this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.model.DispatchOrder</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class DispatchOrderImpl extends DispatchOrderBaseImpl
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final Log logger = LogFactoryUtil.getLog(DispatchOrderImpl.class);


    public DispatchOrderImpl()
    {
    }


    public List<DispatchOrderDetail> getDispatchOrderDetail()
    {
        List<DispatchOrderDetail> dispatchList = new ArrayList<DispatchOrderDetail>();
        try
        {
            dispatchList = DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetails(this.getDispatchOrderIndex());
        }
        catch (SystemException e)
        {
            logger.warn("DispatchOrderDetail with dispatchOrderIndex = " + this.getDispatchOrderIndex() + " doesn't exist.");
        }
        return dispatchList;
    }


    public String getOrderProcessedBy()
    {
        String screenName = "";
        try
        {
            screenName = UserLocalServiceUtil.getUser(this.getSystemUserIndex()).getScreenName();
        }
        catch (PortalException | SystemException e)
        {
            logger.warn("DispatchOrderDetail with dispatchOrderIndex = " + this.getDispatchOrderIndex() + " doesn't exist.");
        }
        return screenName;
    }
}
