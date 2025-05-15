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
 * Provides a wrapper for {@link TroubleTicketSubcategoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketSubcategoryLocalService
 * @generated
 */
public class TroubleTicketSubcategoryLocalServiceWrapper
        implements
            ServiceWrapper<TroubleTicketSubcategoryLocalService>,
            TroubleTicketSubcategoryLocalService
{

    public TroubleTicketSubcategoryLocalServiceWrapper(TroubleTicketSubcategoryLocalService troubleTicketSubcategoryLocalService)
    {
        _troubleTicketSubcategoryLocalService = troubleTicketSubcategoryLocalService;
    }


    /**
     * Adds the trouble ticket subcategory to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketSubcategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketSubcategory the trouble ticket subcategory
     * @return the trouble ticket subcategory that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory addTroubleTicketSubcategory(
            com.alepo.se.crm.tt.model.TroubleTicketSubcategory troubleTicketSubcategory)
    {
        return _troubleTicketSubcategoryLocalService.addTroubleTicketSubcategory(troubleTicketSubcategory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketSubcategoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble ticket subcategory with the primary key. Does not add the
     * trouble ticket subcategory to the database.
     *
     * @param ttSubcategoryIndex the primary key for the new trouble ticket subcategory
     * @return the new trouble ticket subcategory
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory createTroubleTicketSubcategory(long ttSubcategoryIndex)
    {
        return _troubleTicketSubcategoryLocalService.createTroubleTicketSubcategory(ttSubcategoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketSubcategoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the trouble ticket subcategory with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketSubcategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory that was removed
     * @throws PortalException if a trouble ticket subcategory with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory deleteTroubleTicketSubcategory(long ttSubcategoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketSubcategoryLocalService.deleteTroubleTicketSubcategory(ttSubcategoryIndex);
    }


    /**
     * Deletes the trouble ticket subcategory from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketSubcategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketSubcategory the trouble ticket subcategory
     * @return the trouble ticket subcategory that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory deleteTroubleTicketSubcategory(
            com.alepo.se.crm.tt.model.TroubleTicketSubcategory troubleTicketSubcategory)
    {
        return _troubleTicketSubcategoryLocalService.deleteTroubleTicketSubcategory(troubleTicketSubcategory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _troubleTicketSubcategoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _troubleTicketSubcategoryLocalService.dynamicQuery();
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
        return _troubleTicketSubcategoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketSubcategoryModelImpl</code>.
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
        return _troubleTicketSubcategoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketSubcategoryModelImpl</code>.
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
        return _troubleTicketSubcategoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _troubleTicketSubcategoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _troubleTicketSubcategoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory fetchTroubleTicketSubcategory(long ttSubcategoryIndex)
    {
        return _troubleTicketSubcategoryLocalService.fetchTroubleTicketSubcategory(ttSubcategoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _troubleTicketSubcategoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _troubleTicketSubcategoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _troubleTicketSubcategoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketSubcategoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the trouble ticket subcategories.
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @return the range of trouble ticket subcategories
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketSubcategory> getTroubleTicketSubcategories(int start, int end)
    {
        return _troubleTicketSubcategoryLocalService.getTroubleTicketSubcategories(start, end);
    }


    /**
     * Returns the number of trouble ticket subcategories.
     *
     * @return the number of trouble ticket subcategories
     */
    @Override
    public int getTroubleTicketSubcategoriesCount()
    {
        return _troubleTicketSubcategoryLocalService.getTroubleTicketSubcategoriesCount();
    }


    /**
     * Returns the trouble ticket subcategory with the primary key.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory
     * @throws PortalException if a trouble ticket subcategory with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory getTroubleTicketSubcategory(long ttSubcategoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketSubcategoryLocalService.getTroubleTicketSubcategory(ttSubcategoryIndex);
    }


    /**
     * Retrieves the TroubleTicketSubcategory object associated with the given subcategory
     * name.
     *
     * @param ttSubcategoryName The name of the trouble ticket subcategory to retrieve.
     * @return The TroubleTicketSubcategory object if found, otherwise null.
     * @throws SystemException if there is an error accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory getTroubleTicketSubcategory(String ttSubcategoryName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketSubcategoryLocalService.getTroubleTicketSubcategory(ttSubcategoryName);
    }


    /**
     * Updates the trouble ticket subcategory in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketSubcategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketSubcategory the trouble ticket subcategory
     * @return the trouble ticket subcategory that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketSubcategory updateTroubleTicketSubcategory(
            com.alepo.se.crm.tt.model.TroubleTicketSubcategory troubleTicketSubcategory)
    {
        return _troubleTicketSubcategoryLocalService.updateTroubleTicketSubcategory(troubleTicketSubcategory);
    }


    @Override
    public TroubleTicketSubcategoryLocalService getWrappedService()
    {
        return _troubleTicketSubcategoryLocalService;
    }


    @Override
    public void setWrappedService(TroubleTicketSubcategoryLocalService troubleTicketSubcategoryLocalService)
    {
        _troubleTicketSubcategoryLocalService = troubleTicketSubcategoryLocalService;
    }

    private TroubleTicketSubcategoryLocalService _troubleTicketSubcategoryLocalService;
}