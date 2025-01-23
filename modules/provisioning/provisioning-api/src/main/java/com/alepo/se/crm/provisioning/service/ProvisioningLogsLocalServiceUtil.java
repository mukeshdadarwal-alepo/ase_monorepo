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

import com.alepo.se.crm.provisioning.model.ProvisioningLogs;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ProvisioningLogs. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.impl.ProvisioningLogsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningLogsLocalService
 * @generated
 */
public class ProvisioningLogsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.ProvisioningLogsLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static ProvisioningLogs addProvisioningLogs(ProvisioningLogs provisioningLogs)
    {
        return getService().addProvisioningLogs(provisioningLogs);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning logs with the primary key. Does not add the provisioning
     * logs to the database.
     *
     * @param provisioningLogIndex the primary key for the new provisioning logs
     * @return the new provisioning logs
     */
    public static ProvisioningLogs createProvisioningLogs(long provisioningLogIndex)
    {
        return getService().createProvisioningLogs(provisioningLogIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static ProvisioningLogs deleteProvisioningLogs(long provisioningLogIndex) throws PortalException
    {
        return getService().deleteProvisioningLogs(provisioningLogIndex);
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
    public static void deleteProvisioningLogs(long provisioningLogIndex, long dateOfProvisioning) throws PortalException, SystemException
    {
        getService().deleteProvisioningLogs(provisioningLogIndex, dateOfProvisioning);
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
    public static ProvisioningLogs deleteProvisioningLogs(ProvisioningLogs provisioningLogs)
    {
        return getService().deleteProvisioningLogs(provisioningLogs);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsModelImpl</code>.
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


    public static ProvisioningLogs fetchProvisioningLogs(long provisioningLogIndex)
    {
        return getService().fetchProvisioningLogs(provisioningLogIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static ProvisioningLogs getByProvisioningTransactionId(String provisioningTransactionId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, SystemException
    {
        return getService().getByProvisioningTransactionId(provisioningTransactionId);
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
    public static ProvisioningLogs getByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, SystemException
    {
        return getService().getByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex);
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
    public static ProvisioningLogs getByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            java.util.Date dateOfProvisioning) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, SystemException
    {
        return getService().getByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning);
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
    public static List<ProvisioningLogs> getByUserIndexAndTransactionIndex(long userindex, long serviceTransactionIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, SystemException
    {
        return getService().getByUserIndexAndTransactionIndex(userindex, serviceTransactionIndex);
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
     * Returns the provisioning logs with the primary key.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs
     * @throws PortalException if a provisioning logs with the primary key could not be
     *             found
     */
    public static ProvisioningLogs getProvisioningLogs(long provisioningLogIndex) throws PortalException
    {
        return getService().getProvisioningLogs(provisioningLogIndex);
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
    public static ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, java.util.Date dateOfProvisioning)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, PortalException, SystemException
    {
        return getService().getProvisioningLogs(provisioningLogIndex, dateOfProvisioning);
    }


    public static ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, long companyId) throws PortalException
    {
        return getService().getProvisioningLogs(provisioningLogIndex, companyId);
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
    public static List<ProvisioningLogs> getProvisioningLogses(int start, int end)
    {
        return getService().getProvisioningLogses(start, end);
    }


    /**
     * Returns the number of provisioning logses.
     *
     * @return the number of provisioning logses
     */
    public static int getProvisioningLogsesCount()
    {
        return getService().getProvisioningLogsesCount();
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
    public static ProvisioningLogs updateProvisioningLogs(ProvisioningLogs provisioningLogs)
    {
        return getService().updateProvisioningLogs(provisioningLogs);
    }


    public static ProvisioningLogs updateProvisioningLogs(ProvisioningLogs provisioningLogs, long companyId)
    {
        return getService().updateProvisioningLogs(provisioningLogs, companyId);
    }


    public static ProvisioningLogsLocalService getService()
    {
        return _service;
    }

    private static volatile ProvisioningLogsLocalService _service;
}