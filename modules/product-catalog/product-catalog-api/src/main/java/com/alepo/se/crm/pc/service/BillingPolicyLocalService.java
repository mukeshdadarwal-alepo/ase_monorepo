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
import com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.model.ServiceOptions;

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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for BillingPolicy. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicyLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface BillingPolicyLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.BillingPolicyLocalServiceImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the billing policy local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * BillingPolicyLocalServiceUtil} if injection and service tracking are not available.
     */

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
    @Indexable(type = IndexableType.REINDEX)
    public BillingPolicy addBillingPolicy(BillingPolicy billingPolicy) throws AlepoRollBackException, NumberFormatException, SystemException;


    /**
     * Creates a new billing policy with the primary key. Does not add the billing policy
     * to the database.
     *
     * @param billingPolicyIndex the primary key for the new billing policy
     * @return the new billing policy
     */
    @Transactional(enabled = false)
    public BillingPolicy createBillingPolicy(long billingPolicyIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public BillingPolicy deleteBillingPolicy(BillingPolicy billingPolicy) throws AlepoRollBackException, PortalException, SystemException;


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
    @Indexable(type = IndexableType.DELETE)
    public BillingPolicy deleteBillingPolicy(long billingPolicyIndex) throws PortalException;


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
     * <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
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
    public BillingPolicy fetchBillingPolicy(long billingPolicyIndex);


    /**
     * Retrieves the freeze account policy associated with the given billing policy index.
     *
     * @param billingPolicyIndex The index of the billing policy.
     * @return The FreezeAccountPolicy object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public FreezeAccountPolicy fetchFreezeAccountPolicy(long billingPolicyIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a list of all active billing policies.
     *
     * @return An ArrayList of active BillingPolicy objects.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ArrayList<BillingPolicy> getActiveBillingPolicies() throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BillingPolicy> getBillingPolicies(int start, int end);


    /**
     * Returns the number of billing policies.
     *
     * @return the number of billing policies
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getBillingPoliciesCount();


    /**
     * Returns the billing policy with the primary key.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy
     * @throws PortalException if a billing policy with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BillingPolicy getBillingPolicy(long billingPolicyIndex) throws PortalException;


    /**
     * Retrieves the billing policy object based on its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The billing policy object if found, otherwise throws
     *         SystemException. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BillingPolicy getBillingPolicy(String billingPolicyName) throws SystemException;


    /**
     * Retrieves a list of billing policies associated with a specific tax type index.
     *
     * @param taxTypeIndex The index of the tax type used to filter billing policies.
     * @return A list of BillingPolicy objects that match the given tax type index.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policies are found for the given
     *             tax type index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex) throws NoSuchBillingPolicyException, SystemException;


    /**
     * Retrieves the name of the billing policy corresponding to the given index.
     *
     * @param billingPolicyIndex The index of the billing policy to retrieve the name for.
     * @return The name of the billing policy if found, otherwise throws PortalException
     *         or SystemException. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getBillingPolicyName(Long billingPolicyIndex) throws PortalException, SystemException;


    /**
     * Retrieves a billing policy by its name.
     *
     * @param billingPolicyName The name of the billing policy to retrieve.
     * @return The BillingPolicy object if found.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchBillingPolicyException If no billing policy is found with the given
     *             name. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BillingPolicy getBillingPolicyName(String billingPolicyName) throws NoSuchBillingPolicyException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Date getEndDate(long accountIndex, ServiceOptions serviceOption, Date startDate, Date dateStamp) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Date getEndDateOfRenewOption(int cycleDuration, int cyclesBeforeInvoicing, boolean billOnAnniversary, int cycleDate, boolean autoRenew,
            int recurringFeeCycle, Date startDate, Date dateStamp) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getProrateCoefficient(long billingPolicyIndex, Date servicEndDate, long serviceOptionIndex) throws PortalException, SystemException;


    /**
     * Checks if the provided billing policy includes an advance payment promotion type.
     *
     * @param billingPolicy The billing policy to check.
     * @return True if the billing policy includes an advance payment promotion, false
     *         otherwise. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean hasAdvancePaymentPromotionType(BillingPolicy billingPolicy);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public void isBillingPolicyAssociateWithSubscriber(Long billingPolicyIndex) throws AlepoRollBackException, SystemException;


    /**
     * Determines if the billing policy identified by the given index is cyclic.
     *
     * @param billingPolicyIndex The index of the billing policy to check for cyclic
     *            nature.
     * @return True if the billing policy is cyclic, false otherwise.
     * @throws PortalException If the billing policy index is invalid or not found.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isCyclic(Long billingPolicyIndex) throws PortalException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public BillingPolicy updateBillingPolicy(BillingPolicy billingPolicy) throws AlepoRollBackException, NumberFormatException, SystemException;
}