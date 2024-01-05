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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link RecurringGiftTransferLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RecurringGiftTransferLocalService
 * @generated
 */
public class RecurringGiftTransferLocalServiceWrapper implements RecurringGiftTransferLocalService, ServiceWrapper<RecurringGiftTransferLocalService>
{

    public RecurringGiftTransferLocalServiceWrapper(RecurringGiftTransferLocalService recurringGiftTransferLocalService)
    {
        _recurringGiftTransferLocalService = recurringGiftTransferLocalService;
    }


    /**
     * Adds the recurring gift transfer to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransfer the recurring gift transfer
     * @return the recurring gift transfer that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RecurringGiftTransfer addRecurringGiftTransfer(
            com.alepo.se.crm.subscriber.model.RecurringGiftTransfer recurringGiftTransfer)
    {
        return _recurringGiftTransferLocalService.addRecurringGiftTransfer(recurringGiftTransfer);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _recurringGiftTransferLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new recurring gift transfer with the primary key. Does not add the
     * recurring gift transfer to the database.
     *
     * @param recurringGiftTransferIndex the primary key for the new recurring gift
     *            transfer
     * @return the new recurring gift transfer
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RecurringGiftTransfer createRecurringGiftTransfer(long recurringGiftTransferIndex)
    {
        return _recurringGiftTransferLocalService.createRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _recurringGiftTransferLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the recurring gift transfer with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer that was removed
     * @throws PortalException if a recurring gift transfer with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RecurringGiftTransfer deleteRecurringGiftTransfer(long recurringGiftTransferIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _recurringGiftTransferLocalService.deleteRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    /**
     * Deletes the recurring gift transfer from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransfer the recurring gift transfer
     * @return the recurring gift transfer that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RecurringGiftTransfer deleteRecurringGiftTransfer(
            com.alepo.se.crm.subscriber.model.RecurringGiftTransfer recurringGiftTransfer)
    {
        return _recurringGiftTransferLocalService.deleteRecurringGiftTransfer(recurringGiftTransfer);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _recurringGiftTransferLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _recurringGiftTransferLocalService.dynamicQuery();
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
        return _recurringGiftTransferLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferModelImpl</code>.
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
        return _recurringGiftTransferLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferModelImpl</code>.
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
        return _recurringGiftTransferLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _recurringGiftTransferLocalService.dynamicQueryCount(dynamicQuery);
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
        return _recurringGiftTransferLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.RecurringGiftTransfer fetchRecurringGiftTransfer(long recurringGiftTransferIndex)
    {
        return _recurringGiftTransferLocalService.fetchRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _recurringGiftTransferLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _recurringGiftTransferLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _recurringGiftTransferLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _recurringGiftTransferLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the recurring gift transfer with the primary key.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer
     * @throws PortalException if a recurring gift transfer with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RecurringGiftTransfer getRecurringGiftTransfer(long recurringGiftTransferIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _recurringGiftTransferLocalService.getRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    /**
     * Returns a range of all the recurring gift transfers.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of recurring gift transfers
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.RecurringGiftTransfer> getRecurringGiftTransfers(int start, int end)
    {
        return _recurringGiftTransferLocalService.getRecurringGiftTransfers(start, end);
    }


    /**
     * Returns the number of recurring gift transfers.
     *
     * @return the number of recurring gift transfers
     */
    @Override
    public int getRecurringGiftTransfersCount()
    {
        return _recurringGiftTransferLocalService.getRecurringGiftTransfersCount();
    }


    /**
     * Updates the recurring gift transfer in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RecurringGiftTransferLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recurringGiftTransfer the recurring gift transfer
     * @return the recurring gift transfer that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RecurringGiftTransfer updateRecurringGiftTransfer(
            com.alepo.se.crm.subscriber.model.RecurringGiftTransfer recurringGiftTransfer)
    {
        return _recurringGiftTransferLocalService.updateRecurringGiftTransfer(recurringGiftTransfer);
    }


    @Override
    public RecurringGiftTransferLocalService getWrappedService()
    {
        return _recurringGiftTransferLocalService;
    }


    @Override
    public void setWrappedService(RecurringGiftTransferLocalService recurringGiftTransferLocalService)
    {
        _recurringGiftTransferLocalService = recurringGiftTransferLocalService;
    }

    private RecurringGiftTransferLocalService _recurringGiftTransferLocalService;
}