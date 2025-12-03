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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SubscriberDetailLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailLocalService
 * @generated
 */
public class SubscriberDetailLocalServiceWrapper implements ServiceWrapper<SubscriberDetailLocalService>, SubscriberDetailLocalService
{

    public SubscriberDetailLocalServiceWrapper(SubscriberDetailLocalService subscriberDetailLocalService)
    {
        _subscriberDetailLocalService = subscriberDetailLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail addSubscriberDetail(com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.addSubscriberDetail(subscriberDetail);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail addSubscriberDetailAsAffiliate(
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.addSubscriberDetailAsAffiliate(subscriberDetail);
    }


    @Override
    public java.util.Map<String, com.alepo.se.administrator.utils.Result> compareWithOriginal(
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
    {
        return _subscriberDetailLocalService.compareWithOriginal(subscriberDetail);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber detail with the primary key. Does not add the subscriber
     * detail to the database.
     *
     * @param userIndex the primary key for the new subscriber detail
     * @return the new subscriber detail
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail createSubscriberDetail(long userIndex)
    {
        return _subscriberDetailLocalService.createSubscriberDetail(userIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail deleteSubscriberDetail(long userIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailLocalService.deleteSubscriberDetail(userIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail deleteSubscriberDetail(
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
    {
        return _subscriberDetailLocalService.deleteSubscriberDetail(subscriberDetail);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberDetailLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberDetailLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _subscriberDetailLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _subscriberDetailLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _subscriberDetailLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _subscriberDetailLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _subscriberDetailLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail fetchSubscriberDetail(long userIndex)
    {
        return _subscriberDetailLocalService.fetchSubscriberDetail(userIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberDetailLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the list of affiliate subscribers.
     *
     * @param affiliateIndex the affiliate index
     * @return List of affiliate Subscriber
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberDetail> getAffiliateSubscribers(Long affiliateIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.getAffiliateSubscribers(affiliateIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberDetail> getChlidSubscriberDetails(int parentSubscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.getChlidSubscriberDetails(parentSubscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberDetailLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberDetailLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the subscriber detail with the primary key.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail
     * @throws PortalException if a subscriber detail with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail getSubscriberDetail(long userIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailLocalService.getSubscriberDetail(userIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberDetail> getSubscriberDetails(int start, int end)
    {
        return _subscriberDetailLocalService.getSubscriberDetails(start, end);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail getSubscriberDetails(String subscriberID)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.getSubscriberDetails(subscriberID);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail getSubscriberDetailsByEmail(String email)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.getSubscriberDetailsByEmail(email);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail getSubscriberDetailsByMobile(String mobile)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.getSubscriberDetailsByMobile(mobile);
    }


    /**
     * Returns the number of subscriber details.
     *
     * @return the number of subscriber details
     */
    @Override
    public int getSubscriberDetailsCount()
    {
        return _subscriberDetailLocalService.getSubscriberDetailsCount();
    }


    @Override
    public String getUserAccountType(long subscriberIndex)
    {
        return _subscriberDetailLocalService.getUserAccountType(subscriberIndex);
    }


    @Override
    public void resetOnExpirationAction(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberDetailLocalService.resetOnExpirationAction(subscriberIndex);
    }


    /**
     * Updates the old subscriber details.
     *
     * @param subscriberDetail
     * @return
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail rollBackSubscriberDetail(
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.rollBackSubscriberDetail(subscriberDetail);
    }


    /**
     * Sets the affiliate index. Throws exception if the affiliate name is not valid and
     * if affiliate is not Active.
     *
     * @param subscriberDetail the new affiliate index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    @Override
    public void setAffiliateIndex(com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberDetailLocalService.setAffiliateIndex(subscriberDetail);
    }


    /**
     * Sets the new plan index for EOP switch.
     *
     * @param subscriberIndex
     * @param productIndex
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public void setNewPlanIndexForEOP(long subscriberIndex, int productIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberDetailLocalService.setNewPlanIndexForEOP(subscriberIndex, productIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberDetail updateSubscriberDetail(
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberDetailLocalService.updateSubscriberDetail(subscriberDetail);
    }


    @Override
    public SubscriberDetailLocalService getWrappedService()
    {
        return _subscriberDetailLocalService;
    }


    @Override
    public void setWrappedService(SubscriberDetailLocalService subscriberDetailLocalService)
    {
        _subscriberDetailLocalService = subscriberDetailLocalService;
    }

    private SubscriberDetailLocalService _subscriberDetailLocalService;
}