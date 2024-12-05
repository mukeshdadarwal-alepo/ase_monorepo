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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PlanServiceOptionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptionsLocalService
 * @generated
 */
public class PlanServiceOptionsLocalServiceWrapper implements PlanServiceOptionsLocalService, ServiceWrapper<PlanServiceOptionsLocalService>
{

    public PlanServiceOptionsLocalServiceWrapper(PlanServiceOptionsLocalService planServiceOptionsLocalService)
    {
        _planServiceOptionsLocalService = planServiceOptionsLocalService;
    }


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
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions addPlanServiceOptions(com.alepo.se.crm.pc.model.PlanServiceOptions planServiceOptions)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.addPlanServiceOptions(planServiceOptions);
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
    @Override
    public void clonePlanServiceOption(long oldServiceOptionIndex, long newServiceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _planServiceOptionsLocalService.clonePlanServiceOption(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planServiceOptionsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new plan service options with the primary key. Does not add the plan
     * service options to the database.
     *
     * @param planServiceOptionIndex the primary key for the new plan service options
     * @return the new plan service options
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions createPlanServiceOptions(long planServiceOptionIndex)
    {
        return _planServiceOptionsLocalService.createPlanServiceOptions(planServiceOptionIndex);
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
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions createServiceOptionAssociationWithPlan(long planIndex,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.createServiceOptionAssociationWithPlan(planIndex, serviceOption);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planServiceOptionsLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions deletePlanServiceOptions(long planServiceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planServiceOptionsLocalService.deletePlanServiceOptions(planServiceOptionIndex);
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
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions deletePlanServiceOptions(com.alepo.se.crm.pc.model.PlanServiceOptions planServiceOptions)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.deletePlanServiceOptions(planServiceOptions);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _planServiceOptionsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _planServiceOptionsLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _planServiceOptionsLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _planServiceOptionsLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _planServiceOptionsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _planServiceOptionsLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _planServiceOptionsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions fetchPlanServiceOptions(long planServiceOptionIndex)
    {
        return _planServiceOptionsLocalService.fetchPlanServiceOptions(planServiceOptionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _planServiceOptionsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _planServiceOptionsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _planServiceOptionsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planServiceOptionsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the plan service options with the primary key.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options
     * @throws PortalException if a plan service options with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions getPlanServiceOptions(long planServiceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planServiceOptionsLocalService.getPlanServiceOptions(planServiceOptionIndex);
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
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions getPlanServiceOptions(long planIndex, long serviceIndex, long serviceOptionIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.getPlanServiceOptions(planIndex, serviceIndex, serviceOptionIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PlanServiceOptions> getPlanServiceOptionsByServiceOption(long serviceOptionIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.getPlanServiceOptionsByServiceOption(serviceOptionIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PlanServiceOptions> getPlanServiceOptionses(int start, int end)
    {
        return _planServiceOptionsLocalService.getPlanServiceOptionses(start, end);
    }


    /**
     * Returns the number of plan service optionses.
     *
     * @return the number of plan service optionses
     */
    @Override
    public int getPlanServiceOptionsesCount()
    {
        return _planServiceOptionsLocalService.getPlanServiceOptionsesCount();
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PlanServiceOptions> getPlanServiceOptionsListByPlan(long planIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.getPlanServiceOptionsListByPlan(planIndex);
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
    @Override
    public boolean isServiceAssociated(long serviceIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.isServiceAssociated(serviceIndex);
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
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions updatePlanServiceOptions(com.alepo.se.crm.pc.model.PlanServiceOptions planServiceOptions)
    {
        return _planServiceOptionsLocalService.updatePlanServiceOptions(planServiceOptions);
    }


    @Override
    public PlanServiceOptionsLocalService getWrappedService()
    {
        return _planServiceOptionsLocalService;
    }


    @Override
    public void setWrappedService(PlanServiceOptionsLocalService planServiceOptionsLocalService)
    {
        _planServiceOptionsLocalService = planServiceOptionsLocalService;
    }

    private PlanServiceOptionsLocalService _planServiceOptionsLocalService;
}