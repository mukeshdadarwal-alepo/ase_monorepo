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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link FreezeAccountPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see FreezeAccountPolicyLocalService
 * @generated
 */
public class FreezeAccountPolicyLocalServiceWrapper implements FreezeAccountPolicyLocalService, ServiceWrapper<FreezeAccountPolicyLocalService>
{

    public FreezeAccountPolicyLocalServiceWrapper(FreezeAccountPolicyLocalService freezeAccountPolicyLocalService)
    {
        _freezeAccountPolicyLocalService = freezeAccountPolicyLocalService;
    }


    /**
     * Adds the freeze account policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicy the freeze account policy
     * @return the freeze account policy that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy addFreezeAccountPolicy(com.alepo.se.crm.pc.model.FreezeAccountPolicy freezeAccountPolicy)
    {
        return _freezeAccountPolicyLocalService.addFreezeAccountPolicy(freezeAccountPolicy);
    }


    /**
     * Creates a new freeze account policy with the primary key. Does not add the freeze
     * account policy to the database.
     *
     * @param freezeAccountPolicyIndex the primary key for the new freeze account policy
     * @return the new freeze account policy
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy createFreezeAccountPolicy(long freezeAccountPolicyIndex)
    {
        return _freezeAccountPolicyLocalService.createFreezeAccountPolicy(freezeAccountPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeAccountPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the freeze account policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicy the freeze account policy
     * @return the freeze account policy that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy deleteFreezeAccountPolicy(com.alepo.se.crm.pc.model.FreezeAccountPolicy freezeAccountPolicy)
    {
        return _freezeAccountPolicyLocalService.deleteFreezeAccountPolicy(freezeAccountPolicy);
    }


    /**
     * Deletes the freeze account policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy that was removed
     * @throws PortalException if a freeze account policy with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy deleteFreezeAccountPolicy(long freezeAccountPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeAccountPolicyLocalService.deleteFreezeAccountPolicy(freezeAccountPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeAccountPolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _freezeAccountPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _freezeAccountPolicyLocalService.dynamicQuery();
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
        return _freezeAccountPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyModelImpl</code>.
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
        return _freezeAccountPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyModelImpl</code>.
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
        return _freezeAccountPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _freezeAccountPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _freezeAccountPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy fetchFreezeAccountPolicy(long freezeAccountPolicyIndex)
    {
        return _freezeAccountPolicyLocalService.fetchFreezeAccountPolicy(freezeAccountPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _freezeAccountPolicyLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of all active freeze account policies.
     *
     * This method queries the database to find all FreezeAccountPolicy instances that are
     * currently active and returns them in a list.
     *
     * @return A list of FreezeAccountPolicy objects representing the active
     *         policies. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.FreezeAccountPolicy> getActiveFreezePolicies()
    {
        return _freezeAccountPolicyLocalService.getActiveFreezePolicies();
    }


    /**
     * Returns a range of all the freeze account policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of freeze account policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.FreezeAccountPolicy> getFreezeAccountPolicies(int start, int end)
    {
        return _freezeAccountPolicyLocalService.getFreezeAccountPolicies(start, end);
    }


    /**
     * Returns the number of freeze account policies.
     *
     * @return the number of freeze account policies
     */
    @Override
    public int getFreezeAccountPoliciesCount()
    {
        return _freezeAccountPolicyLocalService.getFreezeAccountPoliciesCount();
    }


    /**
     * Fetches the freeze account policy.
     *
     * This method retrieves the current freeze account policy from the database. If
     * multiple policies exist, it should define the logic to determine which policy is
     * applicable, typically the most recently added or updated.
     *
     * @return The FreezeAccountPolicy object, or null if no policy is
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy getFreezeAccountPolicy()
    {
        return _freezeAccountPolicyLocalService.getFreezeAccountPolicy();
    }


    /**
     * Returns the freeze account policy with the primary key.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy
     * @throws PortalException if a freeze account policy with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy getFreezeAccountPolicy(long freezeAccountPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeAccountPolicyLocalService.getFreezeAccountPolicy(freezeAccountPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _freezeAccountPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _freezeAccountPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _freezeAccountPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the freeze account policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FreezeAccountPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param freezeAccountPolicy the freeze account policy
     * @return the freeze account policy that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy updateFreezeAccountPolicy(com.alepo.se.crm.pc.model.FreezeAccountPolicy freezeAccountPolicy)
    {
        return _freezeAccountPolicyLocalService.updateFreezeAccountPolicy(freezeAccountPolicy);
    }


    @Override
    public FreezeAccountPolicyLocalService getWrappedService()
    {
        return _freezeAccountPolicyLocalService;
    }


    @Override
    public void setWrappedService(FreezeAccountPolicyLocalService freezeAccountPolicyLocalService)
    {
        _freezeAccountPolicyLocalService = freezeAccountPolicyLocalService;
    }

    private FreezeAccountPolicyLocalService _freezeAccountPolicyLocalService;
}