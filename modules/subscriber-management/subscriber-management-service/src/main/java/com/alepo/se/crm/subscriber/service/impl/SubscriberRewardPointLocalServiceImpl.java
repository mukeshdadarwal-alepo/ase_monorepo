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

import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.SubscriberRewardPointLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the subscriber reward point local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberRewardPoint", service = AopService.class)
public class SubscriberRewardPointLocalServiceImpl extends SubscriberRewardPointLocalServiceBaseImpl
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Reward point accrual for subscriber
     * 
     * @param subscriberIndex
     * @param rewardPoint
     * @return
     * @throws SystemException
     */
    public SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint, List<Long> serviceOptionsidx) throws SystemException
    {
        SubscriberRewardPoint subscriberRewardPoint = getExistingSubscriberRewardPoint(subscriberIndex, ContextHelperUtil.getContextDate());
        for (Long sOIdx : serviceOptionsidx)
        {
            SubscriberRewardPointHistory subscriberRewardPointHistory = SubscriberRewardPointHistoryLocalServiceUtil
                    .createSubscriberRewardPointHistory(CounterLocalServiceUtil.increment(SubscriberRewardPointHistory.class.getName()));
            try
            {
                ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(sOIdx);
                subscriberRewardPointHistory.setUserIndex(subscriberIndex);
                subscriberRewardPointHistory.setServiceOptionIndex(sOIdx);
                /* subscriberRewardPointHistory.setPcOfferName(pcOfferName); */
                subscriberRewardPointHistory.setRewardPoints(serviceOptions.getRewardPoint());
                subscriberRewardPointHistory.setOperationCode(ContextHelperUtil.getOpereationCode());
                SubscriberRewardPointHistoryLocalServiceUtil.addSubscriberRewardPointHistory(subscriberRewardPointHistory);
            }
            catch (PortalException e)
            {
                logger_.error("error in SubscriberRewardPointHistory addition " + e.getMessage());
            }
        }
        if (subscriberRewardPoint == null)
        {
            subscriberRewardPoint = createSubscriberRewardPoint(CounterLocalServiceUtil.increment(SubscriberRewardPoint.class.getName()));
            subscriberRewardPoint.setSubscriberIndex(subscriberIndex);
            subscriberRewardPoint.setRewardPoint(rewardPoint);
            subscriberRewardPoint.setEarnedDate(ContextHelperUtil.getContextDate());
            subscriberRewardPoint.setExpiryDate(DateUtil.calculateRewordPointExpireDate(ContextHelperUtil.getContextDate()));
            subscriberRewardPoint.setExpired(false);
            return SubscriberRewardPointLocalServiceUtil.addSubscriberRewardPoint(subscriberRewardPoint);
        }
        else
        {
            long newRewardPoint = subscriberRewardPoint.getRewardPoint() + rewardPoint;
            subscriberRewardPoint.setRewardPoint(newRewardPoint);
            SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(subscriberRewardPoint);
            return null;
        }
    }


    public SubscriberRewardPoint addSubscriberRewardPoint(long subscriberIndex, long rewardPoint) throws SystemException
    {
        SubscriberRewardPoint subscriberRewardPoint = getExistingSubscriberRewardPoint(subscriberIndex, ContextHelperUtil.getContextDate());
        if (subscriberRewardPoint == null)
        {
            subscriberRewardPoint = createSubscriberRewardPoint(CounterLocalServiceUtil.increment(SubscriberRewardPoint.class.getName()));
            subscriberRewardPoint.setSubscriberIndex(subscriberIndex);
            subscriberRewardPoint.setRewardPoint(rewardPoint);
            subscriberRewardPoint.setEarnedDate(ContextHelperUtil.getContextDate());
            subscriberRewardPoint.setExpiryDate(DateUtil.calculateRewordPointExpireDate(ContextHelperUtil.getContextDate()));
            subscriberRewardPoint.setExpired(false);
            return SubscriberRewardPointLocalServiceUtil.addSubscriberRewardPoint(subscriberRewardPoint);
        }
        else
        {
            long newRewardPoint = subscriberRewardPoint.getRewardPoint() + rewardPoint;
            subscriberRewardPoint.setRewardPoint(newRewardPoint);
            SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(subscriberRewardPoint);
            return null;
        }
    }


    private SubscriberRewardPoint getExistingSubscriberRewardPoint(long subscriberIndex, Date contextDate) throws SystemException
    {
        Date expireDate = DateUtil.calculateRewordPointExpireDate(contextDate);
        DynamicQuery queryToFetchRewardPoint = SubscriberRewardPointLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("expiryDate").eq(expireDate))
                .add(PropertyFactoryUtil.forName("expired").eq(false));
        List<SubscriberRewardPoint> rewardPoints = (List) dynamicQuery(queryToFetchRewardPoint);
        if (rewardPoints.size() > 0)
        {
            return rewardPoints.get(0);
        }
        else
        {
            return null;
        }
    }


    /**
     * List active reward Point
     * 
     * @param subscriberIndex
     * @return
     * @throws SystemException
     */
    public List<SubscriberRewardPoint> getActiveRewardPoints(long subscriberIndex) throws SystemException
    {
        return this.subscriberRewardPointPersistence.findBySubscriberActiveRewardPoints(subscriberIndex, new Date(), 0l);
    }


    /**
     * Get all subscriber reward points which are less then passed date
     * 
     * @param currentDate
     * @return
     * @throws SystemException
     */
    public List<SubscriberRewardPoint> getExpireRewardPoint(Date currentDate) throws SystemException
    {
        return this.subscriberRewardPointPersistence.findBySubscriberExpireRewardPoint(currentDate, false);
    }


    /**
     * Function is used to redeem subscriber point
     * 
     * @param subscriberIndex
     * @param rewardPointToReedem
     * @throws SystemException
     */
    public void redeemSubscriberPoint(long subscriberIndex, long rewardPointToReedem) throws SystemException
    {
        List<SubscriberRewardPoint> rewardPoints = getActiveRewardPoints(subscriberIndex);
        if (rewardPoints.size() == 1)
        {
            SubscriberRewardPoint rewardPoint = rewardPoints.get(0);
            rewardPoint.setRewardPoint(rewardPoint.getRewardPoint() - rewardPointToReedem);
            SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(rewardPoint);
        }
        else if (rewardPoints.size() > 1)
        {
            for (int j = 0; j < rewardPoints.size(); j++)
            {
                rewardPointToReedem = rewardPoints.get(j).getRewardPoint() - rewardPointToReedem;
                if (rewardPointToReedem >= 0)
                {
                    SubscriberRewardPoint point = rewardPoints.get(j);
                    point.setRewardPoint(rewardPointToReedem);
                    SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(point);
                    break;
                }
                else if (rewardPointToReedem < 0)
                {
                    SubscriberRewardPoint point = rewardPoints.get(j);
                    point.setRewardPoint(0);
                    SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(point);
                    rewardPointToReedem = Math.abs(rewardPointToReedem);
                }
            }
        }
    }


    /**
     * Mark subscriber reward Point as expired
     * 
     * @param subscriberRewardPoint
     * @throws SystemException
     */
    public void expireSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint) throws SystemException
    {
        subscriberRewardPoint.setExpired(true);
        SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(subscriberRewardPoint);
    }


    /**
     * The total reward point of a subscriber
     * 
     * @param subscriberIndex
     * @return
     * @throws SystemException
     */
    public long getRewardPoint(long subscriberIndex) throws SystemException
    {
        long totalRwardPoint = 0l;
        List<SubscriberRewardPoint> rewardPoints = getActiveRewardPoints(subscriberIndex);
        for (SubscriberRewardPoint rewardPoint : rewardPoints)
        {
            totalRwardPoint = totalRwardPoint + rewardPoint.getRewardPoint();
        }
        return totalRwardPoint;
    }
}