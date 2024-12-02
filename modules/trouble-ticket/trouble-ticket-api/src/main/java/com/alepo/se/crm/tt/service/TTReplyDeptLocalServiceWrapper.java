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
 * Provides a wrapper for {@link TTReplyDeptLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TTReplyDeptLocalService
 * @generated
 */
public class TTReplyDeptLocalServiceWrapper implements ServiceWrapper<TTReplyDeptLocalService>, TTReplyDeptLocalService
{

    public TTReplyDeptLocalServiceWrapper(TTReplyDeptLocalService ttReplyDeptLocalService)
    {
        _ttReplyDeptLocalService = ttReplyDeptLocalService;
    }


    /**
     * Adds the tt reply dept to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTReplyDeptLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttReplyDept the tt reply dept
     * @return the tt reply dept that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.TTReplyDept addTTReplyDept(com.alepo.se.crm.tt.model.TTReplyDept ttReplyDept)
    {
        return _ttReplyDeptLocalService.addTTReplyDept(ttReplyDept);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttReplyDeptLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tt reply dept with the primary key. Does not add the tt reply dept to
     * the database.
     *
     * @param ttReplyDeptIndex the primary key for the new tt reply dept
     * @return the new tt reply dept
     */
    @Override
    public com.alepo.se.crm.tt.model.TTReplyDept createTTReplyDept(long ttReplyDeptIndex)
    {
        return _ttReplyDeptLocalService.createTTReplyDept(ttReplyDeptIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttReplyDeptLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tt reply dept with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTReplyDeptLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept that was removed
     * @throws PortalException if a tt reply dept with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TTReplyDept deleteTTReplyDept(long ttReplyDeptIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttReplyDeptLocalService.deleteTTReplyDept(ttReplyDeptIndex);
    }


    /**
     * Deletes the tt reply dept from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTReplyDeptLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttReplyDept the tt reply dept
     * @return the tt reply dept that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.TTReplyDept deleteTTReplyDept(com.alepo.se.crm.tt.model.TTReplyDept ttReplyDept)
    {
        return _ttReplyDeptLocalService.deleteTTReplyDept(ttReplyDept);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _ttReplyDeptLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _ttReplyDeptLocalService.dynamicQuery();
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
        return _ttReplyDeptLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.TTReplyDeptModelImpl</code>.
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
        return _ttReplyDeptLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.TTReplyDeptModelImpl</code>.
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
        return _ttReplyDeptLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _ttReplyDeptLocalService.dynamicQueryCount(dynamicQuery);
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
        return _ttReplyDeptLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TTReplyDept fetchTTReplyDept(long ttReplyDeptIndex)
    {
        return _ttReplyDeptLocalService.fetchTTReplyDept(ttReplyDeptIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _ttReplyDeptLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _ttReplyDeptLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _ttReplyDeptLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttReplyDeptLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the tt reply dept with the primary key.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept
     * @throws PortalException if a tt reply dept with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TTReplyDept getTTReplyDept(long ttReplyDeptIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ttReplyDeptLocalService.getTTReplyDept(ttReplyDeptIndex);
    }


    /**
     * Retrieves a list of TTReplyDept entities associated with the given standard reply
     * index.
     *
     * @param ttStandardReplyIndex The index of the standard reply used to filter
     *            TTReplyDept entities.
     * @return A list of TTReplyDept entities that match the given standard reply index.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TTReplyDept> getTTReplyDeptByStandardReplyIndex(long ttStandardReplyIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ttReplyDeptLocalService.getTTReplyDeptByStandardReplyIndex(ttStandardReplyIndex);
    }


    /**
     * Returns a range of all the tt reply depts.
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
     * <code>com.alepo.se.crm.tt.model.impl.TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of tt reply depts
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TTReplyDept> getTTReplyDepts(int start, int end)
    {
        return _ttReplyDeptLocalService.getTTReplyDepts(start, end);
    }


    /**
     * Returns the number of tt reply depts.
     *
     * @return the number of tt reply depts
     */
    @Override
    public int getTTReplyDeptsCount()
    {
        return _ttReplyDeptLocalService.getTTReplyDeptsCount();
    }


    /**
     * Updates the tt reply dept in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TTReplyDeptLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ttReplyDept the tt reply dept
     * @return the tt reply dept that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.TTReplyDept updateTTReplyDept(com.alepo.se.crm.tt.model.TTReplyDept ttReplyDept)
    {
        return _ttReplyDeptLocalService.updateTTReplyDept(ttReplyDept);
    }


    @Override
    public TTReplyDeptLocalService getWrappedService()
    {
        return _ttReplyDeptLocalService;
    }


    @Override
    public void setWrappedService(TTReplyDeptLocalService ttReplyDeptLocalService)
    {
        _ttReplyDeptLocalService = ttReplyDeptLocalService;
    }

    private TTReplyDeptLocalService _ttReplyDeptLocalService;
}