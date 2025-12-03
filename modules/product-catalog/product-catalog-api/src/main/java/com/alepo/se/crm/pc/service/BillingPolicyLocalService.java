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
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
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
     * This method is used to fetch freeze policy associated with the billing policy.
     *
     * @param billingPolicyIndex
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public FreezeAccountPolicy fetchFreezeAccountPolicy(long billingPolicyIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * This method will return list of active billing policies.
     *
     * @return list of Billing Policy
     * @throws SystemException the system exception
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


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BillingPolicy getBillingPolicy(String billingPolicyName) throws SystemException;


    /**
     * This method will give Billing Policy details according to the TaxType Index.
     *
     * @param taxTypeIndex the tax type index
     * @return Billing Policy Object
     * @throws SystemException the system exception
     * @throws NoSuchBillingPolicyException the no such billing policy exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex) throws NoSuchBillingPolicyException, SystemException;


    /**
     * purpose of this function to return billing policy name on the base of billing
     * index.
     *
     * @param billingPolicyIndex the billing policy index
     * @return billing policy name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getBillingPolicyName(Long billingPolicyIndex) throws PortalException, SystemException;


    /**
     * This method will give Billing Policy details according to the billing Policy Name.
     *
     * @param billingPolicyName
     * @return
     * @throws SystemException
     * @throws NoSuchBillingPolicyException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BillingPolicy getBillingPolicyName(String billingPolicyName) throws NoSuchBillingPolicyException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Date getEndDate(long accountIndex, ServiceOptions serviceOption, Date startDate, Date dateStamp) throws PortalException, SystemException;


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
     * This method calculate proratedCofficent as per service start date and end date
     *
     * @param proratedCofficent
     * @return
     * @throws SystemException
     * @throws PortalException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getProrateCoefficient(long billingPolicyIndex, Date servicEndDate, long serviceOptionIndex) throws PortalException, SystemException;


    /**
     * Purpose of this function is to check given billing policy contain advance advance
     * payment discount type.
     *
     * @param billingPolicy the billing policy
     * @return true or false
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean hasAdvancePaymentPromotionType(BillingPolicy billingPolicy);


    /**
     * purpose of this function is to check wither given billing policy index is
     * associated with subscriber.
     *
     * @param billingPolicyIndex the billing policy index
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public void isBillingPolicyAssociateWithSubscriber(Long billingPolicyIndex) throws AlepoRollBackException, SystemException;


    /**
     * purpose of this function is to check wither given billing policy is cyclic.
     *
     * @param billingPolicyIndex the billing policy index
     * @return cyclic or not
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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