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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PinHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PinHistoryLocalService
 * @generated
 */
public class PinHistoryLocalServiceWrapper implements PinHistoryLocalService, ServiceWrapper<PinHistoryLocalService>
{

    public PinHistoryLocalServiceWrapper(PinHistoryLocalService pinHistoryLocalService)
    {
        _pinHistoryLocalService = pinHistoryLocalService;
    }


    /**
     * Adds the pin history to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PinHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pinHistory the pin history
     * @return the pin history that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PinHistory addPinHistory(com.alepo.se.crm.subscriber.model.PinHistory pinHistory)
    {
        return _pinHistoryLocalService.addPinHistory(pinHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pinHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new pin history with the primary key. Does not add the pin history to the
     * database.
     *
     * @param pinHistoryIndex the primary key for the new pin history
     * @return the new pin history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PinHistory createPinHistory(long pinHistoryIndex)
    {
        return _pinHistoryLocalService.createPinHistory(pinHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pinHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the pin history with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PinHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history that was removed
     * @throws PortalException if a pin history with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PinHistory deletePinHistory(long pinHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pinHistoryLocalService.deletePinHistory(pinHistoryIndex);
    }


    /**
     * Deletes the pin history from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PinHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pinHistory the pin history
     * @return the pin history that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PinHistory deletePinHistory(com.alepo.se.crm.subscriber.model.PinHistory pinHistory)
    {
        return _pinHistoryLocalService.deletePinHistory(pinHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _pinHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _pinHistoryLocalService.dynamicQuery();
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
        return _pinHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PinHistoryModelImpl</code>.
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
        return _pinHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PinHistoryModelImpl</code>.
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
        return _pinHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _pinHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _pinHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.PinHistory fetchPinHistory(long pinHistoryIndex)
    {
        return _pinHistoryLocalService.fetchPinHistory(pinHistoryIndex);
    }


    /**
     * Retrieves a list of PinHistory objects associated with a given subscriber index.
     * This method is typically used to fetch the pin change history for a specific
     * subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose pin history is being
     *            requested.
     * @return A list of PinHistory objects corresponding to the subscriber's pin
     *         changes. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.PinHistory> findBySubscriberIndex(Long subscriberIndex)
    {
        return _pinHistoryLocalService.findBySubscriberIndex(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _pinHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _pinHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _pinHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pinHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the pin histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of pin histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.PinHistory> getPinHistories(int start, int end)
    {
        return _pinHistoryLocalService.getPinHistories(start, end);
    }


    /**
     * Returns the number of pin histories.
     *
     * @return the number of pin histories
     */
    @Override
    public int getPinHistoriesCount()
    {
        return _pinHistoryLocalService.getPinHistoriesCount();
    }


    /**
     * Returns the pin history with the primary key.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history
     * @throws PortalException if a pin history with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PinHistory getPinHistory(long pinHistoryIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pinHistoryLocalService.getPinHistory(pinHistoryIndex);
    }


    /**
     * Updates the pin history in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PinHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pinHistory the pin history
     * @return the pin history that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PinHistory updatePinHistory(com.alepo.se.crm.subscriber.model.PinHistory pinHistory)
    {
        return _pinHistoryLocalService.updatePinHistory(pinHistory);
    }


    @Override
    public PinHistoryLocalService getWrappedService()
    {
        return _pinHistoryLocalService;
    }


    @Override
    public void setWrappedService(PinHistoryLocalService pinHistoryLocalService)
    {
        _pinHistoryLocalService = pinHistoryLocalService;
    }

    private PinHistoryLocalService _pinHistoryLocalService;
}