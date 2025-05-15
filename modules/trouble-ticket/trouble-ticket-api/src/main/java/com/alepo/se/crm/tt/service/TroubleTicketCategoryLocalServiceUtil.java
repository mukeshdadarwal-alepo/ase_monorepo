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

import com.alepo.se.crm.tt.model.TroubleTicketCategory;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TroubleTicketCategory. This utility wraps
 * <code>com.alepo.se.crm.tt.service.impl.TroubleTicketCategoryLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketCategoryLocalService
 * @generated
 */
public class TroubleTicketCategoryLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.TroubleTicketCategoryLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the trouble ticket category to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketCategory the trouble ticket category
     * @return the trouble ticket category that was added
     */
    public static TroubleTicketCategory addTroubleTicketCategory(TroubleTicketCategory troubleTicketCategory)
    {
        return getService().addTroubleTicketCategory(troubleTicketCategory);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble ticket category with the primary key. Does not add the
     * trouble ticket category to the database.
     *
     * @param ttCategoryIndex the primary key for the new trouble ticket category
     * @return the new trouble ticket category
     */
    public static TroubleTicketCategory createTroubleTicketCategory(long ttCategoryIndex)
    {
        return getService().createTroubleTicketCategory(ttCategoryIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the trouble ticket category with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category that was removed
     * @throws PortalException if a trouble ticket category with the primary key could not
     *             be found
     */
    public static TroubleTicketCategory deleteTroubleTicketCategory(long ttCategoryIndex) throws PortalException
    {
        return getService().deleteTroubleTicketCategory(ttCategoryIndex);
    }


    /**
     * Deletes the trouble ticket category from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketCategory the trouble ticket category
     * @return the trouble ticket category that was removed
     */
    public static TroubleTicketCategory deleteTroubleTicketCategory(TroubleTicketCategory troubleTicketCategory)
    {
        return getService().deleteTroubleTicketCategory(troubleTicketCategory);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryModelImpl</code>.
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryModelImpl</code>.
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


    public static TroubleTicketCategory fetchTroubleTicketCategory(long ttCategoryIndex)
    {
        return getService().fetchTroubleTicketCategory(ttCategoryIndex);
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
     * Returns a range of all the trouble ticket categories.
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of trouble ticket categories
     */
    public static List<TroubleTicketCategory> getTroubleTicketCategories(int start, int end)
    {
        return getService().getTroubleTicketCategories(start, end);
    }


    /**
     * Returns the number of trouble ticket categories.
     *
     * @return the number of trouble ticket categories
     */
    public static int getTroubleTicketCategoriesCount()
    {
        return getService().getTroubleTicketCategoriesCount();
    }


    /**
     * Returns the trouble ticket category with the primary key.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category
     * @throws PortalException if a trouble ticket category with the primary key could not
     *             be found
     */
    public static TroubleTicketCategory getTroubleTicketCategory(long ttCategoryIndex) throws PortalException
    {
        return getService().getTroubleTicketCategory(ttCategoryIndex);
    }


    /**
     * Retrieves the TroubleTicketCategory object based on the trouble ticket category
     * name provided. If the category name does not exist in the system, a SystemException
     * is thrown.
     *
     * @param ttCategoryName The name of the trouble ticket category to retrieve.
     * @return The TroubleTicketCategory object corresponding to the provided category
     *         name.
     * @throws SystemException if the trouble ticket category name is not found or if
     *             there is a database access error. @AIGeneratedComment.
     */
    public static TroubleTicketCategory getTroubleTicketCategory(String ttCategoryName) throws SystemException
    {
        return getService().getTroubleTicketCategory(ttCategoryName);
    }


    /**
     * Updates the trouble ticket category in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketCategory the trouble ticket category
     * @return the trouble ticket category that was updated
     */
    public static TroubleTicketCategory updateTroubleTicketCategory(TroubleTicketCategory troubleTicketCategory)
    {
        return getService().updateTroubleTicketCategory(troubleTicketCategory);
    }


    public static TroubleTicketCategoryLocalService getService()
    {
        return _service;
    }

    private static volatile TroubleTicketCategoryLocalService _service;
}