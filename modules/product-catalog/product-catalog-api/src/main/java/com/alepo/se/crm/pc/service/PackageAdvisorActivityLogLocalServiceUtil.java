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
package com.alepo.se.crm.pc.service;

import com.alepo.se.crm.pc.model.PackageAdvisorActivityLog;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PackageAdvisorActivityLog. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.PackageAdvisorActivityLogLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorActivityLogLocalService
 * @generated
 */
public class PackageAdvisorActivityLogLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PackageAdvisorActivityLogLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the package advisor activity log to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     * @return the package advisor activity log that was added
     */
    public static PackageAdvisorActivityLog addPackageAdvisorActivityLog(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return getService().addPackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    /**
     * Creates a new package advisor activity log with the primary key. Does not add the
     * package advisor activity log to the database.
     *
     * @param packageAdvisorActivityLogID the primary key for the new package advisor
     *            activity log
     * @return the new package advisor activity log
     */
    public static PackageAdvisorActivityLog createPackageAdvisorActivityLog(long packageAdvisorActivityLogID)
    {
        return getService().createPackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the package advisor activity log with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log that was removed
     * @throws PortalException if a package advisor activity log with the primary key
     *             could not be found
     */
    public static PackageAdvisorActivityLog deletePackageAdvisorActivityLog(long packageAdvisorActivityLogID) throws PortalException
    {
        return getService().deletePackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    /**
     * Deletes the package advisor activity log from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     * @return the package advisor activity log that was removed
     */
    public static PackageAdvisorActivityLog deletePackageAdvisorActivityLog(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return getService().deletePackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorActivityLogModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorActivityLogModelImpl</code>.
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


    public static PackageAdvisorActivityLog fetchPackageAdvisorActivityLog(long packageAdvisorActivityLogID)
    {
        return getService().fetchPackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
     * Returns the package advisor activity log with the primary key.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log
     * @throws PortalException if a package advisor activity log with the primary key
     *             could not be found
     */
    public static PackageAdvisorActivityLog getPackageAdvisorActivityLog(long packageAdvisorActivityLogID) throws PortalException
    {
        return getService().getPackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    /**
     * Returns a range of all the package advisor activity logs.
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @return the range of package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> getPackageAdvisorActivityLogs(int start, int end)
    {
        return getService().getPackageAdvisorActivityLogs(start, end);
    }


    /**
     * Returns the number of package advisor activity logs.
     *
     * @return the number of package advisor activity logs
     */
    public static int getPackageAdvisorActivityLogsCount()
    {
        return getService().getPackageAdvisorActivityLogsCount();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the package advisor activity log in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     * @return the package advisor activity log that was updated
     */
    public static PackageAdvisorActivityLog updatePackageAdvisorActivityLog(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return getService().updatePackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    public static PackageAdvisorActivityLogLocalService getService()
    {
        return _service;
    }

    private static volatile PackageAdvisorActivityLogLocalService _service;
}