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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ProductLocationLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProductLocationLocalService
 * @generated
 */
public class ProductLocationLocalServiceWrapper implements ProductLocationLocalService, ServiceWrapper<ProductLocationLocalService>
{

    public ProductLocationLocalServiceWrapper(ProductLocationLocalService productLocationLocalService)
    {
        _productLocationLocalService = productLocationLocalService;
    }


    /**
     * Adds the product location to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productLocation the product location
     * @return the product location that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.ProductLocation addProductLocation(com.alepo.se.crm.pc.model.ProductLocation productLocation)
    {
        return _productLocationLocalService.addProductLocation(productLocation);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _productLocationLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new product location with the primary key. Does not add the product
     * location to the database.
     *
     * @param productlocationindex the primary key for the new product location
     * @return the new product location
     */
    @Override
    public com.alepo.se.crm.pc.model.ProductLocation createProductLocation(long productlocationindex)
    {
        return _productLocationLocalService.createProductLocation(productlocationindex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _productLocationLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the product location with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location that was removed
     * @throws PortalException if a product location with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ProductLocation deleteProductLocation(long productlocationindex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _productLocationLocalService.deleteProductLocation(productlocationindex);
    }


    /**
     * Deletes the product location from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productLocation the product location
     * @return the product location that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.ProductLocation deleteProductLocation(com.alepo.se.crm.pc.model.ProductLocation productLocation)
    {
        return _productLocationLocalService.deleteProductLocation(productLocation);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _productLocationLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _productLocationLocalService.dynamicQuery();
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
        return _productLocationLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ProductLocationModelImpl</code>.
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
        return _productLocationLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ProductLocationModelImpl</code>.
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
        return _productLocationLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _productLocationLocalService.dynamicQueryCount(dynamicQuery);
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
        return _productLocationLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ProductLocation fetchProductLocation(long productlocationindex)
    {
        return _productLocationLocalService.fetchProductLocation(productlocationindex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _productLocationLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _productLocationLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _productLocationLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _productLocationLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the product location with the primary key.
     *
     * @param productlocationindex the primary key of the product location
     * @return the product location
     * @throws PortalException if a product location with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ProductLocation getProductLocation(long productlocationindex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _productLocationLocalService.getProductLocation(productlocationindex);
    }


    /**
     * Returns a range of all the product locations.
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
     * <code>com.alepo.se.crm.pc.model.impl.ProductLocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of product locations
     * @param end the upper bound of the range of product locations (not inclusive)
     * @return the range of product locations
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ProductLocation> getProductLocations(int start, int end)
    {
        return _productLocationLocalService.getProductLocations(start, end);
    }


    /**
     * Returns the number of product locations.
     *
     * @return the number of product locations
     */
    @Override
    public int getProductLocationsCount()
    {
        return _productLocationLocalService.getProductLocationsCount();
    }


    /**
     * Updates the product location in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProductLocationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param productLocation the product location
     * @return the product location that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.ProductLocation updateProductLocation(com.alepo.se.crm.pc.model.ProductLocation productLocation)
    {
        return _productLocationLocalService.updateProductLocation(productLocation);
    }


    @Override
    public ProductLocationLocalService getWrappedService()
    {
        return _productLocationLocalService;
    }


    @Override
    public void setWrappedService(ProductLocationLocalService productLocationLocalService)
    {
        _productLocationLocalService = productLocationLocalService;
    }

    private ProductLocationLocalService _productLocationLocalService;
}