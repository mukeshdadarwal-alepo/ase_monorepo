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

import com.alepo.se.crm.inventory.model.InventoryTypeConfig;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for InventoryTypeConfig. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.InventoryTypeConfigLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeConfigLocalService
 * @generated
 */
public class InventoryTypeConfigLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.InventoryTypeConfigLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the inventory type config to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryTypeConfig the inventory type config
     * @return the inventory type config that was added
     */
    public static InventoryTypeConfig addInventoryTypeConfig(InventoryTypeConfig inventoryTypeConfig)
    {
        return getService().addInventoryTypeConfig(inventoryTypeConfig);
    }


    /**
     * Creates a new inventory type config with the primary key. Does not add the
     * inventory type config to the database.
     *
     * @param configIndex the primary key for the new inventory type config
     * @return the new inventory type config
     */
    public static InventoryTypeConfig createInventoryTypeConfig(long configIndex)
    {
        return getService().createInventoryTypeConfig(configIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the inventory type config from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryTypeConfig the inventory type config
     * @return the inventory type config that was removed
     */
    public static InventoryTypeConfig deleteInventoryTypeConfig(InventoryTypeConfig inventoryTypeConfig)
    {
        return getService().deleteInventoryTypeConfig(inventoryTypeConfig);
    }


    /**
     * Deletes the inventory type config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config that was removed
     * @throws PortalException if a inventory type config with the primary key could not
     *             be found
     */
    public static InventoryTypeConfig deleteInventoryTypeConfig(long configIndex) throws PortalException
    {
        return getService().deleteInventoryTypeConfig(configIndex);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigModelImpl</code>.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigModelImpl</code>.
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


    public static InventoryTypeConfig fetchInventoryTypeConfig(long configIndex)
    {
        return getService().fetchInventoryTypeConfig(configIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves the configuration settings for a specific inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type whose configuration is
     *            being requested.
     * @return The InventoryTypeConfig object containing the configuration for the
     *         specified inventory type index. @AIGeneratedComment.
     */
    public static InventoryTypeConfig getConfigByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return getService().getConfigByInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Obtains the discount policy for a given inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type whose discount policy is
     *            to be retrieved.
     * @return The DiscountPolicies object related to the specified inventory type index,
     *         or null if no policy is found. @AIGeneratedComment.
     */
    public static com.alepo.se.crm.pc.model.DiscountPolicies getDiscountPolicyByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return getService().getDiscountPolicyByInventoryTypeIndex(inventoryTypeIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the inventory type config with the primary key.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config
     * @throws PortalException if a inventory type config with the primary key could not
     *             be found
     */
    public static InventoryTypeConfig getInventoryTypeConfig(long configIndex) throws PortalException
    {
        return getService().getInventoryTypeConfig(configIndex);
    }


    /**
     * Returns a range of all the inventory type configs.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @return the range of inventory type configs
     */
    public static List<InventoryTypeConfig> getInventoryTypeConfigs(int start, int end)
    {
        return getService().getInventoryTypeConfigs(start, end);
    }


    /**
     * Returns the number of inventory type configs.
     *
     * @return the number of inventory type configs
     */
    public static int getInventoryTypeConfigsCount()
    {
        return getService().getInventoryTypeConfigsCount();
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
     * Retrieves a list of state tax types based on the provided inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type used to filter state tax
     *            types.
     * @return A list of TaxTypes objects that correspond to the given inventory type
     *         index. @AIGeneratedComment.
     */
    public static List<com.alepo.se.crm.pc.model.TaxTypes> getStateTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return getService().getStateTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Fetches the tax types associated with a specific inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type for which tax types are
     *            to be retrieved.
     * @return The TaxTypes object associated with the specified inventory type index, or
     *         null if not found. @AIGeneratedComment.
     */
    public static com.alepo.se.crm.pc.model.TaxTypes getTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return getService().getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Updates the inventory type config in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryTypeConfig the inventory type config
     * @return the inventory type config that was updated
     */
    public static InventoryTypeConfig updateInventoryTypeConfig(InventoryTypeConfig inventoryTypeConfig)
    {
        return getService().updateInventoryTypeConfig(inventoryTypeConfig);
    }


    public static InventoryTypeConfigLocalService getService()
    {
        return _service;
    }

    private static volatile InventoryTypeConfigLocalService _service;
}