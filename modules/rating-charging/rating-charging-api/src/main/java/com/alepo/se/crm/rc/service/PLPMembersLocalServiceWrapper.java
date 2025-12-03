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
 * Provides a wrapper for {@link PLPMembersLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PLPMembersLocalService
 * @generated
 */
public class PLPMembersLocalServiceWrapper implements PLPMembersLocalService, ServiceWrapper<PLPMembersLocalService>
{

    public PLPMembersLocalServiceWrapper(PLPMembersLocalService plpMembersLocalService)
    {
        _plpMembersLocalService = plpMembersLocalService;
    }


    /**
     * Adds the plp members to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PLPMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param plpMembers the plp members
     * @return the plp members that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.PLPMembers addPLPMembers(com.alepo.se.crm.rc.model.PLPMembers plpMembers)
    {
        return _plpMembersLocalService.addPLPMembers(plpMembers);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _plpMembersLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new plp members with the primary key. Does not add the plp members to the
     * database.
     *
     * @param plpMembersPK the primary key for the new plp members
     * @return the new plp members
     */
    @Override
    public com.alepo.se.crm.rc.model.PLPMembers createPLPMembers(com.alepo.se.crm.rc.service.persistence.PLPMembersPK plpMembersPK)
    {
        return _plpMembersLocalService.createPLPMembers(plpMembersPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _plpMembersLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the plp members from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PLPMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param plpMembers the plp members
     * @return the plp members that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.PLPMembers deletePLPMembers(com.alepo.se.crm.rc.model.PLPMembers plpMembers)
    {
        return _plpMembersLocalService.deletePLPMembers(plpMembers);
    }


    /**
     * Deletes the plp members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PLPMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members that was removed
     * @throws PortalException if a plp members with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.PLPMembers deletePLPMembers(com.alepo.se.crm.rc.service.persistence.PLPMembersPK plpMembersPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _plpMembersLocalService.deletePLPMembers(plpMembersPK);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _plpMembersLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _plpMembersLocalService.dynamicQuery();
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
        return _plpMembersLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.PLPMembersModelImpl</code>.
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
        return _plpMembersLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.PLPMembersModelImpl</code>.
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
        return _plpMembersLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _plpMembersLocalService.dynamicQueryCount(dynamicQuery);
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
        return _plpMembersLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.PLPMembers fetchPLPMembers(com.alepo.se.crm.rc.service.persistence.PLPMembersPK plpMembersPK)
    {
        return _plpMembersLocalService.fetchPLPMembers(plpMembersPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _plpMembersLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _plpMembersLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _plpMembersLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _plpMembersLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the plp members with the primary key.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members
     * @throws PortalException if a plp members with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.PLPMembers getPLPMembers(com.alepo.se.crm.rc.service.persistence.PLPMembersPK plpMembersPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _plpMembersLocalService.getPLPMembers(plpMembersPK);
    }


    /**
     * Returns a range of all the plp memberses.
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
     * <code>com.alepo.se.crm.rc.model.impl.PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @return the range of plp memberses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.PLPMembers> getPLPMemberses(int start, int end)
    {
        return _plpMembersLocalService.getPLPMemberses(start, end);
    }


    /**
     * Returns the number of plp memberses.
     *
     * @return the number of plp memberses
     */
    @Override
    public int getPLPMembersesCount()
    {
        return _plpMembersLocalService.getPLPMembersesCount();
    }


    /**
     * Updates the plp members in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PLPMembersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param plpMembers the plp members
     * @return the plp members that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.PLPMembers updatePLPMembers(com.alepo.se.crm.rc.model.PLPMembers plpMembers)
    {
        return _plpMembersLocalService.updatePLPMembers(plpMembers);
    }


    @Override
    public PLPMembersLocalService getWrappedService()
    {
        return _plpMembersLocalService;
    }


    @Override
    public void setWrappedService(PLPMembersLocalService plpMembersLocalService)
    {
        _plpMembersLocalService = plpMembersLocalService;
    }

    private PLPMembersLocalService _plpMembersLocalService;
}