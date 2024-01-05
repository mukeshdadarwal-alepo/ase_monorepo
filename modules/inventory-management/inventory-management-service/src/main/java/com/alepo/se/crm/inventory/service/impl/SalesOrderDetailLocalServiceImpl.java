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
package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException;
import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.SalesOrderDetailLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the sales order detail local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.service.SalesOrderDetailLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderDetailLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.SalesOrderDetail", service = AopService.class)
public class SalesOrderDetailLocalServiceImpl extends SalesOrderDetailLocalServiceBaseImpl
{

    public List<SalesOrderDetail> getUnDispatchedOrderDetailForSystemUser(Long affiliateIndex, Long systemUserIndex)
    {
        try
        {
            SalesOrder salesOrder = SalesOrderLocalServiceUtil.getUnDispatchedOrderByAffiliateAndSystemUser(affiliateIndex, systemUserIndex);
            return salesOrderDetailPersistence.findBySalesOrderIndex(salesOrder.getSalesOrderIndex());
        }
        catch (NoSuchSalesOrderException | SystemException e)
        {
            return new ArrayList<SalesOrderDetail>();
        }
    }


    public List<SalesOrderDetail> getSalesOrderDetailBySalesOrderIndex(Long salesOrderIndex)
    {
        try
        {
            return salesOrderDetailPersistence.findBySalesOrderIndex(salesOrderIndex);
        }
        catch (SystemException e)
        {
            return new ArrayList<SalesOrderDetail>();
        }
    }


    public SalesOrderDetail getSalesOrderDetailBySalesOrderIndexAndSerialNumber(Long salesOrderIndex, String serialNumber)
    {
        try
        {
            return salesOrderDetailPersistence.findBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber);
        }
        catch (SystemException | NoSuchSalesOrderDetailException e)
        {
            return null;
        }
    }
}