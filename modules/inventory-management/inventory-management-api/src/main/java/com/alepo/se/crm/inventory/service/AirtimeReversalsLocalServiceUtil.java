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
package com.alepo.se.crm.inventory.service;

import com.alepo.se.crm.inventory.model.AirtimeReversals;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for AirtimeReversals. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.AirtimeReversalsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeReversalsLocalService
 * @generated
 */
public class AirtimeReversalsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.AirtimeReversalsLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the airtime reversals to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversals the airtime reversals
     * @return the airtime reversals that was added
     */
    public static AirtimeReversals addAirtimeReversals(AirtimeReversals airtimeReversals)
    {
        return getService().addAirtimeReversals(airtimeReversals);
    }


    /**
     * Creates a new airtime reversals with the primary key. Does not add the airtime
     * reversals to the database.
     *
     * @param airtimeReversalIndex the primary key for the new airtime reversals
     * @return the new airtime reversals
     */
    public static AirtimeReversals createAirtimeReversals(long airtimeReversalIndex)
    {
        return getService().createAirtimeReversals(airtimeReversalIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the airtime reversals from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversals the airtime reversals
     * @return the airtime reversals that was removed
     */
    public static AirtimeReversals deleteAirtimeReversals(AirtimeReversals airtimeReversals)
    {
        return getService().deleteAirtimeReversals(airtimeReversals);
    }


    /**
     * Deletes the airtime reversals with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals that was removed
     * @throws PortalException if a airtime reversals with the primary key could not be
     *             found
     */
    public static AirtimeReversals deleteAirtimeReversals(long airtimeReversalIndex) throws PortalException
    {
        return getService().deleteAirtimeReversals(airtimeReversalIndex);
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeReversalsModelImpl</code>.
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeReversalsModelImpl</code>.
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


    public static AirtimeReversals fetchAirtimeReversals(long airtimeReversalIndex)
    {
        return getService().fetchAirtimeReversals(airtimeReversalIndex);
    }


    /**
     * Retrieves the AirtimeReversals entity associated with the specified dispatch order
     * detail index.
     *
     * @param index The index of the dispatch order detail to fetch the corresponding
     *            AirtimeReversals entity.
     * @return The AirtimeReversals entity if found, otherwise null. @AIGeneratedComment.
     */
    public static AirtimeReversals fetchBydispatchOrderDetailIndex(long index)
    {
        return getService().fetchBydispatchOrderDetailIndex(index);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the airtime reversals with the primary key.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals
     * @throws PortalException if a airtime reversals with the primary key could not be
     *             found
     */
    public static AirtimeReversals getAirtimeReversals(long airtimeReversalIndex) throws PortalException
    {
        return getService().getAirtimeReversals(airtimeReversalIndex);
    }


    /**
     * Returns a range of all the airtime reversalses.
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of airtime reversalses
     */
    public static List<AirtimeReversals> getAirtimeReversalses(int start, int end)
    {
        return getService().getAirtimeReversalses(start, end);
    }


    /**
     * Returns the number of airtime reversalses.
     *
     * @return the number of airtime reversalses
     */
    public static int getAirtimeReversalsesCount()
    {
        return getService().getAirtimeReversalsesCount();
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
     * Updates the airtime reversals in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversals the airtime reversals
     * @return the airtime reversals that was updated
     */
    public static AirtimeReversals updateAirtimeReversals(AirtimeReversals airtimeReversals)
    {
        return getService().updateAirtimeReversals(airtimeReversals);
    }


    public static AirtimeReversalsLocalService getService()
    {
        return _service;
    }

    private static volatile AirtimeReversalsLocalService _service;
}