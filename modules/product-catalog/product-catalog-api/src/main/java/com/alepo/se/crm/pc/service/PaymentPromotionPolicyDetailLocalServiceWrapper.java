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
 * Provides a wrapper for {@link PaymentPromotionPolicyDetailLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyDetailLocalService
 * @generated
 */
public class PaymentPromotionPolicyDetailLocalServiceWrapper
        implements
            PaymentPromotionPolicyDetailLocalService,
            ServiceWrapper<PaymentPromotionPolicyDetailLocalService>
{

    public PaymentPromotionPolicyDetailLocalServiceWrapper(PaymentPromotionPolicyDetailLocalService paymentPromotionPolicyDetailLocalService)
    {
        _paymentPromotionPolicyDetailLocalService = paymentPromotionPolicyDetailLocalService;
    }


    /**
     * Adds the payment promotion policy detail to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     * @return the payment promotion policy detail that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail addPaymentPromotionPolicyDetail(
            com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return _paymentPromotionPolicyDetailLocalService.addPaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    /**
     * Creates a new payment promotion policy detail with the primary key. Does not add
     * the payment promotion policy detail to the database.
     *
     * @param promotionDetailIndex the primary key for the new payment promotion policy
     *            detail
     * @return the new payment promotion policy detail
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail createPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        return _paymentPromotionPolicyDetailLocalService.createPaymentPromotionPolicyDetail(promotionDetailIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyDetailLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the payment promotion policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     * @throws PortalException if a payment promotion policy detail with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(long promotionDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyDetailLocalService.deletePaymentPromotionPolicyDetail(promotionDetailIndex);
    }


    /**
     * Deletes the payment promotion policy detail from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(
            com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return _paymentPromotionPolicyDetailLocalService.deletePaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    /**
     * Deletes the payment promotion policy detail associated with the given promotion
     * index. This method will remove the policy detail from the database.
     *
     * @param promotionIndex The index of the promotion for which the policy detail is to
     *            be deleted.
     * @throws SystemException if there is an error during the deletion
     *             process. @AIGeneratedComment.
     */
    @Override
    public void deletePaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _paymentPromotionPolicyDetailLocalService.deletePaymentPromotionPolicyDetailByPromotionIndex(promotionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyDetailLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _paymentPromotionPolicyDetailLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _paymentPromotionPolicyDetailLocalService.dynamicQuery();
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
        return _paymentPromotionPolicyDetailLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl</code>.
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
        return _paymentPromotionPolicyDetailLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl</code>.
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
        return _paymentPromotionPolicyDetailLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _paymentPromotionPolicyDetailLocalService.dynamicQueryCount(dynamicQuery);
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
        return _paymentPromotionPolicyDetailLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail fetchPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        return _paymentPromotionPolicyDetailLocalService.fetchPaymentPromotionPolicyDetail(promotionDetailIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _paymentPromotionPolicyDetailLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _paymentPromotionPolicyDetailLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _paymentPromotionPolicyDetailLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the payment promotion policy detail with the primary key.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws PortalException if a payment promotion policy detail with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetail(long promotionDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyDetailLocalService.getPaymentPromotionPolicyDetail(promotionDetailIndex);
    }


    /**
     * Retrieves a list of payment promotion policy details associated with a given
     * promotion index. This method fetches all the policy details that are linked to the
     * specified promotion.
     *
     * @param promotionIndex The index of the promotion for which policy details are
     *            requested.
     * @return A list of PaymentPromotionPolicyDetail objects associated with the given
     *         promotion index.
     * @throws SystemException if there is an error fetching the details from the
     *             database. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentPromotionPolicyDetailLocalService.getPaymentPromotionPolicyDetailByPromotionIndex(promotionIndex);
    }


    /**
     * Retrieves a specific payment promotion policy detail by its detail index and
     * promotion index. If the policy detail does not exist for the given indexes, this
     * method may return null.
     *
     * @param promotionDetailIndex The index of the promotion detail to retrieve.
     * @param promotionIndex The index of the promotion associated with the detail.
     * @return The requested PaymentPromotionPolicyDetail or null if not
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetailByPromotionIndex(long promotionDetailIndex,
            long promotionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentPromotionPolicyDetailLocalService.getPaymentPromotionPolicyDetailByPromotionIndex(promotionDetailIndex, promotionIndex);
    }


    /**
     * Returns a range of all the payment promotion policy details.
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
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of payment promotion policy details
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetails(int start, int end)
    {
        return _paymentPromotionPolicyDetailLocalService.getPaymentPromotionPolicyDetails(start, end);
    }


    /**
     * Returns the number of payment promotion policy details.
     *
     * @return the number of payment promotion policy details
     */
    @Override
    public int getPaymentPromotionPolicyDetailsCount()
    {
        return _paymentPromotionPolicyDetailLocalService.getPaymentPromotionPolicyDetailsCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentPromotionPolicyDetailLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the payment promotion policy detail in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentPromotionPolicyDetailLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     * @return the payment promotion policy detail that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail updatePaymentPromotionPolicyDetail(
            com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return _paymentPromotionPolicyDetailLocalService.updatePaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    @Override
    public PaymentPromotionPolicyDetailLocalService getWrappedService()
    {
        return _paymentPromotionPolicyDetailLocalService;
    }


    @Override
    public void setWrappedService(PaymentPromotionPolicyDetailLocalService paymentPromotionPolicyDetailLocalService)
    {
        _paymentPromotionPolicyDetailLocalService = paymentPromotionPolicyDetailLocalService;
    }

    private PaymentPromotionPolicyDetailLocalService _paymentPromotionPolicyDetailLocalService;
}