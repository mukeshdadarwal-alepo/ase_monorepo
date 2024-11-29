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
 * Provides a wrapper for {@link TieredTariffPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicyLocalService
 * @generated
 */
public class TieredTariffPolicyLocalServiceWrapper implements ServiceWrapper<TieredTariffPolicyLocalService>, TieredTariffPolicyLocalService
{

    public TieredTariffPolicyLocalServiceWrapper(TieredTariffPolicyLocalService tieredTariffPolicyLocalService)
    {
        _tieredTariffPolicyLocalService = tieredTariffPolicyLocalService;
    }


    /**
     * Adds the tiered tariff policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy addTieredTariffPolicy(com.alepo.se.crm.rc.model.TieredTariffPolicy tieredTariffPolicy)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _tieredTariffPolicyLocalService.addTieredTariffPolicy(tieredTariffPolicy);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new tiered tariff policy with the primary key. Does not add the tiered
     * tariff policy to the database.
     *
     * @param tieredTariffPolicyIndex the primary key for the new tiered tariff policy
     * @return the new tiered tariff policy
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy createTieredTariffPolicy(long tieredTariffPolicyIndex)
    {
        return _tieredTariffPolicyLocalService.createTieredTariffPolicy(tieredTariffPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffPolicyLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the tiered tariff policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws PortalException if a tiered tariff policy with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy deleteTieredTariffPolicy(long tieredTariffPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffPolicyLocalService.deleteTieredTariffPolicy(tieredTariffPolicyIndex);
    }


    /**
     * Deletes the tiered tariff policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy deleteTieredTariffPolicy(com.alepo.se.crm.rc.model.TieredTariffPolicy tieredTariffPolicy)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _tieredTariffPolicyLocalService.deleteTieredTariffPolicy(tieredTariffPolicy);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _tieredTariffPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _tieredTariffPolicyLocalService.dynamicQuery();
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
        return _tieredTariffPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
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
        return _tieredTariffPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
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
        return _tieredTariffPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _tieredTariffPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _tieredTariffPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy fetchTieredTariffPolicy(long tieredTariffPolicyIndex)
    {
        return _tieredTariffPolicyLocalService.fetchTieredTariffPolicy(tieredTariffPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _tieredTariffPolicyLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _tieredTariffPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _tieredTariffPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the tiered tariff policies.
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of tiered tariff policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.TieredTariffPolicy> getTieredTariffPolicies(int start, int end)
    {
        return _tieredTariffPolicyLocalService.getTieredTariffPolicies(start, end);
    }


    /**
     * Returns the number of tiered tariff policies.
     *
     * @return the number of tiered tariff policies
     */
    @Override
    public int getTieredTariffPoliciesCount()
    {
        return _tieredTariffPolicyLocalService.getTieredTariffPoliciesCount();
    }


    /**
     * Returns the tiered tariff policy with the primary key.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy
     * @throws PortalException if a tiered tariff policy with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy getTieredTariffPolicy(long tieredTariffPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _tieredTariffPolicyLocalService.getTieredTariffPolicy(tieredTariffPolicyIndex);
    }


    /**
     * Retrieves a TieredTariffPolicy entity by its name. This method is used to fetch a
     * specific tariff policy given its unique name.
     *
     * @param name The name of the TieredTariffPolicy to retrieve.
     * @return The TieredTariffPolicy entity if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy getTieredTariffPolicy(String name)
    {
        return _tieredTariffPolicyLocalService.getTieredTariffPolicy(name);
    }


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated rating group
     * identifier. This method fetches all tariff policies that are linked to a specific
     * rating group.
     *
     * @param ratingGroupIdentifier The unique identifier of the rating group.
     * @return A list of TieredTariffPolicy entities associated with the given rating
     *         group identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.TieredTariffPolicy> getTieredTariffPolicyByRatingGroupIdentifier(int ratingGroupIdentifier)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _tieredTariffPolicyLocalService.getTieredTariffPolicyByRatingGroupIdentifier(ratingGroupIdentifier);
    }


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated service
     * identifier. This method fetches all tariff policies that are linked to a specific
     * service.
     *
     * @param serviceIdentifier The unique identifier of the service.
     * @return A list of TieredTariffPolicy entities associated with the given service
     *         identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.TieredTariffPolicy> getTieredTariffPolicyByServiceIdentifier(int serviceIdentifier)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _tieredTariffPolicyLocalService.getTieredTariffPolicyByServiceIdentifier(serviceIdentifier);
    }


    /**
     * Updates the tiered tariff policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.TieredTariffPolicy updateTieredTariffPolicy(com.alepo.se.crm.rc.model.TieredTariffPolicy tieredTariffPolicy)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _tieredTariffPolicyLocalService.updateTieredTariffPolicy(tieredTariffPolicy);
    }


    @Override
    public TieredTariffPolicyLocalService getWrappedService()
    {
        return _tieredTariffPolicyLocalService;
    }


    @Override
    public void setWrappedService(TieredTariffPolicyLocalService tieredTariffPolicyLocalService)
    {
        _tieredTariffPolicyLocalService = tieredTariffPolicyLocalService;
    }

    private TieredTariffPolicyLocalService _tieredTariffPolicyLocalService;
}