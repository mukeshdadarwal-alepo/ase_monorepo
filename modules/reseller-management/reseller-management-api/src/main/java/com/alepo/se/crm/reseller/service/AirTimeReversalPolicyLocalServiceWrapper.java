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
package com.alepo.se.crm.reseller.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AirTimeReversalPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AirTimeReversalPolicyLocalService
 * @generated
 */
public class AirTimeReversalPolicyLocalServiceWrapper implements AirTimeReversalPolicyLocalService, ServiceWrapper<AirTimeReversalPolicyLocalService>
{

    public AirTimeReversalPolicyLocalServiceWrapper(AirTimeReversalPolicyLocalService airTimeReversalPolicyLocalService)
    {
        _airTimeReversalPolicyLocalService = airTimeReversalPolicyLocalService;
    }


    /**
     * Adds the air time reversal policy to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirTimeReversalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airTimeReversalPolicy the air time reversal policy
     * @return the air time reversal policy that was added
     */
    @Override
    public com.alepo.se.crm.reseller.model.AirTimeReversalPolicy addAirTimeReversalPolicy(
            com.alepo.se.crm.reseller.model.AirTimeReversalPolicy airTimeReversalPolicy)
    {
        return _airTimeReversalPolicyLocalService.addAirTimeReversalPolicy(airTimeReversalPolicy);
    }


    /**
     * Creates a new air time reversal policy with the primary key. Does not add the air
     * time reversal policy to the database.
     *
     * @param airtimeReversalPolicyIndex the primary key for the new air time reversal
     *            policy
     * @return the new air time reversal policy
     */
    @Override
    public com.alepo.se.crm.reseller.model.AirTimeReversalPolicy createAirTimeReversalPolicy(long airtimeReversalPolicyIndex)
    {
        return _airTimeReversalPolicyLocalService.createAirTimeReversalPolicy(airtimeReversalPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airTimeReversalPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the air time reversal policy from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirTimeReversalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airTimeReversalPolicy the air time reversal policy
     * @return the air time reversal policy that was removed
     */
    @Override
    public com.alepo.se.crm.reseller.model.AirTimeReversalPolicy deleteAirTimeReversalPolicy(
            com.alepo.se.crm.reseller.model.AirTimeReversalPolicy airTimeReversalPolicy)
    {
        return _airTimeReversalPolicyLocalService.deleteAirTimeReversalPolicy(airTimeReversalPolicy);
    }


    /**
     * Deletes the air time reversal policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirTimeReversalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy that was removed
     * @throws PortalException if a air time reversal policy with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.reseller.model.AirTimeReversalPolicy deleteAirTimeReversalPolicy(long airtimeReversalPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airTimeReversalPolicyLocalService.deleteAirTimeReversalPolicy(airtimeReversalPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airTimeReversalPolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _airTimeReversalPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _airTimeReversalPolicyLocalService.dynamicQuery();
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
        return _airTimeReversalPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AirTimeReversalPolicyModelImpl</code>.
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
        return _airTimeReversalPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AirTimeReversalPolicyModelImpl</code>.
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
        return _airTimeReversalPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _airTimeReversalPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _airTimeReversalPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.reseller.model.AirTimeReversalPolicy fetchAirTimeReversalPolicy(long airtimeReversalPolicyIndex)
    {
        return _airTimeReversalPolicyLocalService.fetchAirTimeReversalPolicy(airtimeReversalPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _airTimeReversalPolicyLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the air time reversal policies.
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
     * <code>com.alepo.se.crm.reseller.model.impl.AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @return the range of air time reversal policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AirTimeReversalPolicy> getAirTimeReversalPolicies(int start, int end)
    {
        return _airTimeReversalPolicyLocalService.getAirTimeReversalPolicies(start, end);
    }


    /**
     * Returns the number of air time reversal policies.
     *
     * @return the number of air time reversal policies
     */
    @Override
    public int getAirTimeReversalPoliciesCount()
    {
        return _airTimeReversalPolicyLocalService.getAirTimeReversalPoliciesCount();
    }


    /**
     * Returns the air time reversal policy with the primary key.
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy
     * @throws PortalException if a air time reversal policy with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.reseller.model.AirTimeReversalPolicy getAirTimeReversalPolicy(long airtimeReversalPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airTimeReversalPolicyLocalService.getAirTimeReversalPolicy(airtimeReversalPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _airTimeReversalPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _airTimeReversalPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airTimeReversalPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the air time reversal policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirTimeReversalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airTimeReversalPolicy the air time reversal policy
     * @return the air time reversal policy that was updated
     */
    @Override
    public com.alepo.se.crm.reseller.model.AirTimeReversalPolicy updateAirTimeReversalPolicy(
            com.alepo.se.crm.reseller.model.AirTimeReversalPolicy airTimeReversalPolicy)
    {
        return _airTimeReversalPolicyLocalService.updateAirTimeReversalPolicy(airTimeReversalPolicy);
    }


    @Override
    public AirTimeReversalPolicyLocalService getWrappedService()
    {
        return _airTimeReversalPolicyLocalService;
    }


    @Override
    public void setWrappedService(AirTimeReversalPolicyLocalService airTimeReversalPolicyLocalService)
    {
        _airTimeReversalPolicyLocalService = airTimeReversalPolicyLocalService;
    }

    private AirTimeReversalPolicyLocalService _airTimeReversalPolicyLocalService;
}