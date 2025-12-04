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

import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PlanBusinessRuleMapping. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.PlanBusinessRuleMappingLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PlanBusinessRuleMappingLocalService
 * @generated
 */
public class PlanBusinessRuleMappingLocalServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PlanBusinessRuleMappingLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */

    /**
     * Adds the plan business rule mapping to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was added
     */
    public static PlanBusinessRuleMapping addPlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return getService().addPlanBusinessRuleMapping(planBusinessRuleMapping);
    }


    /**
     * Adds business rules to a plan. The rules parameter contains rule indexes separated
     * by commas.
     */
    public static void addRulesToPlan(long planIndex, String rules, String ruleCombinationLogic, int priority) throws SystemException
    {
        getService().addRulesToPlan(planIndex, rules, ruleCombinationLogic, priority);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new plan business rule mapping with the primary key. Does not add the
     * plan business rule mapping to the database.
     *
     * @param planRuleMappingIndex the primary key for the new plan business rule mapping
     * @return the new plan business rule mapping
     */
    public static PlanBusinessRuleMapping createPlanBusinessRuleMapping(long planRuleMappingIndex)
    {
        return getService().createPlanBusinessRuleMapping(planRuleMappingIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the plan business rule mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping that was removed
     * @throws PortalException if a plan business rule mapping with the primary key could
     *             not be found
     */
    public static PlanBusinessRuleMapping deletePlanBusinessRuleMapping(long planRuleMappingIndex) throws PortalException
    {
        return getService().deletePlanBusinessRuleMapping(planRuleMappingIndex);
    }


    /**
     * Deletes the plan business rule mapping from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was removed
     */
    public static PlanBusinessRuleMapping deletePlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return getService().deletePlanBusinessRuleMapping(planBusinessRuleMapping);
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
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


    public static PlanBusinessRuleMapping fetchPlanBusinessRuleMapping(long planRuleMappingIndex)
    {
        return getService().fetchPlanBusinessRuleMapping(planRuleMappingIndex);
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
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the plan business rule mapping with the primary key.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping
     * @throws PortalException if a plan business rule mapping with the primary key could
     *             not be found
     */
    public static PlanBusinessRuleMapping getPlanBusinessRuleMapping(long planRuleMappingIndex) throws PortalException
    {
        return getService().getPlanBusinessRuleMapping(planRuleMappingIndex);
    }


    /**
     * Returns a range of all the plan business rule mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> getPlanBusinessRuleMappings(int start, int end)
    {
        return getService().getPlanBusinessRuleMappings(start, end);
    }


    /**
     * Returns the number of plan business rule mappings.
     *
     * @return the number of plan business rule mappings
     */
    public static int getPlanBusinessRuleMappingsCount()
    {
        return getService().getPlanBusinessRuleMappingsCount();
    }


    /**
     * Gets all rule mappings for a specific plan.
     */
    public static List<PlanBusinessRuleMapping> getPlanRuleMappings(long planIndex) throws SystemException
    {
        return getService().getPlanRuleMappings(planIndex);
    }


    /**
     * Gets all plans that use a specific business rule.
     */
    public static List<PlanBusinessRuleMapping> getPlansUsingRule(long businessRuleIndex) throws SystemException
    {
        return getService().getPlansUsingRule(businessRuleIndex);
    }


    /**
     * Removes all rule mappings for a specific plan.
     */
    public static void removePlanRuleMappings(long planIndex) throws SystemException
    {
        getService().removePlanRuleMappings(planIndex);
    }


    /**
     * Updates the plan business rule mapping in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was updated
     */
    public static PlanBusinessRuleMapping updatePlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return getService().updatePlanBusinessRuleMapping(planBusinessRuleMapping);
    }


    /**
     * Updates the rule combination logic for a plan.
     */
    public static void updateRuleCombinationLogic(long planIndex, String ruleCombinationLogic) throws SystemException
    {
        getService().updateRuleCombinationLogic(planIndex, ruleCombinationLogic);
    }


    public static PlanBusinessRuleMappingLocalService getService()
    {
        return _service;
    }

    private static volatile PlanBusinessRuleMappingLocalService _service;
}