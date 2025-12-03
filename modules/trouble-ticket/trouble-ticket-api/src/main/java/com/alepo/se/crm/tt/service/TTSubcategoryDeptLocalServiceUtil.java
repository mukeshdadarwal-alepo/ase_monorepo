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
package com.alepo.se.crm.tt.service;

import com.alepo.se.crm.tt.model.TTSubcategoryDept;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TTSubcategoryDept. This utility wraps
 * <code>com.alepo.se.crm.tt.service.impl.TTSubcategoryDeptLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDeptLocalService
 * @generated
 */
public class TTSubcategoryDeptLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.TTSubcategoryDeptLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the tt subcategory dept to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDept the tt subcategory dept
     * @return the tt subcategory dept that was added
     */
    public static TTSubcategoryDept addTTSubcategoryDept(TTSubcategoryDept ttSubcategoryDept)
    {
        return getService().addTTSubcategoryDept(ttSubcategoryDept);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tt subcategory dept with the primary key. Does not add the tt
     * subcategory dept to the database.
     *
     * @param ttSubcategoryDeptIndex the primary key for the new tt subcategory dept
     * @return the new tt subcategory dept
     */
    public static TTSubcategoryDept createTTSubcategoryDept(long ttSubcategoryDeptIndex)
    {
        return getService().createTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tt subcategory dept with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept that was removed
     * @throws PortalException if a tt subcategory dept with the primary key could not be
     *             found
     */
    public static TTSubcategoryDept deleteTTSubcategoryDept(long ttSubcategoryDeptIndex) throws PortalException
    {
        return getService().deleteTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * Deletes the tt subcategory dept from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDept the tt subcategory dept
     * @return the tt subcategory dept that was removed
     */
    public static TTSubcategoryDept deleteTTSubcategoryDept(TTSubcategoryDept ttSubcategoryDept)
    {
        return getService().deleteTTSubcategoryDept(ttSubcategoryDept);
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
     * <code>com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptModelImpl</code>.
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
     * <code>com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptModelImpl</code>.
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


    public static TTSubcategoryDept fetchTTSubcategoryDept(long ttSubcategoryDeptIndex)
    {
        return getService().fetchTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * Retrieves a list of TTSubcategoryDept entities associated with a specific category
     * department.
     *
     * @param categoryIndex The index of the category department to search for.
     * @return A list of TTSubcategoryDept entities that belong to the specified category
     *         department.
     * @throws SystemException if there is an error accessing the data
     *             source. @AIGeneratedComment.
     */
    public static List<TTSubcategoryDept> findByCategoryDepartment(long categoryIndex) throws SystemException
    {
        return getService().findByCategoryDepartment(categoryIndex);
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
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Fetches a list of TTSubcategoryDept entities based on the subcategory index
     * provided.
     *
     * @param subcategoryIndex The index of the subcategory for which departments are to
     *            be retrieved.
     * @return A list of TTSubcategoryDept entities related to the given subcategory
     *         index.
     * @throws SystemException if there is a problem with the data access
     *             layer. @AIGeneratedComment.
     */
    public static List<TTSubcategoryDept> getSubcategoryDept(long subcategoryIndex) throws SystemException
    {
        return getService().getSubcategoryDept(subcategoryIndex);
    }


    /**
     * Returns the tt subcategory dept with the primary key.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept
     * @throws PortalException if a tt subcategory dept with the primary key could not be
     *             found
     */
    public static TTSubcategoryDept getTTSubcategoryDept(long ttSubcategoryDeptIndex) throws PortalException
    {
        return getService().getTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * Returns a range of all the tt subcategory depts.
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
     * <code>com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of tt subcategory depts
     */
    public static List<TTSubcategoryDept> getTTSubcategoryDepts(int start, int end)
    {
        return getService().getTTSubcategoryDepts(start, end);
    }


    /**
     * Returns the number of tt subcategory depts.
     *
     * @return the number of tt subcategory depts
     */
    public static int getTTSubcategoryDeptsCount()
    {
        return getService().getTTSubcategoryDeptsCount();
    }


    /**
     * Updates the tt subcategory dept in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDept the tt subcategory dept
     * @return the tt subcategory dept that was updated
     */
    public static TTSubcategoryDept updateTTSubcategoryDept(TTSubcategoryDept ttSubcategoryDept)
    {
        return getService().updateTTSubcategoryDept(ttSubcategoryDept);
    }


    public static TTSubcategoryDeptLocalService getService()
    {
        return _service;
    }

    private static volatile TTSubcategoryDeptLocalService _service;
}