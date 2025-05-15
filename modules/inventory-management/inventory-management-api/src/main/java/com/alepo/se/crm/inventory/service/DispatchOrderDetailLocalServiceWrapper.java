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
 * Provides a wrapper for {@link DispatchOrderDetailLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrderDetailLocalService
 * @generated
 */
public class DispatchOrderDetailLocalServiceWrapper implements DispatchOrderDetailLocalService, ServiceWrapper<DispatchOrderDetailLocalService>
{

    public DispatchOrderDetailLocalServiceWrapper(DispatchOrderDetailLocalService dispatchOrderDetailLocalService)
    {
        _dispatchOrderDetailLocalService = dispatchOrderDetailLocalService;
    }


    /**
     * Adds the dispatch order detail to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DispatchOrderDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dispatchOrderDetail the dispatch order detail
     * @return the dispatch order detail that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.DispatchOrderDetail addDispatchOrderDetail(
            com.alepo.se.crm.inventory.model.DispatchOrderDetail dispatchOrderDetail)
    {
        return _dispatchOrderDetailLocalService.addDispatchOrderDetail(dispatchOrderDetail);
    }


    /**
     * Creates a new dispatch order detail with the primary key. Does not add the dispatch
     * order detail to the database.
     *
     * @param dispatchOrderDetailIndex the primary key for the new dispatch order detail
     * @return the new dispatch order detail
     */
    @Override
    public com.alepo.se.crm.inventory.model.DispatchOrderDetail createDispatchOrderDetail(long dispatchOrderDetailIndex)
    {
        return _dispatchOrderDetailLocalService.createDispatchOrderDetail(dispatchOrderDetailIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dispatchOrderDetailLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the dispatch order detail from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DispatchOrderDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dispatchOrderDetail the dispatch order detail
     * @return the dispatch order detail that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.DispatchOrderDetail deleteDispatchOrderDetail(
            com.alepo.se.crm.inventory.model.DispatchOrderDetail dispatchOrderDetail)
    {
        return _dispatchOrderDetailLocalService.deleteDispatchOrderDetail(dispatchOrderDetail);
    }


    /**
     * Deletes the dispatch order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DispatchOrderDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail that was removed
     * @throws PortalException if a dispatch order detail with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.DispatchOrderDetail deleteDispatchOrderDetail(long dispatchOrderDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dispatchOrderDetailLocalService.deleteDispatchOrderDetail(dispatchOrderDetailIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dispatchOrderDetailLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _dispatchOrderDetailLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _dispatchOrderDetailLocalService.dynamicQuery();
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
        return _dispatchOrderDetailLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.DispatchOrderDetailModelImpl</code>.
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
        return _dispatchOrderDetailLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.DispatchOrderDetailModelImpl</code>.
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
        return _dispatchOrderDetailLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _dispatchOrderDetailLocalService.dynamicQueryCount(dynamicQuery);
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
        return _dispatchOrderDetailLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.DispatchOrderDetail fetchDispatchOrderDetail(long dispatchOrderDetailIndex)
    {
        return _dispatchOrderDetailLocalService.fetchDispatchOrderDetail(dispatchOrderDetailIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _dispatchOrderDetailLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the dispatch order detail with the primary key.
     *
     * @param dispatchOrderDetailIndex the primary key of the dispatch order detail
     * @return the dispatch order detail
     * @throws PortalException if a dispatch order detail with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.DispatchOrderDetail getDispatchOrderDetail(long dispatchOrderDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dispatchOrderDetailLocalService.getDispatchOrderDetail(dispatchOrderDetailIndex);
    }


    /**
     * Returns a range of all the dispatch order details.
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
     * <code>com.alepo.se.crm.inventory.model.impl.DispatchOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dispatch order details
     * @param end the upper bound of the range of dispatch order details (not inclusive)
     * @return the range of dispatch order details
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.DispatchOrderDetail> getDispatchOrderDetails(int start, int end)
    {
        return _dispatchOrderDetailLocalService.getDispatchOrderDetails(start, end);
    }


    /**
     * Retrieves a list of DispatchOrderDetail objects associated with a specific dispatch
     * order index.
     *
     * @param dispatchOrderIndex The index of the dispatch order whose details are to be
     *            retrieved.
     * @return A list of DispatchOrderDetail objects related to the specified dispatch
     *         order index.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.DispatchOrderDetail> getDispatchOrderDetails(long dispatchOrderIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _dispatchOrderDetailLocalService.getDispatchOrderDetails(dispatchOrderIndex);
    }


    /**
     * Returns the number of dispatch order details.
     *
     * @return the number of dispatch order details
     */
    @Override
    public int getDispatchOrderDetailsCount()
    {
        return _dispatchOrderDetailLocalService.getDispatchOrderDetailsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _dispatchOrderDetailLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _dispatchOrderDetailLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dispatchOrderDetailLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the dispatch order detail in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DispatchOrderDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dispatchOrderDetail the dispatch order detail
     * @return the dispatch order detail that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.DispatchOrderDetail updateDispatchOrderDetail(
            com.alepo.se.crm.inventory.model.DispatchOrderDetail dispatchOrderDetail)
    {
        return _dispatchOrderDetailLocalService.updateDispatchOrderDetail(dispatchOrderDetail);
    }


    @Override
    public DispatchOrderDetailLocalService getWrappedService()
    {
        return _dispatchOrderDetailLocalService;
    }


    @Override
    public void setWrappedService(DispatchOrderDetailLocalService dispatchOrderDetailLocalService)
    {
        _dispatchOrderDetailLocalService = dispatchOrderDetailLocalService;
    }

    private DispatchOrderDetailLocalService _dispatchOrderDetailLocalService;
}