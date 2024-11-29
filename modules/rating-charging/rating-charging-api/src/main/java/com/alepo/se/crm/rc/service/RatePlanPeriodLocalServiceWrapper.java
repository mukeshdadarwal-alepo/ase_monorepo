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
 * Provides a wrapper for {@link RatePlanPeriodLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanPeriodLocalService
 * @generated
 */
public class RatePlanPeriodLocalServiceWrapper implements RatePlanPeriodLocalService, ServiceWrapper<RatePlanPeriodLocalService>
{

    public RatePlanPeriodLocalServiceWrapper(RatePlanPeriodLocalService ratePlanPeriodLocalService)
    {
        _ratePlanPeriodLocalService = ratePlanPeriodLocalService;
    }


    /**
     * Adds the rate plan period to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanPeriodLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlanPeriod the rate plan period
     * @return the rate plan period that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlanPeriod addRatePlanPeriod(com.alepo.se.crm.rc.model.RatePlanPeriod ratePlanPeriod)
    {
        return _ratePlanPeriodLocalService.addRatePlanPeriod(ratePlanPeriod);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanPeriodLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new rate plan period with the primary key. Does not add the rate plan
     * period to the database.
     *
     * @param ratePlanPeriodPK the primary key for the new rate plan period
     * @return the new rate plan period
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlanPeriod createRatePlanPeriod(com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK ratePlanPeriodPK)
    {
        return _ratePlanPeriodLocalService.createRatePlanPeriod(ratePlanPeriodPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanPeriodLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the rate plan period from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanPeriodLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlanPeriod the rate plan period
     * @return the rate plan period that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlanPeriod deleteRatePlanPeriod(com.alepo.se.crm.rc.model.RatePlanPeriod ratePlanPeriod)
    {
        return _ratePlanPeriodLocalService.deleteRatePlanPeriod(ratePlanPeriod);
    }


    /**
     * Deletes the rate plan period with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanPeriodLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period that was removed
     * @throws PortalException if a rate plan period with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlanPeriod deleteRatePlanPeriod(com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK ratePlanPeriodPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanPeriodLocalService.deleteRatePlanPeriod(ratePlanPeriodPK);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _ratePlanPeriodLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _ratePlanPeriodLocalService.dynamicQuery();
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
        return _ratePlanPeriodLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanPeriodModelImpl</code>.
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
        return _ratePlanPeriodLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanPeriodModelImpl</code>.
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
        return _ratePlanPeriodLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _ratePlanPeriodLocalService.dynamicQueryCount(dynamicQuery);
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
        return _ratePlanPeriodLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.RatePlanPeriod fetchRatePlanPeriod(com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK ratePlanPeriodPK)
    {
        return _ratePlanPeriodLocalService.fetchRatePlanPeriod(ratePlanPeriodPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _ratePlanPeriodLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _ratePlanPeriodLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _ratePlanPeriodLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanPeriodLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the rate plan period with the primary key.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period
     * @throws PortalException if a rate plan period with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlanPeriod getRatePlanPeriod(com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK ratePlanPeriodPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _ratePlanPeriodLocalService.getRatePlanPeriod(ratePlanPeriodPK);
    }


    /**
     * Retrieves a list of RatePlanPeriod objects associated with the given rate plan
     * index. This method is used to obtain all the periods related to a specific rate
     * plan, such as billing cycles or promotional periods.
     *
     * @param ratePlanIndex The index of the rate plan for which periods are to be
     *            retrieved.
     * @return A list of RatePlanPeriod objects corresponding to the rate plan index.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.RatePlanPeriod> getRatePlanPeriodByRatePlanIndex(int ratePlanIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _ratePlanPeriodLocalService.getRatePlanPeriodByRatePlanIndex(ratePlanIndex);
    }


    /**
     * Returns a range of all the rate plan periods.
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of rate plan periods
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.RatePlanPeriod> getRatePlanPeriods(int start, int end)
    {
        return _ratePlanPeriodLocalService.getRatePlanPeriods(start, end);
    }


    /**
     * Returns the number of rate plan periods.
     *
     * @return the number of rate plan periods
     */
    @Override
    public int getRatePlanPeriodsCount()
    {
        return _ratePlanPeriodLocalService.getRatePlanPeriodsCount();
    }


    /**
     * Updates the rate plan period in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanPeriodLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlanPeriod the rate plan period
     * @return the rate plan period that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.RatePlanPeriod updateRatePlanPeriod(com.alepo.se.crm.rc.model.RatePlanPeriod ratePlanPeriod)
    {
        return _ratePlanPeriodLocalService.updateRatePlanPeriod(ratePlanPeriod);
    }


    @Override
    public RatePlanPeriodLocalService getWrappedService()
    {
        return _ratePlanPeriodLocalService;
    }


    @Override
    public void setWrappedService(RatePlanPeriodLocalService ratePlanPeriodLocalService)
    {
        _ratePlanPeriodLocalService = ratePlanPeriodLocalService;
    }

    private RatePlanPeriodLocalService _ratePlanPeriodLocalService;
}