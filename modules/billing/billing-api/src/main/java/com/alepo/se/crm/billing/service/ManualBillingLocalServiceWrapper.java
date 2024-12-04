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
 * Provides a wrapper for {@link ManualBillingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ManualBillingLocalService
 * @generated
 */
public class ManualBillingLocalServiceWrapper implements ManualBillingLocalService, ServiceWrapper<ManualBillingLocalService>
{

    public ManualBillingLocalServiceWrapper(ManualBillingLocalService manualBillingLocalService)
    {
        _manualBillingLocalService = manualBillingLocalService;
    }


    /**
     * Adds a manual billing entry for a subscriber without specifying a GL code. This
     * method creates a new manual billing record with the given details.
     *
     * @param subscriberIndex The index of the subscriber for whom the manual billing is
     *            to be added.
     * @param transactionType The type of transaction being recorded.
     * @param loggedInUserid The user ID of the user adding the manual billing.
     * @param description A description of the manual billing transaction.
     * @param amount The amount to be billed manually.
     * @return The newly created ManualBilling object. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid,
            String description, float amount) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _manualBillingLocalService.addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount);
    }


    /**
     * Adds a manual billing entry for a subscriber. This method creates a new manual
     * billing record with the given details and associates it with the specified GL code.
     *
     * @param subscriberIndex The index of the subscriber for whom the manual billing is
     *            to be added.
     * @param transactionType The type of transaction being recorded.
     * @param loggedInUserid The user ID of the user adding the manual billing.
     * @param description A description of the manual billing transaction.
     * @param amount The amount to be billed manually.
     * @param glcode The general ledger (GL) code associated with this transaction.
     * @return The newly created ManualBilling object.
     * @throws SystemException if there is an error during the creation of the manual
     *             billing record. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid,
            String description, float amount, int glcode) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _manualBillingLocalService.addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount, glcode);
    }


    /**
     * Adds the manual billing to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBilling the manual billing
     * @return the manual billing that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling addManualBilling(com.alepo.se.crm.billing.model.ManualBilling manualBilling)
    {
        return _manualBillingLocalService.addManualBilling(manualBilling);
    }


    /**
     * Creates a new manual billing with the primary key. Does not add the manual billing
     * to the database.
     *
     * @param manualBillingIndex the primary key for the new manual billing
     * @return the new manual billing
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling createManualBilling(long manualBillingIndex)
    {
        return _manualBillingLocalService.createManualBilling(manualBillingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualBillingLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the manual billing with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBillingIndex the primary key of the manual billing
     * @return the manual billing that was removed
     * @throws PortalException if a manual billing with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling deleteManualBilling(long manualBillingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualBillingLocalService.deleteManualBilling(manualBillingIndex);
    }


    /**
     * Deletes the manual billing from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBilling the manual billing
     * @return the manual billing that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling deleteManualBilling(com.alepo.se.crm.billing.model.ManualBilling manualBilling)
    {
        return _manualBillingLocalService.deleteManualBilling(manualBilling);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualBillingLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _manualBillingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _manualBillingLocalService.dynamicQuery();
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
        return _manualBillingLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.ManualBillingModelImpl</code>.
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
        return _manualBillingLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.ManualBillingModelImpl</code>.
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
        return _manualBillingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _manualBillingLocalService.dynamicQueryCount(dynamicQuery);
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
        return _manualBillingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.ManualBilling fetchManualBilling(long manualBillingIndex)
    {
        return _manualBillingLocalService.fetchManualBilling(manualBillingIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _manualBillingLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _manualBillingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the manual billing with the primary key.
     *
     * @param manualBillingIndex the primary key of the manual billing
     * @return the manual billing
     * @throws PortalException if a manual billing with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling getManualBilling(long manualBillingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualBillingLocalService.getManualBilling(manualBillingIndex);
    }


    /**
     * Returns a range of all the manual billings.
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
     * <code>com.alepo.se.crm.billing.model.impl.ManualBillingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @return the range of manual billings
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.ManualBilling> getManualBillings(int start, int end)
    {
        return _manualBillingLocalService.getManualBillings(start, end);
    }


    /**
     * Returns the number of manual billings.
     *
     * @return the number of manual billings
     */
    @Override
    public int getManualBillingsCount()
    {
        return _manualBillingLocalService.getManualBillingsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _manualBillingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _manualBillingLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the manual billing in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ManualBillingLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param manualBilling the manual billing
     * @return the manual billing that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.ManualBilling updateManualBilling(com.alepo.se.crm.billing.model.ManualBilling manualBilling)
    {
        return _manualBillingLocalService.updateManualBilling(manualBilling);
    }


    @Override
    public ManualBillingLocalService getWrappedService()
    {
        return _manualBillingLocalService;
    }


    @Override
    public void setWrappedService(ManualBillingLocalService manualBillingLocalService)
    {
        _manualBillingLocalService = manualBillingLocalService;
    }

    private ManualBillingLocalService _manualBillingLocalService;
}