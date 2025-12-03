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
package com.alepo.se.crm.billing.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link InstalmentChargeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see InstalmentChargeLocalService
 * @generated
 */
public class InstalmentChargeLocalServiceWrapper implements InstalmentChargeLocalService, ServiceWrapper<InstalmentChargeLocalService>
{

    public InstalmentChargeLocalServiceWrapper(InstalmentChargeLocalService instalmentChargeLocalService)
    {
        _instalmentChargeLocalService = instalmentChargeLocalService;
    }


    /**
     * Adds the instalment charge to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentCharge the instalment charge
     * @return the instalment charge that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.InstalmentCharge addInstalmentCharge(com.alepo.se.crm.billing.model.InstalmentCharge instalmentCharge)
    {
        return _instalmentChargeLocalService.addInstalmentCharge(instalmentCharge);
    }


    /**
     * Creates a new instalment charge with the primary key. Does not add the instalment
     * charge to the database.
     *
     * @param instalmentChargeIndex the primary key for the new instalment charge
     * @return the new instalment charge
     */
    @Override
    public com.alepo.se.crm.billing.model.InstalmentCharge createInstalmentCharge(long instalmentChargeIndex)
    {
        return _instalmentChargeLocalService.createInstalmentCharge(instalmentChargeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _instalmentChargeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the instalment charge from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentCharge the instalment charge
     * @return the instalment charge that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.InstalmentCharge deleteInstalmentCharge(com.alepo.se.crm.billing.model.InstalmentCharge instalmentCharge)
    {
        return _instalmentChargeLocalService.deleteInstalmentCharge(instalmentCharge);
    }


    /**
     * Deletes the instalment charge with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge that was removed
     * @throws PortalException if a instalment charge with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.InstalmentCharge deleteInstalmentCharge(long instalmentChargeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _instalmentChargeLocalService.deleteInstalmentCharge(instalmentChargeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _instalmentChargeLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _instalmentChargeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _instalmentChargeLocalService.dynamicQuery();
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
        return _instalmentChargeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.InstalmentChargeModelImpl</code>.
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
        return _instalmentChargeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.InstalmentChargeModelImpl</code>.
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
        return _instalmentChargeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _instalmentChargeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _instalmentChargeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.InstalmentCharge fetchInstalmentCharge(long instalmentChargeIndex)
    {
        return _instalmentChargeLocalService.fetchInstalmentCharge(instalmentChargeIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _instalmentChargeLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of InstalmentCharge objects that represent the balance setup fee
     * for a given subscriber, product, and service option. This method filters the
     * charges based on the charge type provided.
     *
     * @param subscriberIndex The index of the subscriber for whom the charges are being
     *            retrieved.
     * @param productIndex The index of the product associated with the charges.
     * @param serviceOptionIndex The index of the service option associated with the
     *            charges.
     * @param chargeType The type of charge to be retrieved.
     * @return A list of InstalmentCharge objects corresponding to the balance setup
     *         fees. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.InstalmentCharge> getBalanceSetupFee(long subscriberIndex, long productIndex,
            long serviceOptionIndex, int chargeType)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _instalmentChargeLocalService.getBalanceSetupFee(subscriberIndex, productIndex, serviceOptionIndex, chargeType);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _instalmentChargeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the instalment charge with the primary key.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge
     * @throws PortalException if a instalment charge with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.InstalmentCharge getInstalmentCharge(long instalmentChargeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _instalmentChargeLocalService.getInstalmentCharge(instalmentChargeIndex);
    }


    /**
     * Returns a range of all the instalment charges.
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
     * <code>com.alepo.se.crm.billing.model.impl.InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of instalment charges
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.InstalmentCharge> getInstalmentCharges(int start, int end)
    {
        return _instalmentChargeLocalService.getInstalmentCharges(start, end);
    }


    /**
     * Returns the number of instalment charges.
     *
     * @return the number of instalment charges
     */
    @Override
    public int getInstalmentChargesCount()
    {
        return _instalmentChargeLocalService.getInstalmentChargesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _instalmentChargeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _instalmentChargeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the instalment charge in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InstalmentChargeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param instalmentCharge the instalment charge
     * @return the instalment charge that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.InstalmentCharge updateInstalmentCharge(com.alepo.se.crm.billing.model.InstalmentCharge instalmentCharge)
    {
        return _instalmentChargeLocalService.updateInstalmentCharge(instalmentCharge);
    }


    @Override
    public InstalmentChargeLocalService getWrappedService()
    {
        return _instalmentChargeLocalService;
    }


    @Override
    public void setWrappedService(InstalmentChargeLocalService instalmentChargeLocalService)
    {
        _instalmentChargeLocalService = instalmentChargeLocalService;
    }

    private InstalmentChargeLocalService _instalmentChargeLocalService;
}