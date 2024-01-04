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

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SalesReturnLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnLocalService
 * @generated
 */
public class SalesReturnLocalServiceWrapper implements SalesReturnLocalService, ServiceWrapper<SalesReturnLocalService>
{

    public SalesReturnLocalServiceWrapper(SalesReturnLocalService salesReturnLocalService)
    {
        _salesReturnLocalService = salesReturnLocalService;
    }


    /**
     * Adds the sales return to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesReturn the sales return
     * @return the sales return that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturn addSalesReturn(com.alepo.se.crm.inventory.model.SalesReturn salesReturn)
    {
        return _salesReturnLocalService.addSalesReturn(salesReturn);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sales return with the primary key. Does not add the sales return to
     * the database.
     *
     * @param returnIndex the primary key for the new sales return
     * @return the new sales return
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturn createSalesReturn(long returnIndex)
    {
        return _salesReturnLocalService.createSalesReturn(returnIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the sales return with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return that was removed
     * @throws PortalException if a sales return with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturn deleteSalesReturn(long returnIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnLocalService.deleteSalesReturn(returnIndex);
    }


    /**
     * Deletes the sales return from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesReturn the sales return
     * @return the sales return that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturn deleteSalesReturn(com.alepo.se.crm.inventory.model.SalesReturn salesReturn)
    {
        return _salesReturnLocalService.deleteSalesReturn(salesReturn);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _salesReturnLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _salesReturnLocalService.dynamicQuery();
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
        return _salesReturnLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesReturnModelImpl</code>.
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
        return _salesReturnLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesReturnModelImpl</code>.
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
        return _salesReturnLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _salesReturnLocalService.dynamicQueryCount(dynamicQuery);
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
        return _salesReturnLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.SalesReturn fetchSalesReturn(long returnIndex)
    {
        return _salesReturnLocalService.fetchSalesReturn(returnIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _salesReturnLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _salesReturnLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _salesReturnLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the sales return with the primary key.
     *
     * @param returnIndex the primary key of the sales return
     * @return the sales return
     * @throws PortalException if a sales return with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturn getSalesReturn(long returnIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnLocalService.getSalesReturn(returnIndex);
    }


    /**
     * Returns a range of all the sales returns.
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesReturnModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales returns
     * @param end the upper bound of the range of sales returns (not inclusive)
     * @return the range of sales returns
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.SalesReturn> getSalesReturns(int start, int end)
    {
        return _salesReturnLocalService.getSalesReturns(start, end);
    }


    /**
     * Returns the number of sales returns.
     *
     * @return the number of sales returns
     */
    @Override
    public int getSalesReturnsCount()
    {
        return _salesReturnLocalService.getSalesReturnsCount();
    }


    /**
     * Updates the sales return in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesReturn the sales return
     * @return the sales return that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturn updateSalesReturn(com.alepo.se.crm.inventory.model.SalesReturn salesReturn)
    {
        return _salesReturnLocalService.updateSalesReturn(salesReturn);
    }


    @Override
    public SalesReturnLocalService getWrappedService()
    {
        return _salesReturnLocalService;
    }


    @Override
    public void setWrappedService(SalesReturnLocalService salesReturnLocalService)
    {
        _salesReturnLocalService = salesReturnLocalService;
    }

    private SalesReturnLocalService _salesReturnLocalService;
}