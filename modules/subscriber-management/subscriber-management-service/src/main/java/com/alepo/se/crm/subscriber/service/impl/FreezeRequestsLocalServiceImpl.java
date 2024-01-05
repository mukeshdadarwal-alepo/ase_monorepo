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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.FreezeRequestsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the freeze requests local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.FreezeRequestsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeRequestsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.FreezeRequests", service = AopService.class)
public class FreezeRequestsLocalServiceImpl extends FreezeRequestsLocalServiceBaseImpl
{

    public List<FreezeRequests> getSubscriberCurrentYearPendingFreezeRequests(Long subscriberIndex) throws SystemException
    {
        return getSubscriberCurrentYearRequests(subscriberIndex, 0);
    }


    public List<FreezeRequests> getSubscriberCurrentYearActiveFreezeRequests(Long subscriberIndex) throws SystemException
    {
        return getSubscriberCurrentYearRequests(subscriberIndex, 1);
    }


    public List<FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex) throws SystemException
    {
        DynamicQuery queryForSubscriberRequest = FreezeRequestsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("status").eq(2))
                .addOrder(OrderFactoryUtil.desc("unFreezeRequestDate"));
        List requestList = FreezeRequestsLocalServiceUtil.dynamicQuery(queryForSubscriberRequest);
        return (List<FreezeRequests>) requestList;
    }


    public List<FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex, int maxLimit) throws SystemException
    {
        DynamicQuery queryForSubscriberRequest = FreezeRequestsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("status").eq(2))
                .addOrder(OrderFactoryUtil.desc("unFreezeRequestDate"));
        if (maxLimit > 0)
        {
            queryForSubscriberRequest.setLimit(0, maxLimit);
        }
        List requestList = FreezeRequestsLocalServiceUtil.dynamicQuery(queryForSubscriberRequest);
        return (List<FreezeRequests>) requestList;
    }


    private List<FreezeRequests> getSubscriberCurrentYearRequests(Long subscriberIndex, int status) throws SystemException
    {
        DynamicQuery queryForSubscriberRequest = FreezeRequestsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("status").eq(status));
        List requestList = FreezeRequestsLocalServiceUtil.dynamicQuery(queryForSubscriberRequest);
        return (List<FreezeRequests>) requestList;
    }


    public FreezeRequests updateFreezeRequestStatus(long freezeRequestIndex, long responseCode, String responseMessage)
            throws SystemException, PortalException
    {
        FreezeRequests freezeRequestsDB = FreezeRequestsLocalServiceUtil.getFreezeRequests(freezeRequestIndex);
        freezeRequestsDB.setResponseCode(String.valueOf(responseCode));
        freezeRequestsDB.setResponseMessage(responseMessage);
        return FreezeRequestsLocalServiceUtil.updateFreezeRequests(freezeRequestsDB);
    }
}