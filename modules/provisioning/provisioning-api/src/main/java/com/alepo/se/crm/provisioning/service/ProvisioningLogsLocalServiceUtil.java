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


    public static ProvisioningLogs getByProvisioningTransactionId(String provisioningTransactionId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, SystemException
    {
        return getService().getByProvisioningTransactionId(provisioningTransactionId);
    }


    public static ProvisioningLogs getByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, SystemException
    {
        return getService().getByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex);
    }


    public static ProvisioningLogs getByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            java.util.Date dateOfProvisioning) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, SystemException
    {
        return getService().getByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning);
    }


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


    public static ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, java.util.Date dateOfProvisioning)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException, PortalException, SystemException
    {
        return getService().getProvisioningLogs(provisioningLogIndex, dateOfProvisioning);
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


    public static ProvisioningLogsLocalService getService()
    {
        return _service;
    }

    private static volatile ProvisioningLogsLocalService _service;
}