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

import com.alepo.se.crm.pc.model.PlanServiceOptions;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PlanServiceOptions. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.PlanServiceOptionsLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptionsLocalService
 * @generated
 */
public class PlanServiceOptionsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PlanServiceOptionsLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the plan service options to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptions the plan service options
     * @return the plan service options that was added
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static PlanServiceOptions addPlanServiceOptions(PlanServiceOptions planServiceOptions)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().addPlanServiceOptions(planServiceOptions);
    }


    /**
     * Clones the plan service option from an old service option index to a new service
     * option index. This method is used to duplicate the configuration of a plan service
     * option for a different service option.
     *
     * @param oldServiceOptionIndex The index of the existing service option to clone
     *            from.
     * @param newServiceOptionIndex The index where the new cloned service option will be
     *            created.
     * @throws SystemException If there is a system-level error during the clone
     *             operation.
     * @throws AlepoRollBackException If there is an error that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    public static void clonePlanServiceOption(long oldServiceOptionIndex, long newServiceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().clonePlanServiceOption(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new plan service options with the primary key. Does not add the plan
     * service options to the database.
     *
     * @param planServiceOptionIndex the primary key for the new plan service options
     * @return the new plan service options
     */
    public static PlanServiceOptions createPlanServiceOptions(long planServiceOptionIndex)
    {
        return getService().createPlanServiceOptions(planServiceOptionIndex);
    }


    /**
     * Creates an association between a plan and a service option. This method facilitates
     * the linking of a specific service option to a plan, which is a common operation
     * during plan setup and modification.
     *
     * @param planIndex The index of the plan to which the service option will be
     *            associated.
     * @param serviceOption The ServiceOptions object representing the service option to
     *            be associated.
     * @return The created PlanServiceOptions object representing the new
     *         association. @AIGeneratedComment.
     */
    public static PlanServiceOptions createServiceOptionAssociationWithPlan(long planIndex, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().createServiceOptionAssociationWithPlan(planIndex, serviceOption);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the plan service options with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options that was removed
     * @throws PortalException if a plan service options with the primary key could not be
     *             found
     */
    public static PlanServiceOptions deletePlanServiceOptions(long planServiceOptionIndex) throws PortalException
    {
        return getService().deletePlanServiceOptions(planServiceOptionIndex);
    }


    /**
     * Deletes the plan service options from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptions the plan service options
     * @return the plan service options that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    public static PlanServiceOptions deletePlanServiceOptions(PlanServiceOptions planServiceOptions)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().deletePlanServiceOptions(planServiceOptions);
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanServiceOptionsModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanServiceOptionsModelImpl</code>.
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


    public static PlanServiceOptions fetchPlanServiceOptions(long planServiceOptionIndex)
    {
        return getService().fetchPlanServiceOptions(planServiceOptionIndex);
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
     * Returns the plan service options with the primary key.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options
     * @throws PortalException if a plan service options with the primary key could not be
     *             found
     */
    public static PlanServiceOptions getPlanServiceOptions(long planServiceOptionIndex) throws PortalException
    {
        return getService().getPlanServiceOptions(planServiceOptionIndex);
    }


    /**
     * Retrieves a specific plan service option using plan index, service index, and
     * service option index. This method allows for precise retrieval of a plan service
     * option, which is useful when editing or viewing detailed information about a plan's
     * service option.
     *
     * @param planIndex The index of the plan to which the service option is associated.
     * @param serviceIndex The index of the service within the plan.
     * @param serviceOptionIndex The index of the service option to be retrieved.
     * @return The PlanServiceOptions object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    public static PlanServiceOptions getPlanServiceOptions(long planIndex, long serviceIndex, long serviceOptionIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, SystemException
    {
        return getService().getPlanServiceOptions(planIndex, serviceIndex, serviceOptionIndex);
    }


    /**
     * Retrieves a list of plan service options for a specific service option index. This
     * method is primarily used to obtain all plans that include a particular service
     * option, which can be useful in plan management and reporting.
     *
     * @param serviceOptionIndex The index of the service option for which plans are to be
     *            retrieved.
     * @return A list of PlanServiceOptions that include the specified service option
     *         index. @AIGeneratedComment.
     */
    public static List<PlanServiceOptions> getPlanServiceOptionsByServiceOption(long serviceOptionIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, SystemException
    {
        return getService().getPlanServiceOptionsByServiceOption(serviceOptionIndex);
    }


    /**
     * Returns a range of all the plan service optionses.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of plan service optionses
     */
    public static List<PlanServiceOptions> getPlanServiceOptionses(int start, int end)
    {
        return getService().getPlanServiceOptionses(start, end);
    }


    /**
     * Returns the number of plan service optionses.
     *
     * @return the number of plan service optionses
     */
    public static int getPlanServiceOptionsesCount()
    {
        return getService().getPlanServiceOptionsesCount();
    }


    /**
     * Retrieves a list of plan service options associated with a given plan index. This
     * method is used to fetch all service options linked to a specific plan, which could
     * be used for displaying or editing plan details.
     *
     * @param planIndex The index of the plan for which service options are to be
     *            retrieved.
     * @return A list of PlanServiceOptions associated with the specified plan index.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     * @throws NoSuchPlanServiceOptionsException If no service options are found for the
     *             given plan index. @AIGeneratedComment.
     */
    public static List<PlanServiceOptions> getPlanServiceOptionsListByPlan(long planIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, SystemException
    {
        return getService().getPlanServiceOptionsListByPlan(planIndex);
    }


    /**
     * Checks if a service is associated with any plan service options. This method is
     * used to determine whether a particular service is currently in use within any plan,
     * which is useful for validation before service modifications or deletions.
     *
     * @param serviceIndex The index of the service to check for associations.
     * @return True if the service is associated with any plan service options, false
     *         otherwise.
     * @throws SystemException If there is a system-level error during the
     *             check. @AIGeneratedComment.
     */
    public static boolean isServiceAssociated(long serviceIndex) throws SystemException
    {
        return getService().isServiceAssociated(serviceIndex);
    }


    /**
     * Updates the plan service options in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptions the plan service options
     * @return the plan service options that was updated
     */
    public static PlanServiceOptions updatePlanServiceOptions(PlanServiceOptions planServiceOptions)
    {
        return getService().updatePlanServiceOptions(planServiceOptions);
    }


    public static PlanServiceOptionsLocalService getService()
    {
        return _service;
    }

    private static volatile PlanServiceOptionsLocalService _service;
}