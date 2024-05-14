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
package com.alepo.se.crm.rc.service;

import com.alepo.se.crm.rc.model.CUGMembers;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CUGMembers. This utility wraps
 * <code>com.alepo.se.crm.rc.service.impl.CUGMembersLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CUGMembersLocalService
 * @generated
 */
public class CUGMembersLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.CUGMembersLocalServiceImpl</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the cug members to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembers the cug members
     * @return the cug members that was added
     */
    public static CUGMembers addCUGMembers(CUGMembers cugMembers)
    {
        return getService().addCUGMembers(cugMembers);
    }


    /**
     * Creates a new cug members with the primary key. Does not add the cug members to the
     * database.
     *
     * @param cugMembersPK the primary key for the new cug members
     * @return the new cug members
     */
    public static CUGMembers createCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK)
    {
        return getService().createCUGMembers(cugMembersPK);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the cug members from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembers the cug members
     * @return the cug members that was removed
     */
    public static CUGMembers deleteCUGMembers(CUGMembers cugMembers)
    {
        return getService().deleteCUGMembers(cugMembers);
    }


    /**
     * Deletes the cug members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members that was removed
     * @throws PortalException if a cug members with the primary key could not be found
     */
    public static CUGMembers deleteCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK) throws PortalException
    {
        return getService().deleteCUGMembers(cugMembersPK);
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGMembersModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGMembersModelImpl</code>.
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


    public static CUGMembers fetchCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK)
    {
        return getService().fetchCUGMembers(cugMembersPK);
    }


    /**
     * Returns the cug members with the primary key.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members
     * @throws PortalException if a cug members with the primary key could not be found
     */
    public static CUGMembers getCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK) throws PortalException
    {
        return getService().getCUGMembers(cugMembersPK);
    }


    /**
     * Returns a range of all the cug memberses.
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of cug memberses
     */
    public static List<CUGMembers> getCUGMemberses(int start, int end)
    {
        return getService().getCUGMemberses(start, end);
    }


    /**
     * Returns the number of cug memberses.
     *
     * @return the number of cug memberses
     */
    public static int getCUGMembersesCount()
    {
        return getService().getCUGMembersesCount();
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
     * Updates the cug members in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembers the cug members
     * @return the cug members that was updated
     */
    public static CUGMembers updateCUGMembers(CUGMembers cugMembers)
    {
        return getService().updateCUGMembers(cugMembers);
    }


    public static CUGMembersLocalService getService()
    {
        return _service;
    }

    private static volatile CUGMembersLocalService _service;
}