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
 * Provides a wrapper for {@link ProvisioningLogsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningLogsLocalService
 * @generated
 */
public class ProvisioningLogsLocalServiceWrapper implements ProvisioningLogsLocalService, ServiceWrapper<ProvisioningLogsLocalService>
{

    public ProvisioningLogsLocalServiceWrapper(ProvisioningLogsLocalService provisioningLogsLocalService)
    {
        _provisioningLogsLocalService = provisioningLogsLocalService;
    }


    /**
     * Adds the provisioning logs to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningLogs the provisioning logs
     * @return the provisioning logs that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs addProvisioningLogs(
            com.alepo.se.crm.provisioning.model.ProvisioningLogs provisioningLogs)
    {
        return _provisioningLogsLocalService.addProvisioningLogs(provisioningLogs);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningLogsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning logs with the primary key. Does not add the provisioning
     * logs to the database.
     *
     * @param provisioningLogIndex the primary key for the new provisioning logs
     * @return the new provisioning logs
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs createProvisioningLogs(long provisioningLogIndex)
    {
        return _provisioningLogsLocalService.createProvisioningLogs(provisioningLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningLogsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs that was removed
     * @throws PortalException if a provisioning logs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs deleteProvisioningLogs(long provisioningLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningLogsLocalService.deleteProvisioningLogs(provisioningLogIndex);
    }


    /**
     * Deletes the provisioning logs identified by provisioningLogIndex and
     * dateOfProvisioning. This method is used to purge logs that are older or no longer
     * relevant to current system state.
     *
     * @param provisioningLogIndex The index of the provisioning log to delete.
     * @param dateOfProvisioning The date of the provisioning log to use for identifying
     *            the log to delete.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws PortalException If there is an issue specific to the portal during the
     *             deletion process. @AIGeneratedComment.
     */
    @Override
    public void deleteProvisioningLogs(long provisioningLogIndex, long dateOfProvisioning)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _provisioningLogsLocalService.deleteProvisioningLogs(provisioningLogIndex, dateOfProvisioning);
    }


    /**
     * Deletes the provisioning logs from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningLogs the provisioning logs
     * @return the provisioning logs that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs deleteProvisioningLogs(
            com.alepo.se.crm.provisioning.model.ProvisioningLogs provisioningLogs)
    {
        return _provisioningLogsLocalService.deleteProvisioningLogs(provisioningLogs);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _provisioningLogsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _provisioningLogsLocalService.dynamicQuery();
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
        return _provisioningLogsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsModelImpl</code>.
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
        return _provisioningLogsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsModelImpl</code>.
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
        return _provisioningLogsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _provisioningLogsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _provisioningLogsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs fetchProvisioningLogs(long provisioningLogIndex)
    {
        return _provisioningLogsLocalService.fetchProvisioningLogs(provisioningLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _provisioningLogsLocalService.getActionableDynamicQuery();
    }


    /**
     * Obtains a provisioning log entry using the unique provisioningTransactionId. This
     * method is essential for operations that require referencing a specific provisioning
     * action.
     *
     * @param provisioningTransactionId The unique identifier for the provisioning
     *            transaction.
     * @return The ProvisioningLogs object associated with the given transaction ID, or
     *         throws an exception if not found.
     * @throws NoSuchProvisioningLogsException If the provisioning log with the specified
     *             ID does not exist.
     * @throws SystemException If a system-level error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs getByProvisioningTransactionId(String provisioningTransactionId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningLogsLocalService.getByProvisioningTransactionId(provisioningTransactionId);
    }


    /**
     * Acquires a provisioning log entry based on the provisioningTransactionId and the
     * userIndex. This method is used to obtain logs associated with a particular user and
     * transaction, which is helpful for user-centric analysis and reporting.
     *
     * @param provisioningTransactionId The identifier of the provisioning transaction to
     *            look up.
     * @param userIndex The user index related to the transaction.
     * @return The corresponding ProvisioningLogs object or null if no such entry
     *         exists. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs getByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId,
            long userIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningLogsLocalService.getByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex);
    }


    /**
     * Retrieves a provisioning log entry based on a combination of
     * provisioningTransactionId, userIndex, and dateOfProvisioning. This method is useful
     * when a precise log entry needs to be fetched, such as for detailed auditing or
     * troubleshooting.
     *
     * @param provisioningTransactionId The transaction ID of the provisioning log.
     * @param userIndex The index of the user associated with the log entry.
     * @param dateOfProvisioning The date when the provisioning occurred.
     * @return The ProvisioningLogs entry that matches all the given parameters, or throws
     *         an exception if not found.
     * @throws NoSuchProvisioningLogsException If no matching provisioning log is found.
     * @throws SystemException If a system-level error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs getByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId,
            long userIndex, java.util.Date dateOfProvisioning)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningLogsLocalService.getByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex,
                dateOfProvisioning);
    }


    /**
     * Fetches a list of provisioning logs for a specific user and transaction index. This
     * method is used to trace the provisioning activities performed for a user within a
     * particular transaction scope.
     *
     * @param userindex The index identifying the user whose logs are to be retrieved.
     * @param serviceTransactionIndex The index of the service transaction to filter the
     *            logs.
     * @return A list of ProvisioningLogs entries matching the criteria, or an empty list
     *         if no logs are found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningLogs> getByUserIndexAndTransactionIndex(long userindex,
            long serviceTransactionIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningLogsLocalService.getByUserIndexAndTransactionIndex(userindex, serviceTransactionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _provisioningLogsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _provisioningLogsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningLogsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the provisioning logs with the primary key.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs
     * @throws PortalException if a provisioning logs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs getProvisioningLogs(long provisioningLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningLogsLocalService.getProvisioningLogs(provisioningLogIndex);
    }


    /**
     * Retrieves a provisioning log entry based on the provided provisioningLogIndex and
     * dateOfProvisioning. This method is typically used for audit purposes or to review
     * the details of a specific provisioning action.
     *
     * @param provisioningLogIndex The index of the provisioning log to retrieve.
     * @param dateOfProvisioning The date associated with the provisioning log entry.
     * @return The ProvisioningLogs object containing the log details, or null if no
     *         matching log is found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, java.util.Date dateOfProvisioning)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningLogsLocalService.getProvisioningLogs(provisioningLogIndex, dateOfProvisioning);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, long companyId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningLogsLocalService.getProvisioningLogs(provisioningLogIndex, companyId);
    }


    /**
     * Returns a range of all the provisioning logses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of provisioning logses
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningLogs> getProvisioningLogses(int start, int end)
    {
        return _provisioningLogsLocalService.getProvisioningLogses(start, end);
    }


    /**
     * Returns the number of provisioning logses.
     *
     * @return the number of provisioning logses
     */
    @Override
    public int getProvisioningLogsesCount()
    {
        return _provisioningLogsLocalService.getProvisioningLogsesCount();
    }


    /**
     * Updates the provisioning logs in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningLogs the provisioning logs
     * @return the provisioning logs that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs updateProvisioningLogs(
            com.alepo.se.crm.provisioning.model.ProvisioningLogs provisioningLogs)
    {
        return _provisioningLogsLocalService.updateProvisioningLogs(provisioningLogs);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningLogs updateProvisioningLogs(
            com.alepo.se.crm.provisioning.model.ProvisioningLogs provisioningLogs, long companyId)
    {
        return _provisioningLogsLocalService.updateProvisioningLogs(provisioningLogs, companyId);
    }


    @Override
    public ProvisioningLogsLocalService getWrappedService()
    {
        return _provisioningLogsLocalService;
    }


    @Override
    public void setWrappedService(ProvisioningLogsLocalService provisioningLogsLocalService)
    {
        _provisioningLogsLocalService = provisioningLogsLocalService;
    }

    private ProvisioningLogsLocalService _provisioningLogsLocalService;
}