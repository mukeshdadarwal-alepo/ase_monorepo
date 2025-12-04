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
 * Provides a wrapper for {@link TroubleTicketCategoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketCategoryLocalService
 * @generated
 */
public class TroubleTicketCategoryLocalServiceWrapper implements ServiceWrapper<TroubleTicketCategoryLocalService>, TroubleTicketCategoryLocalService
{

    public TroubleTicketCategoryLocalServiceWrapper(TroubleTicketCategoryLocalService troubleTicketCategoryLocalService)
    {
        _troubleTicketCategoryLocalService = troubleTicketCategoryLocalService;
    }


    /**
     * Adds the trouble ticket category to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketCategory the trouble ticket category
     * @return the trouble ticket category that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory addTroubleTicketCategory(
            com.alepo.se.crm.tt.model.TroubleTicketCategory troubleTicketCategory)
    {
        return _troubleTicketCategoryLocalService.addTroubleTicketCategory(troubleTicketCategory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketCategoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble ticket category with the primary key. Does not add the
     * trouble ticket category to the database.
     *
     * @param ttCategoryIndex the primary key for the new trouble ticket category
     * @return the new trouble ticket category
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory createTroubleTicketCategory(long ttCategoryIndex)
    {
        return _troubleTicketCategoryLocalService.createTroubleTicketCategory(ttCategoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketCategoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the trouble ticket category with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category that was removed
     * @throws PortalException if a trouble ticket category with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory deleteTroubleTicketCategory(long ttCategoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketCategoryLocalService.deleteTroubleTicketCategory(ttCategoryIndex);
    }


    /**
     * Deletes the trouble ticket category from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketCategory the trouble ticket category
     * @return the trouble ticket category that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory deleteTroubleTicketCategory(
            com.alepo.se.crm.tt.model.TroubleTicketCategory troubleTicketCategory)
    {
        return _troubleTicketCategoryLocalService.deleteTroubleTicketCategory(troubleTicketCategory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _troubleTicketCategoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _troubleTicketCategoryLocalService.dynamicQuery();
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
        return _troubleTicketCategoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryModelImpl</code>.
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
        return _troubleTicketCategoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryModelImpl</code>.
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
        return _troubleTicketCategoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _troubleTicketCategoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _troubleTicketCategoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory fetchTroubleTicketCategory(long ttCategoryIndex)
    {
        return _troubleTicketCategoryLocalService.fetchTroubleTicketCategory(ttCategoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _troubleTicketCategoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _troubleTicketCategoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _troubleTicketCategoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketCategoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the trouble ticket categories.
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of trouble ticket categories
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketCategory> getTroubleTicketCategories(int start, int end)
    {
        return _troubleTicketCategoryLocalService.getTroubleTicketCategories(start, end);
    }


    /**
     * Returns the number of trouble ticket categories.
     *
     * @return the number of trouble ticket categories
     */
    @Override
    public int getTroubleTicketCategoriesCount()
    {
        return _troubleTicketCategoryLocalService.getTroubleTicketCategoriesCount();
    }


    /**
     * Returns the trouble ticket category with the primary key.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category
     * @throws PortalException if a trouble ticket category with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory getTroubleTicketCategory(long ttCategoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketCategoryLocalService.getTroubleTicketCategory(ttCategoryIndex);
    }


    /**
     * Retrieves the TroubleTicketCategory object based on the trouble ticket category
     * name provided. If the category name does not exist in the system, a SystemException
     * is thrown.
     *
     * @param ttCategoryName The name of the trouble ticket category to retrieve.
     * @return The TroubleTicketCategory object corresponding to the provided category
     *         name.
     * @throws SystemException if the trouble ticket category name is not found or if
     *             there is a database access error. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory getTroubleTicketCategory(String ttCategoryName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketCategoryLocalService.getTroubleTicketCategory(ttCategoryName);
    }


    /**
     * Updates the trouble ticket category in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketCategoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketCategory the trouble ticket category
     * @return the trouble ticket category that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketCategory updateTroubleTicketCategory(
            com.alepo.se.crm.tt.model.TroubleTicketCategory troubleTicketCategory)
    {
        return _troubleTicketCategoryLocalService.updateTroubleTicketCategory(troubleTicketCategory);
    }


    @Override
    public TroubleTicketCategoryLocalService getWrappedService()
    {
        return _troubleTicketCategoryLocalService;
    }


    @Override
    public void setWrappedService(TroubleTicketCategoryLocalService troubleTicketCategoryLocalService)
    {
        _troubleTicketCategoryLocalService = troubleTicketCategoryLocalService;
    }

    private TroubleTicketCategoryLocalService _troubleTicketCategoryLocalService;
}