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
import com.alepo.se.crm.pc.model.DiscountPolicies;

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
 * Provides the local service interface for DiscountPolicies. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see DiscountPoliciesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface DiscountPoliciesLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.DiscountPoliciesLocalServiceImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the discount policies local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * DiscountPoliciesLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the discount policies to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicies the discount policies
     * @return the discount policies that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public DiscountPolicies addDiscountPolicies(DiscountPolicies discountPolicies) throws SystemException;


    /**
     * Creates a new discount policies with the primary key. Does not add the discount
     * policies to the database.
     *
     * @param discountPolicyIndex the primary key for the new discount policies
     * @return the new discount policies
     */
    @Transactional(enabled = false)
    public DiscountPolicies createDiscountPolicies(long discountPolicyIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Deletes the discount policies from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicies the discount policies
     * @return the discount policies that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public DiscountPolicies deleteDiscountPolicies(DiscountPolicies discountPolicies) throws AlepoRollBackException, SystemException;


    /**
     * Deletes the discount policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies that was removed
     * @throws PortalException if a discount policies with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public DiscountPolicies deleteDiscountPolicies(long discountPolicyIndex) throws PortalException;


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
     * <code>com.alepo.se.crm.pc.model.impl.DiscountPoliciesModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.DiscountPoliciesModelImpl</code>.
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
    public DiscountPolicies fetchDiscountPolicies(long discountPolicyIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a list of all active discount policies. This method compiles a list of
     * discount policies that are currently active and available for use.
     *
     * @return A List of DiscountPolicies that are active.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<DiscountPolicies> getActiveDiscountPolicies() throws SystemException;


    /**
     * Returns the discount policies with the primary key.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies
     * @throws PortalException if a discount policies with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DiscountPolicies getDiscountPolicies(long discountPolicyIndex) throws PortalException;


    /**
     * Retrieves a discount policy by its name. This method searches for a discount policy
     * that matches the given name and returns it if found.
     *
     * @param discountPolicyName The name of the discount policy to retrieve.
     * @return The DiscountPolicies object corresponding to the given name, or null if no
     *         matching policy is found.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DiscountPolicies getDiscountPolicies(String discountPolicyName) throws SystemException;


    /**
     * Retrieves the discount policies based on the number of rentals. This method fetches
     * discount policies that are applicable for a specific number of rental transactions.
     *
     * @param noOfRentals The number of rentals to find applicable discount policies for.
     * @return DiscountPolicies object containing the applicable discount policies.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DiscountPolicies getDiscountPoliciesByNoOfRentals(int noOfRentals) throws SystemException;


    /**
     * Returns a range of all the discount policieses.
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
     * <code>com.alepo.se.crm.pc.model.impl.DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of discount policieses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<DiscountPolicies> getDiscountPolicieses(int start, int end);


    /**
     * Returns the number of discount policieses.
     *
     * @return the number of discount policieses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getDiscountPoliciesesCount();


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
     * Checks if the discount policy identified by the index is of the type 'Advance
     * Payment Promotion'. This method is used to determine if a particular discount
     * policy encourages advance payments.
     *
     * @param discountPolicyIndex The index of the discount policy to check.
     * @return True if the discount policy is an 'Advance Payment Promotion' type, false
     *         otherwise.
     * @throws PortalException if the discount policy index is not valid.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isAdvancePaymentPromotionType(long discountPolicyIndex) throws PortalException, SystemException;


    /**
     * Checks for the existence of a discount policy with the given index. This method is
     * used to verify if a discount policy with the specified index already exists to
     * prevent duplicates.
     *
     * @param discountPolicyIndex The index of the discount policy to check for
     *            duplication.
     * @return True if a duplicate discount policy exists, false otherwise.
     * @throws NumberFormatException if the discount policy index is not a valid number.
     * @throws SystemException if there is an error accessing the policy
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isDuplicateDiscoutType(String discountPolicyIndex) throws NumberFormatException, SystemException;


    /**
     * Updates the discount policies in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DiscountPoliciesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param discountPolicies the discount policies
     * @return the discount policies that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public DiscountPolicies updateDiscountPolicies(DiscountPolicies discountPolicies);
}