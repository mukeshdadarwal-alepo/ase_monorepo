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
 * Provides a wrapper for {@link EmailRuleLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleLogLocalService
 * @generated
 */
public class EmailRuleLogLocalServiceWrapper implements EmailRuleLogLocalService, ServiceWrapper<EmailRuleLogLocalService>
{

    public EmailRuleLogLocalServiceWrapper(EmailRuleLogLocalService emailRuleLogLocalService)
    {
        _emailRuleLogLocalService = emailRuleLogLocalService;
    }


    /**
     * Adds the email rule log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleLog the email rule log
     * @return the email rule log that was added
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleLog addEmailRuleLog(com.alepo.se.notification.model.EmailRuleLog emailRuleLog)
    {
        return _emailRuleLogLocalService.addEmailRuleLog(emailRuleLog);
    }


    /**
     * Creates a new email rule log with the primary key. Does not add the email rule log
     * to the database.
     *
     * @param emailRuleLogIndex the primary key for the new email rule log
     * @return the new email rule log
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleLog createEmailRuleLog(long emailRuleLogIndex)
    {
        return _emailRuleLogLocalService.createEmailRuleLog(emailRuleLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the email rule log from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleLog the email rule log
     * @return the email rule log that was removed
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleLog deleteEmailRuleLog(com.alepo.se.notification.model.EmailRuleLog emailRuleLog)
    {
        return _emailRuleLogLocalService.deleteEmailRuleLog(emailRuleLog);
    }


    /**
     * Deletes the email rule log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log that was removed
     * @throws PortalException if a email rule log with the primary key could not be found
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleLog deleteEmailRuleLog(long emailRuleLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLogLocalService.deleteEmailRuleLog(emailRuleLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLogLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _emailRuleLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _emailRuleLogLocalService.dynamicQuery();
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
        return _emailRuleLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleLogModelImpl</code>.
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
        return _emailRuleLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleLogModelImpl</code>.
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
        return _emailRuleLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _emailRuleLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _emailRuleLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.EmailRuleLog fetchEmailRuleLog(long emailRuleLogIndex)
    {
        return _emailRuleLogLocalService.fetchEmailRuleLog(emailRuleLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _emailRuleLogLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the email rule log with the primary key.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log
     * @throws PortalException if a email rule log with the primary key could not be found
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleLog getEmailRuleLog(long emailRuleLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLogLocalService.getEmailRuleLog(emailRuleLogIndex);
    }


    /**
     * Returns a range of all the email rule logs.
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @return the range of email rule logs
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.EmailRuleLog> getEmailRuleLogs(int start, int end)
    {
        return _emailRuleLogLocalService.getEmailRuleLogs(start, end);
    }


    /**
     * Returns the number of email rule logs.
     *
     * @return the number of email rule logs
     */
    @Override
    public int getEmailRuleLogsCount()
    {
        return _emailRuleLogLocalService.getEmailRuleLogsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _emailRuleLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _emailRuleLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the email rule log in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRuleLog the email rule log
     * @return the email rule log that was updated
     */
    @Override
    public com.alepo.se.notification.model.EmailRuleLog updateEmailRuleLog(com.alepo.se.notification.model.EmailRuleLog emailRuleLog)
    {
        return _emailRuleLogLocalService.updateEmailRuleLog(emailRuleLog);
    }


    @Override
    public EmailRuleLogLocalService getWrappedService()
    {
        return _emailRuleLogLocalService;
    }


    @Override
    public void setWrappedService(EmailRuleLogLocalService emailRuleLogLocalService)
    {
        _emailRuleLogLocalService = emailRuleLogLocalService;
    }

    private EmailRuleLogLocalService _emailRuleLogLocalService;
}