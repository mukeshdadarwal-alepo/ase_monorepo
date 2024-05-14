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
package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ChargeableEventLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ChargeableEventLocalService
 * @generated
 */
public class ChargeableEventLocalServiceWrapper implements ChargeableEventLocalService, ServiceWrapper<ChargeableEventLocalService>
{

    public ChargeableEventLocalServiceWrapper(ChargeableEventLocalService chargeableEventLocalService)
    {
        _chargeableEventLocalService = chargeableEventLocalService;
    }


    /**
     * Adds the chargeable event to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargeableEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargeableEvent the chargeable event
     * @return the chargeable event that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.ChargeableEvent addChargeableEvent(com.alepo.se.crm.rc.model.ChargeableEvent chargeableEvent)
    {
        return _chargeableEventLocalService.addChargeableEvent(chargeableEvent);
    }


    /**
     * Creates a new chargeable event with the primary key. Does not add the chargeable
     * event to the database.
     *
     * @param chargeableEventIndex the primary key for the new chargeable event
     * @return the new chargeable event
     */
    @Override
    public com.alepo.se.crm.rc.model.ChargeableEvent createChargeableEvent(long chargeableEventIndex)
    {
        return _chargeableEventLocalService.createChargeableEvent(chargeableEventIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargeableEventLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the chargeable event from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargeableEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargeableEvent the chargeable event
     * @return the chargeable event that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.ChargeableEvent deleteChargeableEvent(com.alepo.se.crm.rc.model.ChargeableEvent chargeableEvent)
    {
        return _chargeableEventLocalService.deleteChargeableEvent(chargeableEvent);
    }


    /**
     * Deletes the chargeable event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargeableEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event that was removed
     * @throws PortalException if a chargeable event with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.ChargeableEvent deleteChargeableEvent(long chargeableEventIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargeableEventLocalService.deleteChargeableEvent(chargeableEventIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargeableEventLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _chargeableEventLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _chargeableEventLocalService.dynamicQuery();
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
        return _chargeableEventLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.ChargeableEventModelImpl</code>.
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
        return _chargeableEventLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.ChargeableEventModelImpl</code>.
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
        return _chargeableEventLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _chargeableEventLocalService.dynamicQueryCount(dynamicQuery);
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
        return _chargeableEventLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.ChargeableEvent fetchChargeableEvent(long chargeableEventIndex)
    {
        return _chargeableEventLocalService.fetchChargeableEvent(chargeableEventIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _chargeableEventLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the chargeable event with the primary key.
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event
     * @throws PortalException if a chargeable event with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.ChargeableEvent getChargeableEvent(long chargeableEventIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargeableEventLocalService.getChargeableEvent(chargeableEventIndex);
    }


    /**
     * Returns a range of all the chargeable events.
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
     * <code>com.alepo.se.crm.rc.model.impl.ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @return the range of chargeable events
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.ChargeableEvent> getChargeableEvents(int start, int end)
    {
        return _chargeableEventLocalService.getChargeableEvents(start, end);
    }


    /**
     * Returns the number of chargeable events.
     *
     * @return the number of chargeable events
     */
    @Override
    public int getChargeableEventsCount()
    {
        return _chargeableEventLocalService.getChargeableEventsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _chargeableEventLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _chargeableEventLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargeableEventLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the chargeable event in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargeableEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargeableEvent the chargeable event
     * @return the chargeable event that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.ChargeableEvent updateChargeableEvent(com.alepo.se.crm.rc.model.ChargeableEvent chargeableEvent)
    {
        return _chargeableEventLocalService.updateChargeableEvent(chargeableEvent);
    }


    @Override
    public ChargeableEventLocalService getWrappedService()
    {
        return _chargeableEventLocalService;
    }


    @Override
    public void setWrappedService(ChargeableEventLocalService chargeableEventLocalService)
    {
        _chargeableEventLocalService = chargeableEventLocalService;
    }

    private ChargeableEventLocalService _chargeableEventLocalService;
}