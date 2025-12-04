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
 * Provides a wrapper for {@link PlanContractMappingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PlanContractMappingLocalService
 * @generated
 */
public class PlanContractMappingLocalServiceWrapper implements PlanContractMappingLocalService, ServiceWrapper<PlanContractMappingLocalService>
{

    public PlanContractMappingLocalServiceWrapper(PlanContractMappingLocalService planContractMappingLocalService)
    {
        _planContractMappingLocalService = planContractMappingLocalService;
    }


    /**
     * Adds the plan contract mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMapping the plan contract mapping
     * @return the plan contract mapping that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping addPlanContractMapping(com.alepo.se.crm.pc.model.PlanContractMapping planContractMapping)
    {
        return _planContractMappingLocalService.addPlanContractMapping(planContractMapping);
    }


    /**
     * Creates an association between a plan and a contract in the system. This method
     * takes a plan index and a contract object and associates the two within the system's
     * database. If the association fails, a SystemException is thrown.
     *
     * @param planIndex The index of the plan to associate with a contract.
     * @param contractObj The contract object to associate with the plan.
     * @return The newly created PlanContractMapping object representing the association.
     * @throws SystemException if there is an error during the creation of the
     *             association. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping createContractAssociationWithPlan(long planIndex,
            com.alepo.se.crm.pc.model.Contract contractObj) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _planContractMappingLocalService.createContractAssociationWithPlan(planIndex, contractObj);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planContractMappingLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new plan contract mapping with the primary key. Does not add the plan
     * contract mapping to the database.
     *
     * @param planContractMappingIndex the primary key for the new plan contract mapping
     * @return the new plan contract mapping
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping createPlanContractMapping(long planContractMappingIndex)
    {
        return _planContractMappingLocalService.createPlanContractMapping(planContractMappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planContractMappingLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the plan contract mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping that was removed
     * @throws PortalException if a plan contract mapping with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping deletePlanContractMapping(long planContractMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planContractMappingLocalService.deletePlanContractMapping(planContractMappingIndex);
    }


    /**
     * Deletes the plan contract mapping from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMapping the plan contract mapping
     * @return the plan contract mapping that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping deletePlanContractMapping(com.alepo.se.crm.pc.model.PlanContractMapping planContractMapping)
    {
        return _planContractMappingLocalService.deletePlanContractMapping(planContractMapping);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _planContractMappingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _planContractMappingLocalService.dynamicQuery();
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
        return _planContractMappingLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanContractMappingModelImpl</code>.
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
        return _planContractMappingLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanContractMappingModelImpl</code>.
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
        return _planContractMappingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _planContractMappingLocalService.dynamicQueryCount(dynamicQuery);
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
        return _planContractMappingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping fetchPlanContractMapping(long planContractMappingIndex)
    {
        return _planContractMappingLocalService.fetchPlanContractMapping(planContractMappingIndex);
    }


    /**
     * Finds all plan-contract mappings for a given plan index. This method is used to
     * retrieve all mappings between plans and contracts that correspond to the specified
     * plan index. If there is an issue accessing the data, a SystemException is thrown.
     *
     * @param planIndex The plan index for which to find associated contract mappings.
     * @return A list of PlanContractMapping objects for the specified plan index.
     * @throws SystemException if there is a problem accessing the mappings in the
     *             database. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PlanContractMapping> findByPlan(long planIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _planContractMappingLocalService.findByPlan(planIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _planContractMappingLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of contracts associated with a given plan index. This method
     * queries the database to find all contracts linked to the specified plan. It is
     * useful for understanding the contractual obligations tied to a plan.
     *
     * @param planIndex The index of the plan for which to retrieve associated contracts.
     * @return A list of Contract objects associated with the specified plan
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.Contract> getContractsByPlan(long planIndex)
    {
        return _planContractMappingLocalService.getContractsByPlan(planIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _planContractMappingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _planContractMappingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planContractMappingLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the plan contract mapping with the primary key.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping
     * @throws PortalException if a plan contract mapping with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping getPlanContractMapping(long planContractMappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _planContractMappingLocalService.getPlanContractMapping(planContractMappingIndex);
    }


    /**
     * Returns a range of all the plan contract mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of plan contract mappings
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PlanContractMapping> getPlanContractMappings(int start, int end)
    {
        return _planContractMappingLocalService.getPlanContractMappings(start, end);
    }


    /**
     * Returns the number of plan contract mappings.
     *
     * @return the number of plan contract mappings
     */
    @Override
    public int getPlanContractMappingsCount()
    {
        return _planContractMappingLocalService.getPlanContractMappingsCount();
    }


    /**
     * Updates the plan contract mapping in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMapping the plan contract mapping
     * @return the plan contract mapping that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PlanContractMapping updatePlanContractMapping(com.alepo.se.crm.pc.model.PlanContractMapping planContractMapping)
    {
        return _planContractMappingLocalService.updatePlanContractMapping(planContractMapping);
    }


    @Override
    public PlanContractMappingLocalService getWrappedService()
    {
        return _planContractMappingLocalService;
    }


    @Override
    public void setWrappedService(PlanContractMappingLocalService planContractMappingLocalService)
    {
        _planContractMappingLocalService = planContractMappingLocalService;
    }

    private PlanContractMappingLocalService _planContractMappingLocalService;
}