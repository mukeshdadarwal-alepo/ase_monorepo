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
 * Provides a wrapper for {@link CUGMembersLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CUGMembersLocalService
 * @generated
 */
public class CUGMembersLocalServiceWrapper implements CUGMembersLocalService, ServiceWrapper<CUGMembersLocalService>
{

    public CUGMembersLocalServiceWrapper(CUGMembersLocalService cugMembersLocalService)
    {
        _cugMembersLocalService = cugMembersLocalService;
    }


    /**
     * Adds the cug members to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembers the cug members
     * @return the cug members that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.CUGMembers addCUGMembers(com.alepo.se.crm.rc.model.CUGMembers cugMembers)
    {
        return _cugMembersLocalService.addCUGMembers(cugMembers);
    }


    /**
     * Creates a new cug members with the primary key. Does not add the cug members to the
     * database.
     *
     * @param cugMembersPK the primary key for the new cug members
     * @return the new cug members
     */
    @Override
    public com.alepo.se.crm.rc.model.CUGMembers createCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK)
    {
        return _cugMembersLocalService.createCUGMembers(cugMembersPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugMembersLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the cug members from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembers the cug members
     * @return the cug members that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.CUGMembers deleteCUGMembers(com.alepo.se.crm.rc.model.CUGMembers cugMembers)
    {
        return _cugMembersLocalService.deleteCUGMembers(cugMembers);
    }


    /**
     * Deletes the cug members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members that was removed
     * @throws PortalException if a cug members with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.CUGMembers deleteCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugMembersLocalService.deleteCUGMembers(cugMembersPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugMembersLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _cugMembersLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _cugMembersLocalService.dynamicQuery();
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
        return _cugMembersLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGMembersModelImpl</code>.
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
        return _cugMembersLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGMembersModelImpl</code>.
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
        return _cugMembersLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _cugMembersLocalService.dynamicQueryCount(dynamicQuery);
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
        return _cugMembersLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.CUGMembers fetchCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK)
    {
        return _cugMembersLocalService.fetchCUGMembers(cugMembersPK);
    }


    /**
     * Returns the cug members with the primary key.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members
     * @throws PortalException if a cug members with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.CUGMembers getCUGMembers(com.alepo.se.crm.rc.service.persistence.CUGMembersPK cugMembersPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugMembersLocalService.getCUGMembers(cugMembersPK);
    }


    /**
     * Returns a range of all the cug memberses.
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
     * <code>com.alepo.se.crm.rc.model.impl.CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of cug memberses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.CUGMembers> getCUGMemberses(int start, int end)
    {
        return _cugMembersLocalService.getCUGMemberses(start, end);
    }


    /**
     * Returns the number of cug memberses.
     *
     * @return the number of cug memberses
     */
    @Override
    public int getCUGMembersesCount()
    {
        return _cugMembersLocalService.getCUGMembersesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _cugMembersLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cugMembersLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the cug members in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CUGMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cugMembers the cug members
     * @return the cug members that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.CUGMembers updateCUGMembers(com.alepo.se.crm.rc.model.CUGMembers cugMembers)
    {
        return _cugMembersLocalService.updateCUGMembers(cugMembers);
    }


    @Override
    public CUGMembersLocalService getWrappedService()
    {
        return _cugMembersLocalService;
    }


    @Override
    public void setWrappedService(CUGMembersLocalService cugMembersLocalService)
    {
        _cugMembersLocalService = cugMembersLocalService;
    }

    private CUGMembersLocalService _cugMembersLocalService;
}