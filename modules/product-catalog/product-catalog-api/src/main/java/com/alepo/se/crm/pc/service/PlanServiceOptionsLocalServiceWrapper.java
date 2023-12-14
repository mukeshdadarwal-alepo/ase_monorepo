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
     * clone existing PlanServiceOption from existing ServiceOption to new ServiceOption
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
     * Returns the plan service option entity based on plan index, service index and
     * service option index.
     *
     * @throws NoSuchPlanServiceOptionsException
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanServiceOptions getPlanServiceOptions(long planIndex, long serviceIndex, long serviceOptionIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.getPlanServiceOptions(planIndex, serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns the plan service option entity based on service option index.
     *
     * @throws NoSuchPlanServiceOptionsException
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
     * Returns the plan service option entity based on plan index
     *
     * @throws NoSuchPlanServiceOptionsException
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PlanServiceOptions> getPlanServiceOptionsListByPlan(long planIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _planServiceOptionsLocalService.getPlanServiceOptionsListByPlan(planIndex);
    }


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