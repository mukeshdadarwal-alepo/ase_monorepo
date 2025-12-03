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
package com.alepo.se.crm.provisioning.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ExternalTransactionLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ExternalTransactionLogLocalService
 * @generated
 */
public class ExternalTransactionLogLocalServiceWrapper
        implements
            ExternalTransactionLogLocalService,
            ServiceWrapper<ExternalTransactionLogLocalService>
{

    public ExternalTransactionLogLocalServiceWrapper(ExternalTransactionLogLocalService externalTransactionLogLocalService)
    {
        _externalTransactionLogLocalService = externalTransactionLogLocalService;
    }


    /**
     * Adds the external transaction log to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExternalTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param externalTransactionLog the external transaction log
     * @return the external transaction log that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ExternalTransactionLog addExternalTransactionLog(
            com.alepo.se.crm.provisioning.model.ExternalTransactionLog externalTransactionLog)
    {
        return _externalTransactionLogLocalService.addExternalTransactionLog(externalTransactionLog);
    }


    /**
     * Creates a new external transaction log with the primary key. Does not add the
     * external transaction log to the database.
     *
     * @param transactionLogIndex the primary key for the new external transaction log
     * @return the new external transaction log
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ExternalTransactionLog createExternalTransactionLog(int transactionLogIndex)
    {
        return _externalTransactionLogLocalService.createExternalTransactionLog(transactionLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _externalTransactionLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the external transaction log from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExternalTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param externalTransactionLog the external transaction log
     * @return the external transaction log that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ExternalTransactionLog deleteExternalTransactionLog(
            com.alepo.se.crm.provisioning.model.ExternalTransactionLog externalTransactionLog)
    {
        return _externalTransactionLogLocalService.deleteExternalTransactionLog(externalTransactionLog);
    }


    /**
     * Deletes the external transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExternalTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log that was removed
     * @throws PortalException if a external transaction log with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ExternalTransactionLog deleteExternalTransactionLog(int transactionLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _externalTransactionLogLocalService.deleteExternalTransactionLog(transactionLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _externalTransactionLogLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _externalTransactionLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _externalTransactionLogLocalService.dynamicQuery();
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
        return _externalTransactionLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ExternalTransactionLogModelImpl</code>.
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
        return _externalTransactionLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ExternalTransactionLogModelImpl</code>.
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
        return _externalTransactionLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _externalTransactionLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _externalTransactionLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ExternalTransactionLog fetchExternalTransactionLog(int transactionLogIndex)
    {
        return _externalTransactionLogLocalService.fetchExternalTransactionLog(transactionLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _externalTransactionLogLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the external transaction log with the primary key.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log
     * @throws PortalException if a external transaction log with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ExternalTransactionLog getExternalTransactionLog(int transactionLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _externalTransactionLogLocalService.getExternalTransactionLog(transactionLogIndex);
    }


    /**
     * Returns a range of all the external transaction logs.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @return the range of external transaction logs
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ExternalTransactionLog> getExternalTransactionLogs(int start, int end)
    {
        return _externalTransactionLogLocalService.getExternalTransactionLogs(start, end);
    }


    /**
     * Returns the number of external transaction logs.
     *
     * @return the number of external transaction logs
     */
    @Override
    public int getExternalTransactionLogsCount()
    {
        return _externalTransactionLogLocalService.getExternalTransactionLogsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _externalTransactionLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _externalTransactionLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _externalTransactionLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the external transaction log in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExternalTransactionLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param externalTransactionLog the external transaction log
     * @return the external transaction log that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ExternalTransactionLog updateExternalTransactionLog(
            com.alepo.se.crm.provisioning.model.ExternalTransactionLog externalTransactionLog)
    {
        return _externalTransactionLogLocalService.updateExternalTransactionLog(externalTransactionLog);
    }


    @Override
    public ExternalTransactionLogLocalService getWrappedService()
    {
        return _externalTransactionLogLocalService;
    }


    @Override
    public void setWrappedService(ExternalTransactionLogLocalService externalTransactionLogLocalService)
    {
        _externalTransactionLogLocalService = externalTransactionLogLocalService;
    }

    private ExternalTransactionLogLocalService _externalTransactionLogLocalService;
}