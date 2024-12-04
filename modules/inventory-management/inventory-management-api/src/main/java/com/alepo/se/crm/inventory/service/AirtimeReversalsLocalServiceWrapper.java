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
 * Provides a wrapper for {@link AirtimeReversalsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeReversalsLocalService
 * @generated
 */
public class AirtimeReversalsLocalServiceWrapper implements AirtimeReversalsLocalService, ServiceWrapper<AirtimeReversalsLocalService>
{

    public AirtimeReversalsLocalServiceWrapper(AirtimeReversalsLocalService airtimeReversalsLocalService)
    {
        _airtimeReversalsLocalService = airtimeReversalsLocalService;
    }


    /**
     * Adds the airtime reversals to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversals the airtime reversals
     * @return the airtime reversals that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals addAirtimeReversals(com.alepo.se.crm.inventory.model.AirtimeReversals airtimeReversals)
    {
        return _airtimeReversalsLocalService.addAirtimeReversals(airtimeReversals);
    }


    /**
     * Creates a new airtime reversals with the primary key. Does not add the airtime
     * reversals to the database.
     *
     * @param airtimeReversalIndex the primary key for the new airtime reversals
     * @return the new airtime reversals
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals createAirtimeReversals(long airtimeReversalIndex)
    {
        return _airtimeReversalsLocalService.createAirtimeReversals(airtimeReversalIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeReversalsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the airtime reversals from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversals the airtime reversals
     * @return the airtime reversals that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals deleteAirtimeReversals(
            com.alepo.se.crm.inventory.model.AirtimeReversals airtimeReversals)
    {
        return _airtimeReversalsLocalService.deleteAirtimeReversals(airtimeReversals);
    }


    /**
     * Deletes the airtime reversals with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals that was removed
     * @throws PortalException if a airtime reversals with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals deleteAirtimeReversals(long airtimeReversalIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeReversalsLocalService.deleteAirtimeReversals(airtimeReversalIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeReversalsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _airtimeReversalsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _airtimeReversalsLocalService.dynamicQuery();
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
        return _airtimeReversalsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeReversalsModelImpl</code>.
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
        return _airtimeReversalsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeReversalsModelImpl</code>.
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
        return _airtimeReversalsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _airtimeReversalsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _airtimeReversalsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals fetchAirtimeReversals(long airtimeReversalIndex)
    {
        return _airtimeReversalsLocalService.fetchAirtimeReversals(airtimeReversalIndex);
    }


    /**
     * Retrieves the AirtimeReversals entity associated with the specified dispatch order
     * detail index.
     *
     * @param index The index of the dispatch order detail to fetch the corresponding
     *            AirtimeReversals entity.
     * @return The AirtimeReversals entity if found, otherwise null. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals fetchBydispatchOrderDetailIndex(long index)
    {
        return _airtimeReversalsLocalService.fetchBydispatchOrderDetailIndex(index);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _airtimeReversalsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the airtime reversals with the primary key.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals
     * @throws PortalException if a airtime reversals with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals getAirtimeReversals(long airtimeReversalIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeReversalsLocalService.getAirtimeReversals(airtimeReversalIndex);
    }


    /**
     * Returns a range of all the airtime reversalses.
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of airtime reversalses
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.AirtimeReversals> getAirtimeReversalses(int start, int end)
    {
        return _airtimeReversalsLocalService.getAirtimeReversalses(start, end);
    }


    /**
     * Returns the number of airtime reversalses.
     *
     * @return the number of airtime reversalses
     */
    @Override
    public int getAirtimeReversalsesCount()
    {
        return _airtimeReversalsLocalService.getAirtimeReversalsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _airtimeReversalsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _airtimeReversalsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeReversalsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the airtime reversals in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeReversalsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversals the airtime reversals
     * @return the airtime reversals that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeReversals updateAirtimeReversals(
            com.alepo.se.crm.inventory.model.AirtimeReversals airtimeReversals)
    {
        return _airtimeReversalsLocalService.updateAirtimeReversals(airtimeReversals);
    }


    @Override
    public AirtimeReversalsLocalService getWrappedService()
    {
        return _airtimeReversalsLocalService;
    }


    @Override
    public void setWrappedService(AirtimeReversalsLocalService airtimeReversalsLocalService)
    {
        _airtimeReversalsLocalService = airtimeReversalsLocalService;
    }

    private AirtimeReversalsLocalService _airtimeReversalsLocalService;
}