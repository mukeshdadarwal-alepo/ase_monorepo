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
 * Provides a wrapper for {@link CreditTransferPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicyLocalService
 * @generated
 */
public class CreditTransferPolicyLocalServiceWrapper implements CreditTransferPolicyLocalService, ServiceWrapper<CreditTransferPolicyLocalService>
{

    public CreditTransferPolicyLocalServiceWrapper(CreditTransferPolicyLocalService creditTransferPolicyLocalService)
    {
        _creditTransferPolicyLocalService = creditTransferPolicyLocalService;
    }


    /**
     * Adds the credit transfer policy to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicy the credit transfer policy
     * @return the credit transfer policy that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy addCreditTransferPolicy(com.alepo.se.crm.pc.model.CreditTransferPolicy creditTransferPolicy)
    {
        return _creditTransferPolicyLocalService.addCreditTransferPolicy(creditTransferPolicy);
    }


    /**
     * Creates a new credit transfer policy with the primary key. Does not add the credit
     * transfer policy to the database.
     *
     * @param creditTransferPolicyIndex the primary key for the new credit transfer policy
     * @return the new credit transfer policy
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy createCreditTransferPolicy(long creditTransferPolicyIndex)
    {
        return _creditTransferPolicyLocalService.createCreditTransferPolicy(creditTransferPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the credit transfer policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicy the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy deleteCreditTransferPolicy(
            com.alepo.se.crm.pc.model.CreditTransferPolicy creditTransferPolicy) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferPolicyLocalService.deleteCreditTransferPolicy(creditTransferPolicy);
    }


    /**
     * Deletes the credit transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws PortalException if a credit transfer policy with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy deleteCreditTransferPolicy(long creditTransferPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferPolicyLocalService.deleteCreditTransferPolicy(creditTransferPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferPolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _creditTransferPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _creditTransferPolicyLocalService.dynamicQuery();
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
        return _creditTransferPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl</code>.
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
        return _creditTransferPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl</code>.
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
        return _creditTransferPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _creditTransferPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _creditTransferPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy fetchCreditTransferPolicy(long creditTransferPolicyIndex)
    {
        return _creditTransferPolicyLocalService.fetchCreditTransferPolicy(creditTransferPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _creditTransferPolicyLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the credit transfer policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @return the range of credit transfer policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.CreditTransferPolicy> getCreditTransferPolicies(int start, int end)
    {
        return _creditTransferPolicyLocalService.getCreditTransferPolicies(start, end);
    }


    /**
     * Returns the number of credit transfer policies.
     *
     * @return the number of credit transfer policies
     */
    @Override
    public int getCreditTransferPoliciesCount()
    {
        return _creditTransferPolicyLocalService.getCreditTransferPoliciesCount();
    }


    @Override
    public java.util.List<com.alepo.se.crm.pc.model.CreditTransferPolicy> getCreditTransferPolicy()
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferPolicyLocalService.getCreditTransferPolicy();
    }


    /**
     * Returns the credit transfer policy with the primary key.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy
     * @throws PortalException if a credit transfer policy with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy getCreditTransferPolicy(long creditTransferPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferPolicyLocalService.getCreditTransferPolicy(creditTransferPolicyIndex);
    }


    /**
     * Retrieves a CreditTransferPolicy based on gifter and giftee plans.
     *
     * @param gifterPlan The plan of the gifter.
     * @param gifteePlan The plan of the giftee.
     * @return The CreditTransferPolicy, or null if not found.
     * @throws NoSuchCreditTransferPolicyException If the policy is not found.
     * @throws SystemException If a system error occurs.
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy getGiftPolicyByGifterAndGifteePlan(String gifterPlan, String gifteePlan)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferPolicyLocalService.getGiftPolicyByGifterAndGifteePlan(gifterPlan, gifteePlan);
    }


    /**
     * Retrieves the credit transfer policy based on the source and destination plan. This
     * method iterates through various combinations of gifter and giftee plans to find an
     * active policy.
     *
     * @param srcPlanIndex Plan index of the gifter.
     * @param destPlanIndex Plan index of the giftee.
     * @return The credit transfer policy if found; otherwise, null.
     * @throws SystemException If an error occurs during the process.
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy getGiftPolicyForTransaction(String srcPlanIndex, String destPlanIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferPolicyLocalService.getGiftPolicyForTransaction(srcPlanIndex, destPlanIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _creditTransferPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _creditTransferPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Checks if a credit transfer policy is currently active based on its start and end
     * dates.
     *
     * @param creditTransferPolicy The credit transfer policy to be checked.
     * @return true if the policy is currently active, false otherwise.
     * @throws SystemException if there's an error in the system.
     */
    @Override
    public boolean isActiveCreditTransfer(com.alepo.se.crm.pc.model.CreditTransferPolicy creditTransferPolicy)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferPolicyLocalService.isActiveCreditTransfer(creditTransferPolicy);
    }


    /**
     * Updates the credit transfer policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferPolicy the credit transfer policy
     * @return the credit transfer policy that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferPolicy updateCreditTransferPolicy(
            com.alepo.se.crm.pc.model.CreditTransferPolicy creditTransferPolicy) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferPolicyLocalService.updateCreditTransferPolicy(creditTransferPolicy);
    }


    @Override
    public CreditTransferPolicyLocalService getWrappedService()
    {
        return _creditTransferPolicyLocalService;
    }


    @Override
    public void setWrappedService(CreditTransferPolicyLocalService creditTransferPolicyLocalService)
    {
        _creditTransferPolicyLocalService = creditTransferPolicyLocalService;
    }

    private CreditTransferPolicyLocalService _creditTransferPolicyLocalService;
}