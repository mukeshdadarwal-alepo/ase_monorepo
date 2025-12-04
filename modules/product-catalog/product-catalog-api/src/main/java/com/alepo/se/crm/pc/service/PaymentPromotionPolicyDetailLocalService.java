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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.*;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for PaymentPromotionPolicyDetail. Methods of this
 * service will not have security checks based on the propagated JAAS credentials because
 * this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyDetailLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PaymentPromotionPolicyDetailLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PaymentPromotionPolicyDetailLocalServiceImpl
     * </code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the payment promotion policy detail local service via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * PaymentPromotionPolicyDetailLocalServiceUtil} if injection and service tracking are
     * not available.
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
    @Indexable(type = IndexableType.REINDEX)
    public PaymentPromotionPolicyDetail addPaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail);


    /**
     * Creates a new payment promotion policy detail with the primary key. Does not add
     * the payment promotion policy detail to the database.
     *
     * @param promotionDetailIndex the primary key for the new payment promotion policy
     *            detail
     * @return the new payment promotion policy detail
     */
    @Transactional(enabled = false)
    public PaymentPromotionPolicyDetail createPaymentPromotionPolicyDetail(long promotionDetailIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(long promotionDetailIndex) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public PaymentPromotionPolicyDetail deletePaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail);


    /**
     * Deletes the payment promotion policy detail associated with the given promotion
     * index. This method will remove the policy detail from the database.
     *
     * @param promotionIndex The index of the promotion for which the policy detail is to
     *            be deleted.
     * @throws SystemException if there is an error during the deletion
     *             process. @AIGeneratedComment.
     */
    public void deletePaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PaymentPromotionPolicyDetail fetchPaymentPromotionPolicyDetail(long promotionDetailIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * Returns the payment promotion policy detail with the primary key.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws PortalException if a payment promotion policy detail with the primary key
     *             could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetail(long promotionDetailIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetailByPromotionIndex(long promotionDetailIndex, long promotionIndex)
            throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetails(int start, int end);


    /**
     * Returns the number of payment promotion policy details.
     *
     * @return the number of payment promotion policy details
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getPaymentPromotionPolicyDetailsCount();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.REINDEX)
    public PaymentPromotionPolicyDetail updatePaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail);
}