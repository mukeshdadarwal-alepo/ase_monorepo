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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link TroubleTicketsHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsHistoryLocalService
 * @generated
 */
public class TroubleTicketsHistoryLocalServiceWrapper implements ServiceWrapper<TroubleTicketsHistoryLocalService>, TroubleTicketsHistoryLocalService
{

    public TroubleTicketsHistoryLocalServiceWrapper(TroubleTicketsHistoryLocalService troubleTicketsHistoryLocalService)
    {
        _troubleTicketsHistoryLocalService = troubleTicketsHistoryLocalService;
    }


    /**
     * Adds the trouble tickets history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketsHistory the trouble tickets history
     * @return the trouble tickets history that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory addTroubleTicketsHistory(
            com.alepo.se.crm.tt.model.TroubleTicketsHistory troubleTicketsHistory)
    {
        return _troubleTicketsHistoryLocalService.addTroubleTicketsHistory(troubleTicketsHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble tickets history with the primary key. Does not add the
     * trouble tickets history to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets history
     * @return the new trouble tickets history
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory createTroubleTicketsHistory(long troubleTicketIndex)
    {
        return _troubleTicketsHistoryLocalService.createTroubleTicketsHistory(troubleTicketIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the trouble tickets history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history that was removed
     * @throws PortalException if a trouble tickets history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory deleteTroubleTicketsHistory(long troubleTicketIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsHistoryLocalService.deleteTroubleTicketsHistory(troubleTicketIndex);
    }


    /**
     * Deletes the trouble tickets history from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketsHistory the trouble tickets history
     * @return the trouble tickets history that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory deleteTroubleTicketsHistory(
            com.alepo.se.crm.tt.model.TroubleTicketsHistory troubleTicketsHistory)
    {
        return _troubleTicketsHistoryLocalService.deleteTroubleTicketsHistory(troubleTicketsHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _troubleTicketsHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _troubleTicketsHistoryLocalService.dynamicQuery();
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
        return _troubleTicketsHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsHistoryModelImpl</code>.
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
        return _troubleTicketsHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsHistoryModelImpl</code>.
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
        return _troubleTicketsHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _troubleTicketsHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _troubleTicketsHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory fetchTroubleTicketsHistory(long troubleTicketIndex)
    {
        return _troubleTicketsHistoryLocalService.fetchTroubleTicketsHistory(troubleTicketIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _troubleTicketsHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _troubleTicketsHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _troubleTicketsHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the trouble tickets histories.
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @return the range of trouble tickets histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketsHistory> getTroubleTicketsHistories(int start, int end)
    {
        return _troubleTicketsHistoryLocalService.getTroubleTicketsHistories(start, end);
    }


    /**
     * Returns the number of trouble tickets histories.
     *
     * @return the number of trouble tickets histories
     */
    @Override
    public int getTroubleTicketsHistoriesCount()
    {
        return _troubleTicketsHistoryLocalService.getTroubleTicketsHistoriesCount();
    }


    /**
     * Returns the trouble tickets history with the primary key.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history
     * @throws PortalException if a trouble tickets history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory getTroubleTicketsHistory(long troubleTicketIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketsHistoryLocalService.getTroubleTicketsHistory(troubleTicketIndex);
    }


    /**
     * Updates the trouble tickets history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketsHistory the trouble tickets history
     * @return the trouble tickets history that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketsHistory updateTroubleTicketsHistory(
            com.alepo.se.crm.tt.model.TroubleTicketsHistory troubleTicketsHistory)
    {
        return _troubleTicketsHistoryLocalService.updateTroubleTicketsHistory(troubleTicketsHistory);
    }


    @Override
    public TroubleTicketsHistoryLocalService getWrappedService()
    {
        return _troubleTicketsHistoryLocalService;
    }


    @Override
    public void setWrappedService(TroubleTicketsHistoryLocalService troubleTicketsHistoryLocalService)
    {
        _troubleTicketsHistoryLocalService = troubleTicketsHistoryLocalService;
    }

    private TroubleTicketsHistoryLocalService _troubleTicketsHistoryLocalService;
}