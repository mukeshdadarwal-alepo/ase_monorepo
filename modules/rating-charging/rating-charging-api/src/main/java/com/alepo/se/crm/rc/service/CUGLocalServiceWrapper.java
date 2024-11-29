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
 * Provides a wrapper for {@link CUGLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CUGLocalService
 * @generated
 */
public class CUGLocalServiceWrapper implements CUGLocalService, ServiceWrapper<CUGLocalService>
{

    public CUGLocalServiceWrapper(CUGLocalService cugLocalService)
    {
        _cugLocalService = cugLocalService;
    }


    /**
     * Adds the cug to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param cug the cug
     * @return the cug that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.CUG addCUG(com.alepo.se.crm.rc.model.CUG cug)
    {
        return _cugLocalService.addCUG(cug);
    }


    /**
     * Creates a new cug with the primary key. Does not add the cug to the database.
     *
     * @param cugId the primary key for the new cug
     * @return the new cug
     */
    @Override
    public com.alepo.se.crm.rc.model.CUG createCUG(String cugId)
    {
        return _cugLocalService.createCUG(cugId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the cug from the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param cug the cug
     * @return the cug that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.CUG deleteCUG(com.alepo.se.crm.rc.model.CUG cug) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _cugLocalService.deleteCUG(cug);
    }


    /**
     * Deletes the cug with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugId the primary key of the cug
     * @return the cug that was removed
     * @throws PortalException if a cug with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.CUG deleteCUG(String cugId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugLocalService.deleteCUG(cugId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _cugLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _cugLocalService.dynamicQuery();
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
        return _cugLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGModelImpl</code>.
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
        return _cugLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGModelImpl</code>.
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
        return _cugLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _cugLocalService.dynamicQueryCount(dynamicQuery);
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
        return _cugLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.CUG fetchCUG(String cugId)
    {
        return _cugLocalService.fetchCUG(cugId);
    }


    /**
     * Returns the cug with the primary key.
     *
     * @param cugId the primary key of the cug
     * @return the cug
     * @throws PortalException if a cug with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.CUG getCUG(String cugId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugLocalService.getCUG(cugId);
    }


    /**
     * Returns a range of all the cugs.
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cugs
     * @param end the upper bound of the range of cugs (not inclusive)
     * @return the range of cugs
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.CUG> getCUGs(int start, int end)
    {
        return _cugLocalService.getCUGs(start, end);
    }


    /**
     * Returns the number of cugs.
     *
     * @return the number of cugs
     */
    @Override
    public int getCUGsCount()
    {
        return _cugLocalService.getCUGsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _cugLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves an authentication token for the CUG (Closed User Group) identified by the
     * given ID.
     *
     * @param cugId The unique identifier of the CUG for which to retrieve the token.
     * @return A string representing the authentication token.
     * @throws PortalException if the CUG cannot be found or accessed.
     * @throws SystemException if a system-level error occurs during token
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public String getToken(String cugId)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _cugLocalService.getToken(cugId);
    }


    /**
     * Updates the cug in the database or adds it if it does not yet exist. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param cug the cug
     * @return the cug that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.CUG updateCUG(com.alepo.se.crm.rc.model.CUG cug)
    {
        return _cugLocalService.updateCUG(cug);
    }


    @Override
    public CUGLocalService getWrappedService()
    {
        return _cugLocalService;
    }


    @Override
    public void setWrappedService(CUGLocalService cugLocalService)
    {
        _cugLocalService = cugLocalService;
    }

    private CUGLocalService _cugLocalService;
}