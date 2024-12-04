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

import com.alepo.se.crm.pc.model.Plan;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for Plan. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.PlanLocalServiceImpl</code> and is an access
 * point for service operations in application layer code running on the local server.
 * Methods of this service will not have security checks based on the propagated JAAS
 * credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PlanLocalService
 * @generated
 */
public class PlanLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PlanLocalServiceImpl</code> and rerun
     * ServiceBuilder to regenerate this class.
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
    public static Plan addPlan(Plan plan)
    {
        return getService().addPlan(plan);
    }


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
    public static void clearCache() throws com.alepo.se.crm.pc.exception.NoSuchPlanException, SystemException
    {
        getService().clearCache();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new plan with the primary key. Does not add the plan to the database.
     *
     * @param planIndex the primary key for the new plan
     * @return the new plan
     */
    public static Plan createPlan(long planIndex)
    {
        return getService().createPlan(planIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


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
    public static Plan deletePlan(long planIndex) throws PortalException
    {
        return getService().deletePlan(planIndex);
    }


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
    public static Plan deletePlan(Plan plan) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().deletePlan(plan);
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanModelImpl</code>.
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


    public static Plan fetchPlan(long planIndex)
    {
        return getService().fetchPlan(planIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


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
    public static List<Plan> getAllNonConfigRewordPolicyPlans() throws com.alepo.se.crm.pc.exception.NoSuchPlanException, SystemException
    {
        return getService().getAllNonConfigRewordPolicyPlans();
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
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the plan with the primary key.
     *
     * @param planIndex the primary key of the plan
     * @return the plan
     * @throws PortalException if a plan with the primary key could not be found
     */
    public static Plan getPlan(long planIndex) throws PortalException
    {
        return getService().getPlan(planIndex);
    }


    /**
     * Retrieves a plan by its name.
     *
     * @param planName The name of the plan to retrieve.
     * @return The Plan object corresponding to the given name, or null if no such plan
     *         exists.
     * @throws SystemException if a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static Plan getPlan(String planName) throws SystemException
    {
        return getService().getPlan(planName);
    }


    /**
     * Retrieves the name of the plan corresponding to the given index.
     *
     * @param planIndex The index of the plan whose name is to be retrieved.
     * @return The name of the plan, or null if no plan exists for the given index.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public static String getPlanName(Long planIndex) throws PortalException, SystemException
    {
        return getService().getPlanName(planIndex);
    }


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
    public static List<Plan> getPlans(int start, int end)
    {
        return getService().getPlans(start, end);
    }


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
    public static List<Plan> getPlansByBillingPolicy(long billingIndex) throws com.alepo.se.crm.pc.exception.NoSuchPlanException, SystemException
    {
        return getService().getPlansByBillingPolicy(billingIndex);
    }


    /**
     * Returns the number of plans.
     *
     * @return the number of plans
     */
    public static int getPlansCount()
    {
        return getService().getPlansCount();
    }


    /**
     * Checks if the plan with the given index is set to auto-approve.
     *
     * @param planIndex The index of the plan to check.
     * @return True if the plan is set to auto-approve, false otherwise.
     * @throws SystemException if a system-level error occurs.
     * @throws PortalException if a portal-specific error occurs. @AIGeneratedComment.
     */
    public static boolean isPlanAutoApprove(Long planIndex) throws PortalException, SystemException
    {
        return getService().isPlanAutoApprove(planIndex);
    }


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
    public static Plan updatePlan(Plan plan)
    {
        return getService().updatePlan(plan);
    }


    public static PlanLocalService getService()
    {
        return _service;
    }

    private static volatile PlanLocalService _service;
}