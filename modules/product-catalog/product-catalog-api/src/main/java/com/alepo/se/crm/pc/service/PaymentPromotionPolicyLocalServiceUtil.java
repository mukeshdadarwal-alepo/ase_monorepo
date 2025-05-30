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

import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PaymentPromotionPolicy. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.PaymentPromotionPolicyLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyLocalService
 * @generated
 */
public class PaymentPromotionPolicyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PaymentPromotionPolicyLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static PaymentPromotionPolicy addPaymentPromotionPolicy(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return getService().addPaymentPromotionPolicy(paymentPromotionPolicy);
    }


    /**
     * Creates a new payment promotion policy with the primary key. Does not add the
     * payment promotion policy to the database.
     *
     * @param promotionIndex the primary key for the new payment promotion policy
     * @return the new payment promotion policy
     */
    public static PaymentPromotionPolicy createPaymentPromotionPolicy(long promotionIndex)
    {
        return getService().createPaymentPromotionPolicy(promotionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static PaymentPromotionPolicy deletePaymentPromotionPolicy(long promotionIndex) throws PortalException
    {
        return getService().deletePaymentPromotionPolicy(promotionIndex);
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
    public static PaymentPromotionPolicy deletePaymentPromotionPolicy(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return getService().deletePaymentPromotionPolicy(paymentPromotionPolicy);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static PaymentPromotionPolicy fetchPaymentPromotionPolicy(long promotionIndex)
    {
        return getService().fetchPaymentPromotionPolicy(promotionIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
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
    public static List<PaymentPromotionPolicy> getPaymentPromotionPolicies(int start, int end)
    {
        return getService().getPaymentPromotionPolicies(start, end);
    }


    /**
     * Returns the number of payment promotion policies.
     *
     * @return the number of payment promotion policies
     */
    public static int getPaymentPromotionPoliciesCount()
    {
        return getService().getPaymentPromotionPoliciesCount();
    }


    /**
     * Returns the payment promotion policy with the primary key.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy
     * @throws PortalException if a payment promotion policy with the primary key could
     *             not be found
     */
    public static PaymentPromotionPolicy getPaymentPromotionPolicy(long promotionIndex) throws PortalException
    {
        return getService().getPaymentPromotionPolicy(promotionIndex);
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
    public static PaymentPromotionPolicy getPaymentPromotionPolicyByPaymentMethod(int paymentMethod)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException, SystemException
    {
        return getService().getPaymentPromotionPolicyByPaymentMethod(paymentMethod);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static boolean isPaymentPromotionPolicyAvailable(int paymentMethod)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException, SystemException
    {
        return getService().isPaymentPromotionPolicyAvailable(paymentMethod);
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
    public static PaymentPromotionPolicy updatePaymentPromotionPolicy(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return getService().updatePaymentPromotionPolicy(paymentPromotionPolicy);
    }


    public static PaymentPromotionPolicyLocalService getService()
    {
        return _service;
    }

    private static volatile PaymentPromotionPolicyLocalService _service;
}