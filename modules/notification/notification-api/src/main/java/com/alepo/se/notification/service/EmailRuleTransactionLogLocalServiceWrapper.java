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
package com.alepo.se.notification.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link EmailRuleTransactionLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleTransactionLogLocalService
 * @generated
 */
public class EmailRuleTransactionLogLocalServiceWrapper
        implements
            EmailRuleTransactionLogLocalService,
            ServiceWrapper<EmailRuleTransactionLogLocalService>
{

    public EmailRuleTransactionLogLocalServiceWrapper(EmailRuleTransactionLogLocalService emailRuleTransactionLogLocalService)
    {
        _emailRuleTransactionLogLocalService = emailRuleTransactionLogLocalService;
    }


    /**
     * Adds the email rule transaction log to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleTransactionLog the email rule transaction log
     * @return the email rule transaction log that was added
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleTransactionLog addEmailRuleTransactionLog(
            com.alepo.se.notification.model.EmailRuleTransactionLog emailRuleTransactionLog)
    {
        return _emailRuleTransactionLogLocalService.addEmailRuleTransactionLog(emailRuleTransactionLog);
    }


    /**
     * Creates a new email rule transaction log with the primary key. Does not add the
     * email rule transaction log to the database.
     *
     * @param emailRuleTransactionLogIndex the primary key for the new email rule
     *            transaction log
     * @return the new email rule transaction log
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleTransactionLog createEmailRuleTransactionLog(long emailRuleTransactionLogIndex)
    {
        return _emailRuleTransactionLogLocalService.createEmailRuleTransactionLog(emailRuleTransactionLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleTransactionLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the email rule transaction log from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleTransactionLog the email rule transaction log
     * @return the email rule transaction log that was removed
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleTransactionLog deleteEmailRuleTransactionLog(
            com.alepo.se.notification.model.EmailRuleTransactionLog emailRuleTransactionLog)
    {
        return _emailRuleTransactionLogLocalService.deleteEmailRuleTransactionLog(emailRuleTransactionLog);
    }


    /**
     * Deletes the email rule transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log that was removed
     * @throws PortalException if a email rule transaction log with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleTransactionLog deleteEmailRuleTransactionLog(long emailRuleTransactionLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleTransactionLogLocalService.deleteEmailRuleTransactionLog(emailRuleTransactionLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleTransactionLogLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _emailRuleTransactionLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _emailRuleTransactionLogLocalService.dynamicQuery();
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
        return _emailRuleTransactionLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleTransactionLogModelImpl</code>.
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
        return _emailRuleTransactionLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleTransactionLogModelImpl</code>.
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
        return _emailRuleTransactionLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _emailRuleTransactionLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _emailRuleTransactionLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.EmailRuleTransactionLog fetchEmailRuleTransactionLog(long emailRuleTransactionLogIndex)
    {
        return _emailRuleTransactionLogLocalService.fetchEmailRuleTransactionLog(emailRuleTransactionLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _emailRuleTransactionLogLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the email rule transaction log with the primary key.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log
     * @throws PortalException if a email rule transaction log with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleTransactionLog getEmailRuleTransactionLog(long emailRuleTransactionLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleTransactionLogLocalService.getEmailRuleTransactionLog(emailRuleTransactionLogIndex);
    }


    /**
     * Returns a range of all the email rule transaction logs.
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @return the range of email rule transaction logs
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.EmailRuleTransactionLog> getEmailRuleTransactionLogs(int start, int end)
    {
        return _emailRuleTransactionLogLocalService.getEmailRuleTransactionLogs(start, end);
    }


    /**
     * Returns the number of email rule transaction logs.
     *
     * @return the number of email rule transaction logs
     */
    @Override
    public int getEmailRuleTransactionLogsCount()
    {
        return _emailRuleTransactionLogLocalService.getEmailRuleTransactionLogsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _emailRuleTransactionLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _emailRuleTransactionLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleTransactionLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the email rule transaction log in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleTransactionLog the email rule transaction log
     * @return the email rule transaction log that was updated
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleTransactionLog updateEmailRuleTransactionLog(
            com.alepo.se.notification.model.EmailRuleTransactionLog emailRuleTransactionLog)
    {
        return _emailRuleTransactionLogLocalService.updateEmailRuleTransactionLog(emailRuleTransactionLog);
    }


    @Override
    public EmailRuleTransactionLogLocalService getWrappedService()
    {
        return _emailRuleTransactionLogLocalService;
    }


    @Override
    public void setWrappedService(EmailRuleTransactionLogLocalService emailRuleTransactionLogLocalService)
    {
        _emailRuleTransactionLogLocalService = emailRuleTransactionLogLocalService;
    }

    private EmailRuleTransactionLogLocalService _emailRuleTransactionLogLocalService;
}