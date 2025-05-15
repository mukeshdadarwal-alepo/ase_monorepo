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
 * Provides a wrapper for {@link BillingPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicyLocalService
 * @generated
 */
public class BillingPolicyLocalServiceWrapper implements BillingPolicyLocalService, ServiceWrapper<BillingPolicyLocalService>
{

    public BillingPolicyLocalServiceWrapper(BillingPolicyLocalService billingPolicyLocalService)
    {
        _billingPolicyLocalService = billingPolicyLocalService;
    }


    /**
     * Adds the billing policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicy the billing policy
     * @return the billing policy that was added
     * @throws AlepoRollBackException
     * @throws NumberFormatException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy addBillingPolicy(com.alepo.se.crm.pc.model.BillingPolicy billingPolicy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException,
            NumberFormatException
    {
        return _billingPolicyLocalService.addBillingPolicy(billingPolicy);
    }


    /**
     * Creates a new billing policy with the primary key. Does not add the billing policy
     * to the database.
     *
     * @param billingPolicyIndex the primary key for the new billing policy
     * @return the new billing policy
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy createBillingPolicy(long billingPolicyIndex)
    {
        return _billingPolicyLocalService.createBillingPolicy(billingPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the billing policy from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicy the billing policy
     * @return the billing policy that was removed
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy deleteBillingPolicy(com.alepo.se.crm.pc.model.BillingPolicy billingPolicy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.deleteBillingPolicy(billingPolicy);
    }


    /**
     * Deletes the billing policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy that was removed
     * @throws PortalException if a billing policy with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy deleteBillingPolicy(long billingPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingPolicyLocalService.deleteBillingPolicy(billingPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingPolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _billingPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _billingPolicyLocalService.dynamicQuery();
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
        return _billingPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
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
        return _billingPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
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
        return _billingPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _billingPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _billingPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy fetchBillingPolicy(long billingPolicyIndex)
    {
        return _billingPolicyLocalService.fetchBillingPolicy(billingPolicyIndex);
    }


    /**
     * Retrieves the freeze account policy associated with the given billing policy index.
     *
     * @param billingPolicyIndex The index of the billing policy.
     * @return The FreezeAccountPolicy object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.FreezeAccountPolicy fetchFreezeAccountPolicy(long billingPolicyIndex)
    {
        return _billingPolicyLocalService.fetchFreezeAccountPolicy(billingPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _billingPolicyLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of all active billing policies.
     *
     * @return An ArrayList of active BillingPolicy objects.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public java.util.ArrayList<com.alepo.se.crm.pc.model.BillingPolicy> getActiveBillingPolicies()
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getActiveBillingPolicies();
    }


    /**
     * Returns a range of all the billing policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of billing policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.BillingPolicy> getBillingPolicies(int start, int end)
    {
        return _billingPolicyLocalService.getBillingPolicies(start, end);
    }


    /**
     * Returns the number of billing policies.
     *
     * @return the number of billing policies
     */
    @Override
    public int getBillingPoliciesCount()
    {
        return _billingPolicyLocalService.getBillingPoliciesCount();
    }


    /**
     * Returns the billing policy with the primary key.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy
     * @throws PortalException if a billing policy with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy getBillingPolicy(long billingPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingPolicyLocalService.getBillingPolicy(billingPolicyIndex);
    }


    /**
     * Retrieves the billing policy object based on its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The billing policy object if found, otherwise throws
     *         SystemException. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy getBillingPolicy(String billingPolicyName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getBillingPolicy(billingPolicyName);
    }


    /**
     * Retrieves a list of billing policies associated with a specific tax type index.
     *
     * @param taxTypeIndex The index of the tax type used to filter billing policies.
     * @return A list of BillingPolicy objects that match the given tax type index.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policies are found for the given
     *             tax type index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getBillingPolicyByTaxType(taxTypeIndex);
    }


    /**
     * Retrieves the name of the billing policy corresponding to the given index.
     *
     * @param billingPolicyIndex The index of the billing policy to retrieve the name for.
     * @return The name of the billing policy if found, otherwise throws PortalException
     *         or SystemException. @AIGeneratedComment.
     */
    @Override
    public String getBillingPolicyName(Long billingPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getBillingPolicyName(billingPolicyIndex);
    }


    /**
     * Retrieves a billing policy by its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The BillingPolicy object if found.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policy is found with the given
     *             name. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy getBillingPolicyName(String billingPolicyName)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getBillingPolicyName(billingPolicyName);
    }


    /**
     * Determines the end date for a service based on the account index, service option,
     * and start date.
     *
     * @param accountIndex The index of the account for which to calculate the end date.
     * @param serviceOption The service option associated with the account.
     * @param startDate The start date of the service.
     * @param dateStamp The current date used for calculation.
     * @return The calculated end date as a Date object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public java.util.Date getEndDate(long accountIndex, com.alepo.se.crm.pc.model.ServiceOptions serviceOption, java.util.Date startDate,
            java.util.Date dateStamp) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getEndDate(accountIndex, serviceOption, startDate, dateStamp);
    }


    /**
     * Calculates the end date of a renew option based on various billing parameters.
     *
     * @param cycleDuration The duration of a billing cycle.
     * @param cyclesBeforeInvoicing The number of cycles before invoicing is required.
     * @param billOnAnniversary Whether billing should occur on the anniversary date.
     * @param cycleDate The specific day of the cycle to consider.
     * @param autoRenew Whether the renewal is automatic.
     * @param recurringFeeCycle The recurring fee cycle.
     * @param startDate The start date of the service.
     * @param dateStamp The date stamp used for calculation.
     * @return The calculated end date as a Date object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public java.util.Date getEndDateOfRenewOption(int cycleDuration, int cyclesBeforeInvoicing, boolean billOnAnniversary, int cycleDate,
            boolean autoRenew, int recurringFeeCycle, java.util.Date startDate, java.util.Date dateStamp)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getEndDateOfRenewOption(cycleDuration, cyclesBeforeInvoicing, billOnAnniversary, cycleDate, autoRenew,
                recurringFeeCycle, startDate, dateStamp);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _billingPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billingPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Calculates the prorate coefficient for a given billing policy and service option up
     * to a specified end date.
     *
     * @param billingPolicyIndex The index of the billing policy.
     * @param servicEndDate The end date for the prorate calculation.
     * @param serviceOptionIndex The index of the service option.
     * @return The prorate coefficient as a double.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public double getProrateCoefficient(long billingPolicyIndex, java.util.Date servicEndDate, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.getProrateCoefficient(billingPolicyIndex, servicEndDate, serviceOptionIndex);
    }


    /**
     * Checks if the provided billing policy includes an advance payment promotion type.
     *
     * @param billingPolicy The billing policy to check.
     * @return True if the billing policy includes an advance payment promotion, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean hasAdvancePaymentPromotionType(com.alepo.se.crm.pc.model.BillingPolicy billingPolicy)
    {
        return _billingPolicyLocalService.hasAdvancePaymentPromotionType(billingPolicy);
    }


    /**
     * Checks if the billing policy with the given index is associated with any
     * subscriber.
     *
     * @param billingPolicyIndex The index of the billing policy to check for association
     *            with subscribers.
     * @throws SystemException If there is a system-level error during the check.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public void isBillingPolicyAssociateWithSubscriber(Long billingPolicyIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _billingPolicyLocalService.isBillingPolicyAssociateWithSubscriber(billingPolicyIndex);
    }


    /**
     * Determines if the billing policy identified by the given index is cyclic.
     *
     * @param billingPolicyIndex The index of the billing policy to check for cyclic
     *            nature.
     * @return True if the billing policy is cyclic, false otherwise.
     * @throws PortalException If the billing policy index is invalid or not found.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public boolean isCyclic(Long billingPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billingPolicyLocalService.isCyclic(billingPolicyIndex);
    }


    /**
     * Updates the billing policy in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingPolicy the billing policy
     * @return the billing policy that was updated
     * @throws AlepoRollBackException
     * @throws NumberFormatException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy updateBillingPolicy(com.alepo.se.crm.pc.model.BillingPolicy billingPolicy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException,
            NumberFormatException
    {
        return _billingPolicyLocalService.updateBillingPolicy(billingPolicy);
    }


    @Override
    public BillingPolicyLocalService getWrappedService()
    {
        return _billingPolicyLocalService;
    }


    @Override
    public void setWrappedService(BillingPolicyLocalService billingPolicyLocalService)
    {
        _billingPolicyLocalService = billingPolicyLocalService;
    }

    private BillingPolicyLocalService _billingPolicyLocalService;
}