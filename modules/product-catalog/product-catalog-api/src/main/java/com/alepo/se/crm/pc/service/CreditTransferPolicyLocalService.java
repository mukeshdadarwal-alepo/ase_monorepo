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

import com.alepo.se.crm.pc.model.CreditTransferPolicy;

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
 * Provides the local service interface for CreditTransferPolicy. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicyLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface CreditTransferPolicyLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.CreditTransferPolicyLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the credit transfer policy local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * CreditTransferPolicyLocalServiceUtil} if injection and service tracking are not
     * available.
     */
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
    @Indexable(type = IndexableType.REINDEX)
    public CreditTransferPolicy addCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy);


    /**
     * Creates a new credit transfer policy with the primary key. Does not add the credit
     * transfer policy to the database.
     *
     * @param creditTransferPolicyIndex the primary key for the new credit transfer policy
     * @return the new credit transfer policy
     */
    @Transactional(enabled = false)
    public CreditTransferPolicy createCreditTransferPolicy(long creditTransferPolicyIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public CreditTransferPolicy deleteCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException;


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
    @Indexable(type = IndexableType.DELETE)
    public CreditTransferPolicy deleteCreditTransferPolicy(long creditTransferPolicyIndex) throws PortalException;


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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl</code>.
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
    public CreditTransferPolicy fetchCreditTransferPolicy(long creditTransferPolicyIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<CreditTransferPolicy> getCreditTransferPolicies(int start, int end);


    /**
     * Returns the number of credit transfer policies.
     *
     * @return the number of credit transfer policies
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getCreditTransferPoliciesCount();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<CreditTransferPolicy> getCreditTransferPolicy() throws SystemException;


    /**
     * Returns the credit transfer policy with the primary key.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy
     * @throws PortalException if a credit transfer policy with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public CreditTransferPolicy getCreditTransferPolicy(long creditTransferPolicyIndex) throws PortalException;


    /**
     * Retrieves a CreditTransferPolicy based on gifter and giftee plans.
     *
     * @param gifterPlan The plan of the gifter.
     * @param gifteePlan The plan of the giftee.
     * @return The CreditTransferPolicy, or null if not found.
     * @throws NoSuchCreditTransferPolicyException If the policy is not found.
     * @throws SystemException If a system error occurs.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public CreditTransferPolicy getGiftPolicyByGifterAndGifteePlan(String gifterPlan, String gifteePlan) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public CreditTransferPolicy getGiftPolicyForTransaction(String srcPlanIndex, String destPlanIndex) throws SystemException;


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
     * Checks if a credit transfer policy is currently active based on its start and end
     * dates.
     *
     * @param creditTransferPolicy The credit transfer policy to be checked.
     * @return true if the policy is currently active, false otherwise.
     * @throws SystemException if there's an error in the system.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isActiveCreditTransfer(CreditTransferPolicy creditTransferPolicy) throws SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public CreditTransferPolicy updateCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException;
}