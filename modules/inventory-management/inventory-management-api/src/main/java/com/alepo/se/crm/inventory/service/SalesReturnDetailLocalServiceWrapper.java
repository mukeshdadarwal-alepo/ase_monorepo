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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SalesReturnDetailLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SalesReturnDetailLocalService
 * @generated
 */
public class SalesReturnDetailLocalServiceWrapper implements SalesReturnDetailLocalService, ServiceWrapper<SalesReturnDetailLocalService>
{

    public SalesReturnDetailLocalServiceWrapper(SalesReturnDetailLocalService salesReturnDetailLocalService)
    {
        _salesReturnDetailLocalService = salesReturnDetailLocalService;
    }


    /**
     * Adds the sales return detail to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesReturnDetail the sales return detail
     * @return the sales return detail that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail addSalesReturnDetail(
            com.alepo.se.crm.inventory.model.SalesReturnDetail salesReturnDetail)
    {
        return _salesReturnDetailLocalService.addSalesReturnDetail(salesReturnDetail);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnDetailLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sales return detail with the primary key. Does not add the sales
     * return detail to the database.
     *
     * @param returnDetailIndex the primary key for the new sales return detail
     * @return the new sales return detail
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail createSalesReturnDetail(long returnDetailIndex)
    {
        return _salesReturnDetailLocalService.createSalesReturnDetail(returnDetailIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnDetailLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the sales return detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail that was removed
     * @throws PortalException if a sales return detail with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail deleteSalesReturnDetail(long returnDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnDetailLocalService.deleteSalesReturnDetail(returnDetailIndex);
    }


    /**
     * Deletes the sales return detail from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesReturnDetail the sales return detail
     * @return the sales return detail that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail deleteSalesReturnDetail(
            com.alepo.se.crm.inventory.model.SalesReturnDetail salesReturnDetail)
    {
        return _salesReturnDetailLocalService.deleteSalesReturnDetail(salesReturnDetail);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _salesReturnDetailLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _salesReturnDetailLocalService.dynamicQuery();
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
        return _salesReturnDetailLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesReturnDetailModelImpl</code>.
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
        return _salesReturnDetailLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesReturnDetailModelImpl</code>.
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
        return _salesReturnDetailLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _salesReturnDetailLocalService.dynamicQueryCount(dynamicQuery);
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
        return _salesReturnDetailLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail fetchSalesReturnDetail(long returnDetailIndex)
    {
        return _salesReturnDetailLocalService.fetchSalesReturnDetail(returnDetailIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _salesReturnDetailLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves the SalesReturnDetail object associated with the given dispatch order
     * item index.
     *
     * @param dispatchOrderItemIndex The index of the dispatch order item for which the
     *            details are to be retrieved.
     * @return The SalesReturnDetail object corresponding to the dispatch order item
     *         index, or null if not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail getByDispatchOrderItemIndex(long dispatchOrderItemIndex)
    {
        return _salesReturnDetailLocalService.getByDispatchOrderItemIndex(dispatchOrderItemIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _salesReturnDetailLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _salesReturnDetailLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnDetailLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the sales return detail with the primary key.
     *
     * @param returnDetailIndex the primary key of the sales return detail
     * @return the sales return detail
     * @throws PortalException if a sales return detail with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail getSalesReturnDetail(long returnDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesReturnDetailLocalService.getSalesReturnDetail(returnDetailIndex);
    }


    /**
     * Returns a range of all the sales return details.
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesReturnDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales return details
     * @param end the upper bound of the range of sales return details (not inclusive)
     * @return the range of sales return details
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.SalesReturnDetail> getSalesReturnDetails(int start, int end)
    {
        return _salesReturnDetailLocalService.getSalesReturnDetails(start, end);
    }


    /**
     * Returns the number of sales return details.
     *
     * @return the number of sales return details
     */
    @Override
    public int getSalesReturnDetailsCount()
    {
        return _salesReturnDetailLocalService.getSalesReturnDetailsCount();
    }


    /**
     * Updates the sales return detail in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesReturnDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesReturnDetail the sales return detail
     * @return the sales return detail that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesReturnDetail updateSalesReturnDetail(
            com.alepo.se.crm.inventory.model.SalesReturnDetail salesReturnDetail)
    {
        return _salesReturnDetailLocalService.updateSalesReturnDetail(salesReturnDetail);
    }


    @Override
    public SalesReturnDetailLocalService getWrappedService()
    {
        return _salesReturnDetailLocalService;
    }


    @Override
    public void setWrappedService(SalesReturnDetailLocalService salesReturnDetailLocalService)
    {
        _salesReturnDetailLocalService = salesReturnDetailLocalService;
    }

    private SalesReturnDetailLocalService _salesReturnDetailLocalService;
}