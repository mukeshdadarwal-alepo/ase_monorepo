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
 * Provides a wrapper for {@link ProvisioningRetryLogsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningRetryLogsLocalService
 * @generated
 */
public class ProvisioningRetryLogsLocalServiceWrapper implements ProvisioningRetryLogsLocalService, ServiceWrapper<ProvisioningRetryLogsLocalService>
{

    public ProvisioningRetryLogsLocalServiceWrapper(ProvisioningRetryLogsLocalService provisioningRetryLogsLocalService)
    {
        _provisioningRetryLogsLocalService = provisioningRetryLogsLocalService;
    }


    /**
     * Adds the provisioning retry logs to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningRetryLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningRetryLogs the provisioning retry logs
     * @return the provisioning retry logs that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs addProvisioningRetryLogs(
            com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs provisioningRetryLogs)
    {
        return _provisioningRetryLogsLocalService.addProvisioningRetryLogs(provisioningRetryLogs);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningRetryLogsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning retry logs with the primary key. Does not add the
     * provisioning retry logs to the database.
     *
     * @param provisioningRetryLogIndex the primary key for the new provisioning retry
     *            logs
     * @return the new provisioning retry logs
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs createProvisioningRetryLogs(long provisioningRetryLogIndex)
    {
        return _provisioningRetryLogsLocalService.createProvisioningRetryLogs(provisioningRetryLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningRetryLogsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning retry logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningRetryLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs that was removed
     * @throws PortalException if a provisioning retry logs with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs deleteProvisioningRetryLogs(long provisioningRetryLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningRetryLogsLocalService.deleteProvisioningRetryLogs(provisioningRetryLogIndex);
    }


    /**
     * Deletes the provisioning retry logs from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningRetryLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningRetryLogs the provisioning retry logs
     * @return the provisioning retry logs that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs deleteProvisioningRetryLogs(
            com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs provisioningRetryLogs)
    {
        return _provisioningRetryLogsLocalService.deleteProvisioningRetryLogs(provisioningRetryLogs);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _provisioningRetryLogsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _provisioningRetryLogsLocalService.dynamicQuery();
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
        return _provisioningRetryLogsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningRetryLogsModelImpl</code>.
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
        return _provisioningRetryLogsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningRetryLogsModelImpl</code>.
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
        return _provisioningRetryLogsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _provisioningRetryLogsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _provisioningRetryLogsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs fetchProvisioningRetryLogs(long provisioningRetryLogIndex)
    {
        return _provisioningRetryLogsLocalService.fetchProvisioningRetryLogs(provisioningRetryLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _provisioningRetryLogsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _provisioningRetryLogsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _provisioningRetryLogsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningRetryLogsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the provisioning retry logs with the primary key.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs
     * @throws PortalException if a provisioning retry logs with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs getProvisioningRetryLogs(long provisioningRetryLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningRetryLogsLocalService.getProvisioningRetryLogs(provisioningRetryLogIndex);
    }


    /**
     * Returns a range of all the provisioning retry logses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @return the range of provisioning retry logses
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs> getProvisioningRetryLogses(int start, int end)
    {
        return _provisioningRetryLogsLocalService.getProvisioningRetryLogses(start, end);
    }


    /**
     * Returns the number of provisioning retry logses.
     *
     * @return the number of provisioning retry logses
     */
    @Override
    public int getProvisioningRetryLogsesCount()
    {
        return _provisioningRetryLogsLocalService.getProvisioningRetryLogsesCount();
    }


    /**
     * Updates the provisioning retry logs in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningRetryLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningRetryLogs the provisioning retry logs
     * @return the provisioning retry logs that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs updateProvisioningRetryLogs(
            com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs provisioningRetryLogs)
    {
        return _provisioningRetryLogsLocalService.updateProvisioningRetryLogs(provisioningRetryLogs);
    }


    @Override
    public ProvisioningRetryLogsLocalService getWrappedService()
    {
        return _provisioningRetryLogsLocalService;
    }


    @Override
    public void setWrappedService(ProvisioningRetryLogsLocalService provisioningRetryLogsLocalService)
    {
        _provisioningRetryLogsLocalService = provisioningRetryLogsLocalService;
    }

    private ProvisioningRetryLogsLocalService _provisioningRetryLogsLocalService;
}