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
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.crm.subscriber.model.SubscriberDetail;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for SubscriberDetail. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberDetailLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailLocalService
 * @generated
 */
public class SubscriberDetailLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberDetailLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the subscriber detail to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetail the subscriber detail
     * @return the subscriber detail that was added
     * @throws SystemException
     */
    public static SubscriberDetail addSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        return getService().addSubscriberDetail(subscriberDetail);
    }


    public static SubscriberDetail addSubscriberDetailAsAffiliate(SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        return getService().addSubscriberDetailAsAffiliate(subscriberDetail);
    }


    public static Map<String, com.alepo.se.administrator.utils.Result> compareWithOriginal(SubscriberDetail subscriberDetail)
    {
        return getService().compareWithOriginal(subscriberDetail);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber detail with the primary key. Does not add the subscriber
     * detail to the database.
     *
     * @param userIndex the primary key for the new subscriber detail
     * @return the new subscriber detail
     */
    public static SubscriberDetail createSubscriberDetail(long userIndex)
    {
        return getService().createSubscriberDetail(userIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber detail with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail that was removed
     * @throws PortalException if a subscriber detail with the primary key could not be
     *             found
     */
    public static SubscriberDetail deleteSubscriberDetail(long userIndex) throws PortalException
    {
        return getService().deleteSubscriberDetail(userIndex);
    }


    /**
     * Deletes the subscriber detail from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetail the subscriber detail
     * @return the subscriber detail that was removed
     */
    public static SubscriberDetail deleteSubscriberDetail(SubscriberDetail subscriberDetail)
    {
        return getService().deleteSubscriberDetail(subscriberDetail);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static SubscriberDetail fetchSubscriberDetail(long userIndex)
    {
        return getService().fetchSubscriberDetail(userIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the list of affiliate subscribers.
     *
     * @param affiliateIndex the affiliate index
     * @return List of affiliate Subscriber
     * @throws SystemException the system exception
     */
    public static List<SubscriberDetail> getAffiliateSubscribers(Long affiliateIndex) throws SystemException
    {
        return getService().getAffiliateSubscribers(affiliateIndex);
    }


    public static List<SubscriberDetail> getChlidSubscriberDetails(int parentSubscriberIndex) throws SystemException
    {
        return getService().getChlidSubscriberDetails(parentSubscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the subscriber detail with the primary key.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail
     * @throws PortalException if a subscriber detail with the primary key could not be
     *             found
     */
    public static SubscriberDetail getSubscriberDetail(long userIndex) throws PortalException
    {
        return getService().getSubscriberDetail(userIndex);
    }


    /**
     * Returns a range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of subscriber details
     */
    public static List<SubscriberDetail> getSubscriberDetails(int start, int end)
    {
        return getService().getSubscriberDetails(start, end);
    }


    /**
     * Returns the subscriber details via subscriber id.
     *
     * @param subscriberID the subscriber id
     * @return the subscriber details
     * @throws NoSuchSubscriberException the no such subscriber exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static SubscriberDetail getSubscriberDetails(String subscriberID)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, PortalException, SystemException
    {
        return getService().getSubscriberDetails(subscriberID);
    }


    public static SubscriberDetail getSubscriberDetailsByEmail(String email)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, PortalException, SystemException
    {
        return getService().getSubscriberDetailsByEmail(email);
    }


    /**
     * Returns the subscriber details via mobile number.
     *
     * @param mobile the subscriber id
     * @return the subscriber details
     * @throws NoSuchSubscriberException the no such subscriber exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static SubscriberDetail getSubscriberDetailsByMobile(String mobile)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, PortalException, SystemException
    {
        return getService().getSubscriberDetailsByMobile(mobile);
    }


    /**
     * Returns the number of subscriber details.
     *
     * @return the number of subscriber details
     */
    public static int getSubscriberDetailsCount()
    {
        return getService().getSubscriberDetailsCount();
    }


    public static String getUserAccountType(long subscriberIndex)
    {
        return getService().getUserAccountType(subscriberIndex);
    }


    public static void resetOnExpirationAction(long subscriberIndex) throws PortalException, SystemException
    {
        getService().resetOnExpirationAction(subscriberIndex);
    }


    /**
     * Updates the old subscriber details.
     *
     * @param subscriberDetail
     * @return
     * @throws SystemException
     */
    public static SubscriberDetail rollBackSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        return getService().rollBackSubscriberDetail(subscriberDetail);
    }


    /**
     * Sets the affiliate index. Throws exception if the affiliate name is not valid and
     * if affiliate is not Active.
     *
     * @param subscriberDetail the new affiliate index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public static void setAffiliateIndex(SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().setAffiliateIndex(subscriberDetail);
    }


    /**
     * Sets the new plan index for EOP switch.
     *
     * @param subscriberIndex
     * @param productIndex
     * @throws PortalException
     * @throws SystemException
     */
    public static void setNewPlanIndexForEOP(long subscriberIndex, int productIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().setNewPlanIndexForEOP(subscriberIndex, productIndex);
    }


    /**
     * Updates the subscriber detail in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetail the subscriber detail
     * @return the subscriber detail that was updated
     * @throws SystemException
     */
    public static SubscriberDetail updateSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        return getService().updateSubscriberDetail(subscriberDetail);
    }


    public static SubscriberDetailLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriberDetailLocalService _service;
}