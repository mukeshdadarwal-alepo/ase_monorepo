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
 * Provides a wrapper for {@link SubscriberOTPLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberOTPLogLocalService
 * @generated
 */
public class SubscriberOTPLogLocalServiceWrapper implements ServiceWrapper<SubscriberOTPLogLocalService>, SubscriberOTPLogLocalService
{

    public SubscriberOTPLogLocalServiceWrapper(SubscriberOTPLogLocalService subscriberOTPLogLocalService)
    {
        _subscriberOTPLogLocalService = subscriberOTPLogLocalService;
    }


    /**
     * Adds the subscriber otp log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberOTPLog the subscriber otp log
     * @return the subscriber otp log that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog addSubscriberOTPLog(com.alepo.se.crm.subscriber.model.SubscriberOTPLog subscriberOTPLog)
    {
        return _subscriberOTPLogLocalService.addSubscriberOTPLog(subscriberOTPLog);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberOTPLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber otp log with the primary key. Does not add the subscriber
     * otp log to the database.
     *
     * @param logIndex the primary key for the new subscriber otp log
     * @return the new subscriber otp log
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog createSubscriberOTPLog(long logIndex)
    {
        return _subscriberOTPLogLocalService.createSubscriberOTPLog(logIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberOTPLogLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber otp log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log that was removed
     * @throws PortalException if a subscriber otp log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog deleteSubscriberOTPLog(long logIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberOTPLogLocalService.deleteSubscriberOTPLog(logIndex);
    }


    /**
     * Deletes the subscriber otp log from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberOTPLog the subscriber otp log
     * @return the subscriber otp log that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog deleteSubscriberOTPLog(
            com.alepo.se.crm.subscriber.model.SubscriberOTPLog subscriberOTPLog)
    {
        return _subscriberOTPLogLocalService.deleteSubscriberOTPLog(subscriberOTPLog);
    }


    /**
     * Deletes the OTP log for a subscriber based on the provided email or mobile number.
     * This method is used to remove OTP entries from the database once they are no longer
     * needed, for instance, after the user has successfully verified their identity.
     *
     * @param emailOrMobile The email or mobile number associated with the OTP log to be
     *            deleted. @AIGeneratedComment.
     */
    @Override
    public void deleteSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        _subscriberOTPLogLocalService.deleteSubscriberOTPLogByEmailOrMobile(emailOrMobile);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberOTPLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberOTPLogLocalService.dynamicQuery();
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
        return _subscriberOTPLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogModelImpl</code>.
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
        return _subscriberOTPLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogModelImpl</code>.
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
        return _subscriberOTPLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberOTPLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberOTPLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog fetchSubscriberOTPLog(long logIndex)
    {
        return _subscriberOTPLogLocalService.fetchSubscriberOTPLog(logIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberOTPLogLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberOTPLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberOTPLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberOTPLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the subscriber otp log with the primary key.
     *
     * @param logIndex the primary key of the subscriber otp log
     * @return the subscriber otp log
     * @throws PortalException if a subscriber otp log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog getSubscriberOTPLog(long logIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberOTPLogLocalService.getSubscriberOTPLog(logIndex);
    }


    /**
     * Retrieves the OTP log for a subscriber using the given email or mobile number. This
     * method is typically used to fetch the OTP details for verification purposes,
     * ensuring that the user attempting to verify has the correct code.
     *
     * @param emailOrMobile The email or mobile number associated with the OTP log to
     *            retrieve.
     * @return The SubscriberOTPLog object containing the OTP details, or null if no log
     *         is found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog getSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        return _subscriberOTPLogLocalService.getSubscriberOTPLogByEmailOrMobile(emailOrMobile);
    }


    /**
     * Returns a range of all the subscriber otp logs.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberOTPLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber otp logs
     * @param end the upper bound of the range of subscriber otp logs (not inclusive)
     * @return the range of subscriber otp logs
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberOTPLog> getSubscriberOTPLogs(int start, int end)
    {
        return _subscriberOTPLogLocalService.getSubscriberOTPLogs(start, end);
    }


    /**
     * Returns the number of subscriber otp logs.
     *
     * @return the number of subscriber otp logs
     */
    @Override
    public int getSubscriberOTPLogsCount()
    {
        return _subscriberOTPLogLocalService.getSubscriberOTPLogsCount();
    }


    /**
     * Updates the subscriber otp log in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberOTPLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberOTPLog the subscriber otp log
     * @return the subscriber otp log that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberOTPLog updateSubscriberOTPLog(
            com.alepo.se.crm.subscriber.model.SubscriberOTPLog subscriberOTPLog)
    {
        return _subscriberOTPLogLocalService.updateSubscriberOTPLog(subscriberOTPLog);
    }


    @Override
    public SubscriberOTPLogLocalService getWrappedService()
    {
        return _subscriberOTPLogLocalService;
    }


    @Override
    public void setWrappedService(SubscriberOTPLogLocalService subscriberOTPLogLocalService)
    {
        _subscriberOTPLogLocalService = subscriberOTPLogLocalService;
    }

    private SubscriberOTPLogLocalService _subscriberOTPLogLocalService;
}