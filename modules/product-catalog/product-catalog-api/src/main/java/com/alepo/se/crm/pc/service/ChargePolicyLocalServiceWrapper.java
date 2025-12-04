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
 * Provides a wrapper for {@link ChargePolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ChargePolicyLocalService
 * @generated
 */
public class ChargePolicyLocalServiceWrapper implements ChargePolicyLocalService, ServiceWrapper<ChargePolicyLocalService>
{

    public ChargePolicyLocalServiceWrapper(ChargePolicyLocalService chargePolicyLocalService)
    {
        _chargePolicyLocalService = chargePolicyLocalService;
    }


    /**
     * Adds the charge policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargePolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargePolicy the charge policy
     * @return the charge policy that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.ChargePolicy addChargePolicy(com.alepo.se.crm.pc.model.ChargePolicy chargePolicy)
    {
        return _chargePolicyLocalService.addChargePolicy(chargePolicy);
    }


    /**
     * Creates a new charge policy with the primary key. Does not add the charge policy to
     * the database.
     *
     * @param chargePolicyIndex the primary key for the new charge policy
     * @return the new charge policy
     */
    @Override
    public com.alepo.se.crm.pc.model.ChargePolicy createChargePolicy(long chargePolicyIndex)
    {
        return _chargePolicyLocalService.createChargePolicy(chargePolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargePolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the charge policy from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargePolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargePolicy the charge policy
     * @return the charge policy that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.ChargePolicy deleteChargePolicy(com.alepo.se.crm.pc.model.ChargePolicy chargePolicy)
    {
        return _chargePolicyLocalService.deleteChargePolicy(chargePolicy);
    }


    /**
     * Deletes the charge policy with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargePolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy that was removed
     * @throws PortalException if a charge policy with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.ChargePolicy deleteChargePolicy(long chargePolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargePolicyLocalService.deleteChargePolicy(chargePolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargePolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _chargePolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _chargePolicyLocalService.dynamicQuery();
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
        return _chargePolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ChargePolicyModelImpl</code>.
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
        return _chargePolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ChargePolicyModelImpl</code>.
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
        return _chargePolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _chargePolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _chargePolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ChargePolicy fetchChargePolicy(long chargePolicyIndex)
    {
        return _chargePolicyLocalService.fetchChargePolicy(chargePolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _chargePolicyLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the charge policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @return the range of charge policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ChargePolicy> getChargePolicies(int start, int end)
    {
        return _chargePolicyLocalService.getChargePolicies(start, end);
    }


    /**
     * Returns the number of charge policies.
     *
     * @return the number of charge policies
     */
    @Override
    public int getChargePoliciesCount()
    {
        return _chargePolicyLocalService.getChargePoliciesCount();
    }


    /**
     * Returns the charge policy with the primary key.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy
     * @throws PortalException if a charge policy with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.ChargePolicy getChargePolicy(long chargePolicyIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargePolicyLocalService.getChargePolicy(chargePolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _chargePolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _chargePolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chargePolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the charge policy in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChargePolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chargePolicy the charge policy
     * @return the charge policy that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.ChargePolicy updateChargePolicy(com.alepo.se.crm.pc.model.ChargePolicy chargePolicy)
    {
        return _chargePolicyLocalService.updateChargePolicy(chargePolicy);
    }


    @Override
    public ChargePolicyLocalService getWrappedService()
    {
        return _chargePolicyLocalService;
    }


    @Override
    public void setWrappedService(ChargePolicyLocalService chargePolicyLocalService)
    {
        _chargePolicyLocalService = chargePolicyLocalService;
    }

    private ChargePolicyLocalService _chargePolicyLocalService;
}