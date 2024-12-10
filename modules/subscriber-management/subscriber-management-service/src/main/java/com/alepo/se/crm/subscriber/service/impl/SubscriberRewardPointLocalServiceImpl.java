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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing subscriber reward points. This
 * class handles the business logic for adding, retrieving, expiring, and redeeming reward
 * points associated with subscribers. It works in conjunction with the data access layer
 * to interact with the underlying database.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberRewardPoint", service = AopService.class)
public class SubscriberRewardPointLocalServiceImpl extends SubscriberRewardPointLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil</
     * code>.
     */

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Adds reward points to a subscriber's account with associated service options. This
     * method creates a new SubscriberRewardPoint entry with the provided points, links it
     * to the given subscriber index, and associates it with the specified service
     * options.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param rewardPoint The number of reward points to add.
     * @param serviceOptionsidx A list of service option identifiers that the reward
     *            points are associated with.
     * @return The newly created SubscriberRewardPoint object.
     * @throws SystemException If there is an issue creating the record in the data
     *             source.
     *
     * @AIGeneratedComment.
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


    /**
     * Adds reward points to a subscriber's account. This method creates a new
     * SubscriberRewardPoint entry with the provided points and associates it with the
     * given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param rewardPoint The number of reward points to add to the subscriber's account.
     * @return The newly created SubscriberRewardPoint object.
     * @throws SystemException If there is an issue creating the record in the data
     *             source.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Fetches an existing SubscriberRewardPoint based on the subscriber index and context
     * date. This private method is used internally to retrieve a specific reward point
     * entry that matches the given criteria, typically for update operations.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param contextDate The date that is relevant to the reward point entry.
     * @return The SubscriberRewardPoint object if found, otherwise null.
     * @throws SystemException If there is an issue accessing the data source.
     *
     * @AIGeneratedComment.
     */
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
     * Retrieves a list of active reward points for a given subscriber. This method
     * fetches all reward points that are currently active and not expired for the
     * subscriber.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return A list of active SubscriberRewardPoint objects for the subscriber.
     * @throws SystemException If there is an issue accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriberRewardPoint> getActiveRewardPoints(long subscriberIndex) throws SystemException
    {
        return this.subscriberRewardPointPersistence.findBySubscriberActiveRewardPoints(subscriberIndex, new Date(), 0l,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of SubscriberRewardPoint entries that are set to expire on the
     * given date. This method is used to identify all reward points that need to be
     * expired from the system.
     *
     * @param currentDate The date to check for expiring reward points.
     * @return A list of SubscriberRewardPoint objects that are due to expire on the
     *         specified date.
     * @throws SystemException If there is an issue accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriberRewardPoint> getExpireRewardPoint(Date currentDate) throws SystemException
    {
        return this.subscriberRewardPointPersistence.findBySubscriberExpireRewardPoint(currentDate, false, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Redeems a specified number of reward points for a subscriber. This method deducts
     * the given number of reward points from the subscriber's total points, provided that
     * the subscriber has enough points to redeem.
     *
     * @param subscriberIndex The unique identifier for the subscriber whose points are to
     *            be redeemed.
     * @param rewardPointToReedem The number of reward points to redeem.
     * @throws SystemException If there is an issue with the redemption process or data
     *             access.
     *
     * @AIGeneratedComment.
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
     * Expires a specific SubscriberRewardPoint entry. This method marks the reward points
     * as expired in the system, effectively removing their availability for redemption by
     * the subscriber.
     *
     * @param subscriberRewardPoint The SubscriberRewardPoint object to be expired.
     * @throws SystemException If there is an issue updating the record in the data
     *             source.
     *
     * @AIGeneratedComment.
     */
    public void expireSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint) throws SystemException
    {
        subscriberRewardPoint.setExpired(true);
        SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(subscriberRewardPoint);
    }


    /**
     * Retrieves the total reward points for a given subscriber index. This method queries
     * the database to find the sum of all active reward points associated with the
     * subscriber.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return The total reward points associated with the subscriber index.
     * @throws SystemException If there is an issue accessing the data source.
     *
     * @AIGeneratedComment.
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
