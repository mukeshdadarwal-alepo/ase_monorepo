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
package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link RatePlanLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanLocalService
 * @generated
 */
public class RatePlanLocalServiceWrapper implements RatePlanLocalService, ServiceWrapper<RatePlanLocalService>
{

    public RatePlanLocalServiceWrapper(RatePlanLocalService ratePlanLocalService)
    {
        _ratePlanLocalService = ratePlanLocalService;
    }


    /**
     * Adds the rate plan to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan addRatePlan(com.alepo.se.crm.rc.model.RatePlan ratePlan)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanLocalService.addRatePlan(ratePlan);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new rate plan with the primary key. Does not add the rate plan to the
     * database.
     *
     * @param ratePlanIndex the primary key for the new rate plan
     * @return the new rate plan
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan createRatePlan(long ratePlanIndex)
    {
        return _ratePlanLocalService.createRatePlan(ratePlanIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the rate plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan that was removed
     * @throws PortalException if a rate plan with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan deleteRatePlan(long ratePlanIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanLocalService.deleteRatePlan(ratePlanIndex);
    }


    /**
     * Deletes the rate plan from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan deleteRatePlan(com.alepo.se.crm.rc.model.RatePlan ratePlan)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanLocalService.deleteRatePlan(ratePlan);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _ratePlanLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _ratePlanLocalService.dynamicQuery();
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
        return _ratePlanLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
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
        return _ratePlanLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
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
        return _ratePlanLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _ratePlanLocalService.dynamicQueryCount(dynamicQuery);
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
        return _ratePlanLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.RatePlan fetchRatePlan(long ratePlanIndex)
    {
        return _ratePlanLocalService.fetchRatePlan(ratePlanIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _ratePlanLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _ratePlanLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _ratePlanLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the rate plan with the primary key.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan
     * @throws PortalException if a rate plan with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan getRatePlan(long ratePlanIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanLocalService.getRatePlan(ratePlanIndex);
    }


    /**
     * Retrieves a rate plan by its unique name. Throws a SystemException if there is an
     * issue accessing the data.
     *
     * @param name The name of the rate plan to retrieve.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan getRatePlan(String name) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanLocalService.getRatePlan(name);
    }


    /**
     * Retrieves a rate plan by its name and associated identifiers for the rating group
     * and service. Throws a SystemException if there is an issue accessing the data.
     *
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @param serviceIdentifier The identifier for the service.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan getRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanLocalService.getRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier);
    }


    /**
     * Retrieves a list of rate plans associated with a specific rating group identifier.
     * Throws a SystemException if there is an issue accessing the data.
     *
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @return A list of RatePlan objects associated with the given rating group
     *         identifier.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.RatePlan> getRatePlanByRatingGroupIdentifier(int ratingGroupIdentifier)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanLocalService.getRatePlanByRatingGroupIdentifier(ratingGroupIdentifier);
    }


    /**
     * Retrieves a list of rate plans associated with a specific service identifier.
     * Throws a SystemException if there is an issue accessing the data.
     *
     * @param serviceIdentifier The identifier for the service.
     * @return A list of RatePlan objects associated with the given service identifier.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.RatePlan> getRatePlanByServiceIdentifier(int serviceIdentifier)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanLocalService.getRatePlanByServiceIdentifier(serviceIdentifier);
    }


    /**
     * Returns a range of all the rate plans.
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of rate plans
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.RatePlan> getRatePlans(int start, int end)
    {
        return _ratePlanLocalService.getRatePlans(start, end);
    }


    /**
     * Returns the number of rate plans.
     *
     * @return the number of rate plans
     */
    @Override
    public int getRatePlansCount()
    {
        return _ratePlanLocalService.getRatePlansCount();
    }


    /**
     * Updates the rate plan in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlan updateRatePlan(com.alepo.se.crm.rc.model.RatePlan ratePlan)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanLocalService.updateRatePlan(ratePlan);
    }


    @Override
    public RatePlanLocalService getWrappedService()
    {
        return _ratePlanLocalService;
    }


    @Override
    public void setWrappedService(RatePlanLocalService ratePlanLocalService)
    {
        _ratePlanLocalService = ratePlanLocalService;
    }

    private RatePlanLocalService _ratePlanLocalService;
}