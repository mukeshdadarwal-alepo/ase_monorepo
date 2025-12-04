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
 * Provides a wrapper for {@link HolidayPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see HolidayPolicyLocalService
 * @generated
 */
public class HolidayPolicyLocalServiceWrapper implements HolidayPolicyLocalService, ServiceWrapper<HolidayPolicyLocalService>
{

    public HolidayPolicyLocalServiceWrapper(HolidayPolicyLocalService holidayPolicyLocalService)
    {
        _holidayPolicyLocalService = holidayPolicyLocalService;
    }


    /**
     * Adds the holiday policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect HolidayPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param holidayPolicy the holiday policy
     * @return the holiday policy that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.HolidayPolicy addHolidayPolicy(com.alepo.se.crm.rc.model.HolidayPolicy holidayPolicy)
    {
        return _holidayPolicyLocalService.addHolidayPolicy(holidayPolicy);
    }


    /**
     * Creates a new holiday policy with the primary key. Does not add the holiday policy
     * to the database.
     *
     * @param holidayPolicyIndex the primary key for the new holiday policy
     * @return the new holiday policy
     */
    @Override
    public com.alepo.se.crm.rc.model.HolidayPolicy createHolidayPolicy(long holidayPolicyIndex)
    {
        return _holidayPolicyLocalService.createHolidayPolicy(holidayPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _holidayPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the holiday policy from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect HolidayPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param holidayPolicy the holiday policy
     * @return the holiday policy that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.HolidayPolicy deleteHolidayPolicy(com.alepo.se.crm.rc.model.HolidayPolicy holidayPolicy)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _holidayPolicyLocalService.deleteHolidayPolicy(holidayPolicy);
    }


    /**
     * Deletes the holiday policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect HolidayPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy that was removed
     * @throws PortalException if a holiday policy with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.HolidayPolicy deleteHolidayPolicy(long holidayPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _holidayPolicyLocalService.deleteHolidayPolicy(holidayPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _holidayPolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _holidayPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _holidayPolicyLocalService.dynamicQuery();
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
        return _holidayPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.HolidayPolicyModelImpl</code>.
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
        return _holidayPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.HolidayPolicyModelImpl</code>.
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
        return _holidayPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _holidayPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _holidayPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.HolidayPolicy fetchHolidayPolicy(long holidayPolicyIndex)
    {
        return _holidayPolicyLocalService.fetchHolidayPolicy(holidayPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _holidayPolicyLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the holiday policies.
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
     * <code>com.alepo.se.crm.rc.model.impl.HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @return the range of holiday policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.HolidayPolicy> getHolidayPolicies(int start, int end)
    {
        return _holidayPolicyLocalService.getHolidayPolicies(start, end);
    }


    /**
     * Returns the number of holiday policies.
     *
     * @return the number of holiday policies
     */
    @Override
    public int getHolidayPoliciesCount()
    {
        return _holidayPolicyLocalService.getHolidayPoliciesCount();
    }


    /**
     * Returns the holiday policy with the primary key.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy
     * @throws PortalException if a holiday policy with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.HolidayPolicy getHolidayPolicy(long holidayPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _holidayPolicyLocalService.getHolidayPolicy(holidayPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _holidayPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _holidayPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _holidayPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the holiday policy in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect HolidayPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param holidayPolicy the holiday policy
     * @return the holiday policy that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.HolidayPolicy updateHolidayPolicy(com.alepo.se.crm.rc.model.HolidayPolicy holidayPolicy)
    {
        return _holidayPolicyLocalService.updateHolidayPolicy(holidayPolicy);
    }


    @Override
    public HolidayPolicyLocalService getWrappedService()
    {
        return _holidayPolicyLocalService;
    }


    @Override
    public void setWrappedService(HolidayPolicyLocalService holidayPolicyLocalService)
    {
        _holidayPolicyLocalService = holidayPolicyLocalService;
    }

    private HolidayPolicyLocalService _holidayPolicyLocalService;
}