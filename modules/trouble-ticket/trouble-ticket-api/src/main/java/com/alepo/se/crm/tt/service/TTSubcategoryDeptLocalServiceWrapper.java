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
 * Provides a wrapper for {@link TTSubcategoryDeptLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDeptLocalService
 * @generated
 */
public class TTSubcategoryDeptLocalServiceWrapper implements ServiceWrapper<TTSubcategoryDeptLocalService>, TTSubcategoryDeptLocalService
{

    public TTSubcategoryDeptLocalServiceWrapper(TTSubcategoryDeptLocalService ttSubcategoryDeptLocalService)
    {
        _ttSubcategoryDeptLocalService = ttSubcategoryDeptLocalService;
    }


    /**
     * Adds the tt subcategory dept to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDept the tt subcategory dept
     * @return the tt subcategory dept that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.TTSubcategoryDept addTTSubcategoryDept(com.alepo.se.crm.tt.model.TTSubcategoryDept ttSubcategoryDept)
    {
        return _ttSubcategoryDeptLocalService.addTTSubcategoryDept(ttSubcategoryDept);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttSubcategoryDeptLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tt subcategory dept with the primary key. Does not add the tt
     * subcategory dept to the database.
     *
     * @param ttSubcategoryDeptIndex the primary key for the new tt subcategory dept
     * @return the new tt subcategory dept
     */
    @Override
    public com.alepo.se.crm.tt.model.TTSubcategoryDept createTTSubcategoryDept(long ttSubcategoryDeptIndex)
    {
        return _ttSubcategoryDeptLocalService.createTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttSubcategoryDeptLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tt subcategory dept with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept that was removed
     * @throws PortalException if a tt subcategory dept with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.tt.model.TTSubcategoryDept deleteTTSubcategoryDept(long ttSubcategoryDeptIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttSubcategoryDeptLocalService.deleteTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * Deletes the tt subcategory dept from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDept the tt subcategory dept
     * @return the tt subcategory dept that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.TTSubcategoryDept deleteTTSubcategoryDept(com.alepo.se.crm.tt.model.TTSubcategoryDept ttSubcategoryDept)
    {
        return _ttSubcategoryDeptLocalService.deleteTTSubcategoryDept(ttSubcategoryDept);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _ttSubcategoryDeptLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _ttSubcategoryDeptLocalService.dynamicQuery();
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
        return _ttSubcategoryDeptLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptModelImpl</code>.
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
        return _ttSubcategoryDeptLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptModelImpl</code>.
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
        return _ttSubcategoryDeptLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _ttSubcategoryDeptLocalService.dynamicQueryCount(dynamicQuery);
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
        return _ttSubcategoryDeptLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TTSubcategoryDept fetchTTSubcategoryDept(long ttSubcategoryDeptIndex)
    {
        return _ttSubcategoryDeptLocalService.fetchTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * Retrieves a list of TTSubcategoryDept entities associated with a specific category
     * department.
     *
     * @param categoryIndex The index of the category department to search for.
     * @return A list of TTSubcategoryDept entities that belong to the specified category
     *         department.
     * @throws SystemException if there is an error accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TTSubcategoryDept> findByCategoryDepartment(long categoryIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ttSubcategoryDeptLocalService.findByCategoryDepartment(categoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _ttSubcategoryDeptLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _ttSubcategoryDeptLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _ttSubcategoryDeptLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttSubcategoryDeptLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Fetches a list of TTSubcategoryDept entities based on the subcategory index
     * provided.
     *
     * @param subcategoryIndex The index of the subcategory for which departments are to
     *            be retrieved.
     * @return A list of TTSubcategoryDept entities related to the given subcategory
     *         index.
     * @throws SystemException if there is a problem with the data access
     *             layer. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TTSubcategoryDept> getSubcategoryDept(long subcategoryIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ttSubcategoryDeptLocalService.getSubcategoryDept(subcategoryIndex);
    }


    /**
     * Returns the tt subcategory dept with the primary key.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept
     * @throws PortalException if a tt subcategory dept with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.tt.model.TTSubcategoryDept getTTSubcategoryDept(long ttSubcategoryDeptIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttSubcategoryDeptLocalService.getTTSubcategoryDept(ttSubcategoryDeptIndex);
    }


    /**
     * Returns a range of all the tt subcategory depts.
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
     * <code>com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of tt subcategory depts
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TTSubcategoryDept> getTTSubcategoryDepts(int start, int end)
    {
        return _ttSubcategoryDeptLocalService.getTTSubcategoryDepts(start, end);
    }


    /**
     * Returns the number of tt subcategory depts.
     *
     * @return the number of tt subcategory depts
     */
    @Override
    public int getTTSubcategoryDeptsCount()
    {
        return _ttSubcategoryDeptLocalService.getTTSubcategoryDeptsCount();
    }


    /**
     * Updates the tt subcategory dept in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTSubcategoryDeptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttSubcategoryDept the tt subcategory dept
     * @return the tt subcategory dept that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.TTSubcategoryDept updateTTSubcategoryDept(com.alepo.se.crm.tt.model.TTSubcategoryDept ttSubcategoryDept)
    {
        return _ttSubcategoryDeptLocalService.updateTTSubcategoryDept(ttSubcategoryDept);
    }


    @Override
    public TTSubcategoryDeptLocalService getWrappedService()
    {
        return _ttSubcategoryDeptLocalService;
    }


    @Override
    public void setWrappedService(TTSubcategoryDeptLocalService ttSubcategoryDeptLocalService)
    {
        _ttSubcategoryDeptLocalService = ttSubcategoryDeptLocalService;
    }

    private TTSubcategoryDeptLocalService _ttSubcategoryDeptLocalService;
}