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

import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for InventoryDepletionThreshold. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.InventoryDepletionThresholdLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryDepletionThresholdLocalService
 * @generated
 */
public class InventoryDepletionThresholdLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.
     * InventoryDepletionThresholdLocalServiceImpl</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    /**
     * Adds the inventory depletion threshold to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     * @return the inventory depletion threshold that was added
     */
    public static InventoryDepletionThreshold addInventoryDepletionThreshold(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return getService().addInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    /**
     * Creates a new inventory depletion threshold with the primary key. Does not add the
     * inventory depletion threshold to the database.
     *
     * @param thresholdIndex the primary key for the new inventory depletion threshold
     * @return the new inventory depletion threshold
     */
    public static InventoryDepletionThreshold createInventoryDepletionThreshold(long thresholdIndex)
    {
        return getService().createInventoryDepletionThreshold(thresholdIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the inventory depletion threshold from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     */
    public static InventoryDepletionThreshold deleteInventoryDepletionThreshold(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return getService().deleteInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    /**
     * Deletes the inventory depletion threshold with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     * @throws PortalException if a inventory depletion threshold with the primary key
     *             could not be found
     */
    public static InventoryDepletionThreshold deleteInventoryDepletionThreshold(long thresholdIndex) throws PortalException
    {
        return getService().deleteInventoryDepletionThreshold(thresholdIndex);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdModelImpl</code>.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdModelImpl</code>.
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


    public static InventoryDepletionThreshold fetchInventoryDepletionThreshold(long thresholdIndex)
    {
        return getService().fetchInventoryDepletionThreshold(thresholdIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Fetches a list of InventoryDepletionThreshold objects associated with a specific
     * affiliate index.
     *
     * @param affiliateIndex The index of the affiliate for which inventory depletion
     *            thresholds are to be fetched.
     * @return A list of InventoryDepletionThreshold objects for the given affiliate
     *         index. @AIGeneratedComment.
     */
    public static List<InventoryDepletionThreshold> getByAffiliateIndex(long affiliateIndex)
    {
        return getService().getByAffiliateIndex(affiliateIndex);
    }


    /**
     * Retrieves a map of inventory type indexes to their corresponding depletion
     * threshold values for a given affiliate.
     *
     * @param affiliateIndex The index of the affiliate for which the depletion thresholds
     *            are to be retrieved.
     * @return A map where the keys are inventory type indexes and the values are the
     *         associated depletion threshold values. @AIGeneratedComment.
     */
    public static Map<Long, Long> getDepletionThresholdList(long affiliateIndex)
    {
        return getService().getDepletionThresholdList(affiliateIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the inventory depletion threshold with the primary key.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold
     * @throws PortalException if a inventory depletion threshold with the primary key
     *             could not be found
     */
    public static InventoryDepletionThreshold getInventoryDepletionThreshold(long thresholdIndex) throws PortalException
    {
        return getService().getInventoryDepletionThreshold(thresholdIndex);
    }


    /**
     * Retrieves a specific InventoryDepletionThreshold based on the affiliate index and
     * inventory type index.
     *
     * @param affiliateIndex The index of the affiliate.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The InventoryDepletionThreshold object corresponding to the given indexes,
     *         or null if not found. @AIGeneratedComment.
     */
    public static InventoryDepletionThreshold getInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex)
    {
        return getService().getInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex);
    }


    /**
     * Returns a range of all the inventory depletion thresholds.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of inventory depletion thresholds
     */
    public static List<InventoryDepletionThreshold> getInventoryDepletionThresholds(int start, int end)
    {
        return getService().getInventoryDepletionThresholds(start, end);
    }


    /**
     * Returns the number of inventory depletion thresholds.
     *
     * @return the number of inventory depletion thresholds
     */
    public static int getInventoryDepletionThresholdsCount()
    {
        return getService().getInventoryDepletionThresholdsCount();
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
     * Updates the inventory depletion threshold in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     * @return the inventory depletion threshold that was updated
     */
    public static InventoryDepletionThreshold updateInventoryDepletionThreshold(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return getService().updateInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    public static InventoryDepletionThresholdLocalService getService()
    {
        return _service;
    }

    private static volatile InventoryDepletionThresholdLocalService _service;
}