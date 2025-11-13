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
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.Plan;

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
 * Provides the local service interface for Plan. Methods of this service will not have
 * security checks based on the propagated JAAS credentials because this service can only
 * be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PlanLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PlanLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PlanLocalServiceImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     * Consume the plan local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link PlanLocalServiceUtil}
     * if injection and service tracking are not available.
     */

    /**
     * Adds the plan to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param plan the plan
     * @return the plan that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public Plan addPlan(Plan plan);


    /**
     * Clears the cache for the plan data.
     *
     * This method is used to remove all cached plan data to ensure that any subsequent
     * requests for plan information will receive the most up-to-date data from the
     * source.
     *
     * @throws SystemException if a system-level error occurs during cache clearing.
     * @throws NoSuchPlanException if the specified plan does not
     *             exist. @AIGeneratedComment.
     */
    public void clearCache() throws NoSuchPlanException, SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new plan with the primary key. Does not add the plan to the database.
     *
     * @param planIndex the primary key for the new plan
     * @return the new plan
     */
    @Transactional(enabled = false)
    public Plan createPlan(long planIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param planIndex the primary key of the plan
     * @return the plan that was removed
     * @throws PortalException if a plan with the primary key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public Plan deletePlan(long planIndex) throws PortalException;


    /**
     * Deletes the plan from the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param plan the plan
     * @return the plan that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public Plan deletePlan(Plan plan) throws AlepoRollBackException, SystemException;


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
     * <code>com.alepo.se.crm.pc.model.impl.PlanModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanModelImpl</code>.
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
    public Plan fetchPlan(long planIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves all plans that do not have a configuration reword policy set.
     *
     * This method is used to fetch all plans that are not governed by a specific reword
     * policy, usually for administrative or auditing purposes.
     *
     * @return A list of Plan objects that do not have a configuration reword policy.
     * @throws SystemException if a system-level error occurs.
     * @throws NoSuchPlanException if no such plans are found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Plan> getAllNonConfigRewordPolicyPlans() throws NoSuchPlanException, SystemException;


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
     * Returns the plan with the primary key.
     *
     * @param planIndex the primary key of the plan
     * @return the plan
     * @throws PortalException if a plan with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Plan getPlan(long planIndex) throws PortalException;


    /**
     * Retrieves a plan by its name.
     *
     * @param planName The name of the plan to retrieve.
     * @return The Plan object corresponding to the given name, or null if no such plan
     *         exists.
     * @throws SystemException if a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Plan getPlan(String planName) throws SystemException;


    /**
     * Retrieves the name of the plan corresponding to the given index.
     *
     * @param planIndex The index of the plan whose name is to be retrieved.
     * @return The name of the plan, or null if no plan exists for the given index.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getPlanName(Long planIndex) throws PortalException, SystemException;


    /**
     * Returns a range of all the plans.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @return the range of plans
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Plan> getPlans(int start, int end);


    /**
     * Retrieves a list of plans associated with a specific billing policy index.
     *
     * @param billingIndex The index of the billing policy to filter plans by.
     * @return A list of Plan objects that are associated with the specified billing
     *         policy.
     * @throws SystemException if a system-level error occurs.
     * @throws NoSuchPlanException if there are no plans associated with the given billing
     *             policy index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Plan> getPlansByBillingPolicy(long billingIndex) throws NoSuchPlanException, SystemException;


    /**
     * Returns the number of plans.
     *
     * @return the number of plans
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getPlansCount();


    /**
     * Checks if the plan with the given index is set to auto-approve.
     *
     * @param planIndex The index of the plan to check.
     * @return True if the plan is set to auto-approve, false otherwise.
     * @throws SystemException if a system-level error occurs.
     * @throws PortalException if a portal-specific error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isPlanAutoApprove(Long planIndex) throws PortalException, SystemException;


    /**
     * Updates the plan in the database or adds it if it does not yet exist. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanLocalServiceImpl for overloaded versions of
     * the method. If provided, use these entry points to the API, as the implementation
     * logic may require the additional parameters defined there.
     * </p>
     *
     * @param plan the plan
     * @return the plan that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public Plan updatePlan(Plan plan);
}