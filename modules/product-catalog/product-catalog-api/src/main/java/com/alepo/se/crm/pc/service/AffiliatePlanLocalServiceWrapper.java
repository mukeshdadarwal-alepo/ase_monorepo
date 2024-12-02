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
 * Provides a wrapper for {@link AffiliatePlanLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatePlanLocalService
 * @generated
 */
public class AffiliatePlanLocalServiceWrapper implements AffiliatePlanLocalService, ServiceWrapper<AffiliatePlanLocalService>
{

    public AffiliatePlanLocalServiceWrapper(AffiliatePlanLocalService affiliatePlanLocalService)
    {
        _affiliatePlanLocalService = affiliatePlanLocalService;
    }


    /**
     * Adds the affiliate plan to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliatePlan the affiliate plan
     * @return the affiliate plan that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.AffiliatePlan addAffiliatePlan(com.alepo.se.crm.pc.model.AffiliatePlan affiliatePlan)
    {
        return _affiliatePlanLocalService.addAffiliatePlan(affiliatePlan);
    }


    /**
     * Creates a new affiliate plan with the primary key. Does not add the affiliate plan
     * to the database.
     *
     * @param affiliatePlanIndex the primary key for the new affiliate plan
     * @return the new affiliate plan
     */
    @Override
    public com.alepo.se.crm.pc.model.AffiliatePlan createAffiliatePlan(long affiliatePlanIndex)
    {
        return _affiliatePlanLocalService.createAffiliatePlan(affiliatePlanIndex);
    }


    /**
     * Creates a new mapping between an affiliate and a plan using the provided indices.
     * This method is exposed publicly to allow the creation of new associations.
     *
     * @param planIndex The index of the plan to which the affiliate will be mapped.
     * @param affiliateIndex The index of the affiliate to be mapped to the plan.
     * @throws SystemException if there is an error during the mapping
     *             creation. @AIGeneratedComment.
     */
    @Override
    public void createAffiliatePlanMaping(long planIndex, String affiliateIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _affiliatePlanLocalService.createAffiliatePlanMaping(planIndex, affiliateIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatePlanLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the affiliate plan from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliatePlan the affiliate plan
     * @return the affiliate plan that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.AffiliatePlan deleteAffiliatePlan(com.alepo.se.crm.pc.model.AffiliatePlan affiliatePlan)
    {
        return _affiliatePlanLocalService.deleteAffiliatePlan(affiliatePlan);
    }


    /**
     * Deletes the affiliate plan with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan that was removed
     * @throws PortalException if a affiliate plan with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.AffiliatePlan deleteAffiliatePlan(long affiliatePlanIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatePlanLocalService.deleteAffiliatePlan(affiliatePlanIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatePlanLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _affiliatePlanLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _affiliatePlanLocalService.dynamicQuery();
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
        return _affiliatePlanLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.AffiliatePlanModelImpl</code>.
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
        return _affiliatePlanLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.AffiliatePlanModelImpl</code>.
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
        return _affiliatePlanLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _affiliatePlanLocalService.dynamicQueryCount(dynamicQuery);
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
        return _affiliatePlanLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.AffiliatePlan fetchAffiliatePlan(long affiliatePlanIndex)
    {
        return _affiliatePlanLocalService.fetchAffiliatePlan(affiliatePlanIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _affiliatePlanLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the affiliate plan with the primary key.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan
     * @throws PortalException if a affiliate plan with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.AffiliatePlan getAffiliatePlan(long affiliatePlanIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatePlanLocalService.getAffiliatePlan(affiliatePlanIndex);
    }


    /**
     * Returns a range of all the affiliate plans.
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
     * <code>com.alepo.se.crm.pc.model.impl.AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of affiliate plans
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.AffiliatePlan> getAffiliatePlans(int start, int end)
    {
        return _affiliatePlanLocalService.getAffiliatePlans(start, end);
    }


    /**
     * Retrieves a list of AffiliatePlan objects associated with the specified plan index.
     *
     * @param planIndex The index of the plan for which to retrieve the affiliate plans.
     * @return A list of AffiliatePlan objects associated with the given plan index.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.AffiliatePlan> getAffiliatePlans(long planIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatePlanLocalService.getAffiliatePlans(planIndex);
    }


    /**
     * Returns the number of affiliate plans.
     *
     * @return the number of affiliate plans
     */
    @Override
    public int getAffiliatePlansCount()
    {
        return _affiliatePlanLocalService.getAffiliatePlansCount();
    }


    /**
     * Retrieves a list of affiliate IDs associated with the given plan index.
     *
     * @param planIndex The index of the plan for which to retrieve associated affiliates.
     * @return A list of affiliate IDs associated with the plan index.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Long> getAffiliates(long planIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatePlanLocalService.getAffiliates(planIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _affiliatePlanLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _affiliatePlanLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatePlanLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Removes the mapping between an affiliate and a plan using the plan's index. This
     * method deletes the association from the persistent store.
     *
     * @param planIndex The index of the plan for which the affiliate plan mapping should
     *            be removed.
     * @throws SystemException if there is an error performing the removal
     *             operation. @AIGeneratedComment.
     */
    @Override
    public void removeAffiliatePlanMapping(long planIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _affiliatePlanLocalService.removeAffiliatePlanMapping(planIndex);
    }


    /**
     * Updates the affiliate plan in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliatePlan the affiliate plan
     * @return the affiliate plan that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.AffiliatePlan updateAffiliatePlan(com.alepo.se.crm.pc.model.AffiliatePlan affiliatePlan)
    {
        return _affiliatePlanLocalService.updateAffiliatePlan(affiliatePlan);
    }


    @Override
    public AffiliatePlanLocalService getWrappedService()
    {
        return _affiliatePlanLocalService;
    }


    @Override
    public void setWrappedService(AffiliatePlanLocalService affiliatePlanLocalService)
    {
        _affiliatePlanLocalService = affiliatePlanLocalService;
    }

    private AffiliatePlanLocalService _affiliatePlanLocalService;
}