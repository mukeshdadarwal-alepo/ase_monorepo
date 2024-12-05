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
 * Provides a wrapper for {@link PaymentPromotionPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyLocalService
 * @generated
 */
public class PaymentPromotionPolicyLocalServiceWrapper
        implements
            PaymentPromotionPolicyLocalService,
            ServiceWrapper<PaymentPromotionPolicyLocalService>
{

    public PaymentPromotionPolicyLocalServiceWrapper(PaymentPromotionPolicyLocalService paymentPromotionPolicyLocalService)
    {
        _paymentPromotionPolicyLocalService = paymentPromotionPolicyLocalService;
    }


    /**
     * Adds the payment promotion policy to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentPromotionPolicy the payment promotion policy
     * @return the payment promotion policy that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy addPaymentPromotionPolicy(
            com.alepo.se.crm.pc.model.PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return _paymentPromotionPolicyLocalService.addPaymentPromotionPolicy(paymentPromotionPolicy);
    }


    /**
     * Creates a new payment promotion policy with the primary key. Does not add the
     * payment promotion policy to the database.
     *
     * @param promotionIndex the primary key for the new payment promotion policy
     * @return the new payment promotion policy
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy createPaymentPromotionPolicy(long promotionIndex)
    {
        return _paymentPromotionPolicyLocalService.createPaymentPromotionPolicy(promotionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the payment promotion policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy that was removed
     * @throws PortalException if a payment promotion policy with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy deletePaymentPromotionPolicy(long promotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyLocalService.deletePaymentPromotionPolicy(promotionIndex);
    }


    /**
     * Deletes the payment promotion policy from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentPromotionPolicy the payment promotion policy
     * @return the payment promotion policy that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy deletePaymentPromotionPolicy(
            com.alepo.se.crm.pc.model.PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return _paymentPromotionPolicyLocalService.deletePaymentPromotionPolicy(paymentPromotionPolicy);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _paymentPromotionPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _paymentPromotionPolicyLocalService.dynamicQuery();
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
        return _paymentPromotionPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyModelImpl</code>.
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
        return _paymentPromotionPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyModelImpl</code>.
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
        return _paymentPromotionPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _paymentPromotionPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _paymentPromotionPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy fetchPaymentPromotionPolicy(long promotionIndex)
    {
        return _paymentPromotionPolicyLocalService.fetchPaymentPromotionPolicy(promotionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _paymentPromotionPolicyLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _paymentPromotionPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _paymentPromotionPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns a range of all the payment promotion policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @return the range of payment promotion policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PaymentPromotionPolicy> getPaymentPromotionPolicies(int start, int end)
    {
        return _paymentPromotionPolicyLocalService.getPaymentPromotionPolicies(start, end);
    }


    /**
     * Returns the number of payment promotion policies.
     *
     * @return the number of payment promotion policies
     */
    @Override
    public int getPaymentPromotionPoliciesCount()
    {
        return _paymentPromotionPolicyLocalService.getPaymentPromotionPoliciesCount();
    }


    /**
     * Returns the payment promotion policy with the primary key.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy
     * @throws PortalException if a payment promotion policy with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy getPaymentPromotionPolicy(long promotionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyLocalService.getPaymentPromotionPolicy(promotionIndex);
    }


    /**
     * Retrieves the payment promotion policy associated with a specific payment method.
     *
     * @param paymentMethod The payment method for which the promotion policy is to be
     *            retrieved.
     * @return The PaymentPromotionPolicy object corresponding to the specified payment
     *         method. If no policy is found, this method may return null or throw an
     *         exception, depending on the implementation. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy getPaymentPromotionPolicyByPaymentMethod(int paymentMethod)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException, com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentPromotionPolicyLocalService.getPaymentPromotionPolicyByPaymentMethod(paymentMethod);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Determines if a payment promotion policy is available for the specified payment
     * method.
     *
     * @param paymentMethod The payment method to check for a promotion policy.
     * @return True if a promotion policy exists for the given payment method, false
     *         otherwise.
     * @throws NoSuchPaymentPromotionPolicyException if the payment promotion policy does
     *             not exist.
     * @throws SystemException if a system error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean isPaymentPromotionPolicyAvailable(int paymentMethod)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException, com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentPromotionPolicyLocalService.isPaymentPromotionPolicyAvailable(paymentMethod);
    }


    /**
     * Updates the payment promotion policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentPromotionPolicy the payment promotion policy
     * @return the payment promotion policy that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicy updatePaymentPromotionPolicy(
            com.alepo.se.crm.pc.model.PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return _paymentPromotionPolicyLocalService.updatePaymentPromotionPolicy(paymentPromotionPolicy);
    }


    @Override
    public PaymentPromotionPolicyLocalService getWrappedService()
    {
        return _paymentPromotionPolicyLocalService;
    }


    @Override
    public void setWrappedService(PaymentPromotionPolicyLocalService paymentPromotionPolicyLocalService)
    {
        _paymentPromotionPolicyLocalService = paymentPromotionPolicyLocalService;
    }

    private PaymentPromotionPolicyLocalService _paymentPromotionPolicyLocalService;
}