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

import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PaymentPromotionPolicyDetail. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.PaymentPromotionPolicyDetailLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyDetailLocalService
 * @generated
 */
public class PaymentPromotionPolicyDetailLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PaymentPromotionPolicyDetailLocalServiceImpl
     * </code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static PaymentPromotionPolicyDetail addPaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return getService().addPaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    /**
     * Creates a new payment promotion policy detail with the primary key. Does not add
     * the payment promotion policy detail to the database.
     *
     * @param promotionDetailIndex the primary key for the new payment promotion policy
     *            detail
     * @return the new payment promotion policy detail
     */
    public static PaymentPromotionPolicyDetail createPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        return getService().createPaymentPromotionPolicyDetail(promotionDetailIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(long promotionDetailIndex) throws PortalException
    {
        return getService().deletePaymentPromotionPolicyDetail(promotionDetailIndex);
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
    public static PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return getService().deletePaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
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
    public static void deletePaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        getService().deletePaymentPromotionPolicyDetailByPromotionIndex(promotionIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl</code>.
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


    public static PaymentPromotionPolicyDetail fetchPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        return getService().fetchPaymentPromotionPolicyDetail(promotionDetailIndex);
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
     * Returns the payment promotion policy detail with the primary key.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws PortalException if a payment promotion policy detail with the primary key
     *             could not be found
     */
    public static PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetail(long promotionDetailIndex) throws PortalException
    {
        return getService().getPaymentPromotionPolicyDetail(promotionDetailIndex);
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
    public static List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        return getService().getPaymentPromotionPolicyDetailByPromotionIndex(promotionIndex);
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
    public static PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetailByPromotionIndex(long promotionDetailIndex, long promotionIndex)
            throws SystemException
    {
        return getService().getPaymentPromotionPolicyDetailByPromotionIndex(promotionDetailIndex, promotionIndex);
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
    public static List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetails(int start, int end)
    {
        return getService().getPaymentPromotionPolicyDetails(start, end);
    }


    /**
     * Returns the number of payment promotion policy details.
     *
     * @return the number of payment promotion policy details
     */
    public static int getPaymentPromotionPolicyDetailsCount()
    {
        return getService().getPaymentPromotionPolicyDetailsCount();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static PaymentPromotionPolicyDetail updatePaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return getService().updatePaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    public static PaymentPromotionPolicyDetailLocalService getService()
    {
        return _service;
    }

    private static volatile PaymentPromotionPolicyDetailLocalService _service;
}