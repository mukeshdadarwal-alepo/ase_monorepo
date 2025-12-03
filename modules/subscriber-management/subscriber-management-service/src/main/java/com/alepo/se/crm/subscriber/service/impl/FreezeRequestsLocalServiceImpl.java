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
 * Provides the implementation for local service methods that manage freeze requests. This
 * class handles business logic associated with creating, updating, and retrieving freeze
 * requests for subscribers within the system. It extends the base service implementation
 * to provide concrete functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.FreezeRequests", service = AopService.class)
public class FreezeRequestsLocalServiceImpl extends FreezeRequestsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.FreezeRequestsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of pending freeze requests for a subscriber made within the
     * current year. This method is essential for identifying requests that have been
     * initiated but not yet processed, allowing for follow-up actions to be taken.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @return A list of pending FreezeRequests objects from the current year.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<FreezeRequests> getSubscriberCurrentYearPendingFreezeRequests(Long subscriberIndex) throws SystemException
    {
        return getSubscriberCurrentYearRequests(subscriberIndex, 0);
    }


    /**
     * Obtains a list of active freeze requests for a subscriber that were initiated in
     * the current year. This method is used to track and manage ongoing freeze requests
     * that have not yet been resolved or closed.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @return A list of active FreezeRequests objects from the current year.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<FreezeRequests> getSubscriberCurrentYearActiveFreezeRequests(Long subscriberIndex) throws SystemException
    {
        return getSubscriberCurrentYearRequests(subscriberIndex, 1);
    }


    /**
     * Retrieves all unfreeze requests made by a subscriber in the current year. This
     * method does not impose any limit on the number of requests returned and is used
     * when all current year unfreeze requests need to be considered.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @return A list of all FreezeRequests objects made in the current year.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex) throws SystemException
    {
        DynamicQuery queryForSubscriberRequest = FreezeRequestsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("status").eq(2))
                .addOrder(OrderFactoryUtil.desc("unFreezeRequestDate"));
        List requestList = FreezeRequestsLocalServiceUtil.dynamicQuery(queryForSubscriberRequest);
        return (List<FreezeRequests>) requestList;
    }


    /**
     * Fetches a list of unfreeze requests for a subscriber made within the current year,
     * limited to a specified maximum count. This method is used to ensure that the number
     * of unfreeze requests does not exceed a predefined threshold.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @param maxLimit The maximum number of unfreeze requests to retrieve.
     * @return A list of FreezeRequests objects up to the specified maxLimit.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a list of freeze requests for a subscriber that were created in the
     * current year and have a specific status. This private method is used internally to
     * filter requests based on status criteria.
     *
     * @param subscriberIndex The index of the subscriber for whom the requests are being
     *            retrieved.
     * @param status The status of the freeze requests to filter by.
     * @return A list of FreezeRequests objects matching the specified criteria.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    private List<FreezeRequests> getSubscriberCurrentYearRequests(Long subscriberIndex, int status) throws SystemException
    {
        DynamicQuery queryForSubscriberRequest = FreezeRequestsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("status").eq(status));
        List requestList = FreezeRequestsLocalServiceUtil.dynamicQuery(queryForSubscriberRequest);
        return (List<FreezeRequests>) requestList;
    }


    /**
     * Updates the status of a specific freeze request based on the provided response code
     * and message. This method is typically called after receiving a response from an
     * external service or process that determines the outcome of the freeze request.
     *
     * @param freezeRequestIndex The unique identifier of the freeze request to be
     *            updated.
     * @param responseCode The code indicating the result of the freeze request
     *            processing.
     * @param responseMessage A human-readable message providing additional information
     *            about the response.
     * @return The updated FreezeRequests object reflecting the new status.
     *
     * @AIGeneratedComment.
     */
    public FreezeRequests updateFreezeRequestStatus(long freezeRequestIndex, long responseCode, String responseMessage)
            throws SystemException, PortalException
    {
        FreezeRequests freezeRequestsDB = FreezeRequestsLocalServiceUtil.getFreezeRequests(freezeRequestIndex);
        freezeRequestsDB.setResponseCode(String.valueOf(responseCode));
        freezeRequestsDB.setResponseMessage(responseMessage);
        return FreezeRequestsLocalServiceUtil.updateFreezeRequests(freezeRequestsDB);
    }


    /**
     * Reverts the effects of a previously executed freeze request.
     *
     * @param freezeRequests The freeze request object to be rolled back.
     * @return The updated freeze request object reflecting the rollback.
     *
     * @AIGeneratedComment.
     */
    public FreezeRequests rollBackFreezeRequests(FreezeRequests freezeRequests)
    {
        return super.updateFreezeRequests(freezeRequests);
    }
}
