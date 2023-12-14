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
package com.alepo.se.crm.billing.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BillingStatisticsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillingStatisticsLocalService
 * @generated
 */
public class BillingStatisticsLocalServiceWrapper implements BillingStatisticsLocalService, ServiceWrapper<BillingStatisticsLocalService>
{

    public BillingStatisticsLocalServiceWrapper(BillingStatisticsLocalService billingStatisticsLocalService)
    {
        _billingStatisticsLocalService = billingStatisticsLocalService;
    }


    /**
     * Adds the billing statistics to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingStatisticsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingStatistics the billing statistics
     * @return the billing statistics that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.BillingStatistics addBillingStatistics(com.alepo.se.crm.billing.model.BillingStatistics billingStatistics)
    {
        return _billingStatisticsLocalService.addBillingStatistics(billingStatistics);
    }


    /**
     * Creates a new billing statistics with the primary key. Does not add the billing
     * statistics to the database.
     *
     * @param billingStatisticsIndex the primary key for the new billing statistics
     * @return the new billing statistics
     */
    @Override
    public com.alepo.se.crm.billing.model.BillingStatistics createBillingStatistics(long billingStatisticsIndex)
    {
        return _billingStatisticsLocalService.createBillingStatistics(billingStatisticsIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingStatisticsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the billing statistics from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingStatisticsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingStatistics the billing statistics
     * @return the billing statistics that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.BillingStatistics deleteBillingStatistics(
            com.alepo.se.crm.billing.model.BillingStatistics billingStatistics)
    {
        return _billingStatisticsLocalService.deleteBillingStatistics(billingStatistics);
    }


    /**
     * Deletes the billing statistics with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingStatisticsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics that was removed
     * @throws PortalException if a billing statistics with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.BillingStatistics deleteBillingStatistics(long billingStatisticsIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingStatisticsLocalService.deleteBillingStatistics(billingStatisticsIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingStatisticsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _billingStatisticsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _billingStatisticsLocalService.dynamicQuery();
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
        return _billingStatisticsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.BillingStatisticsModelImpl</code>.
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
        return _billingStatisticsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.BillingStatisticsModelImpl</code>.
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
        return _billingStatisticsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _billingStatisticsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _billingStatisticsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.BillingStatistics fetchBillingStatistics(long billingStatisticsIndex)
    {
        return _billingStatisticsLocalService.fetchBillingStatistics(billingStatisticsIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _billingStatisticsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the billing statistics with the primary key.
     *
     * @param billingStatisticsIndex the primary key of the billing statistics
     * @return the billing statistics
     * @throws PortalException if a billing statistics with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.BillingStatistics getBillingStatistics(long billingStatisticsIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingStatisticsLocalService.getBillingStatistics(billingStatisticsIndex);
    }


    /**
     * Returns a range of all the billing statisticses.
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
     * <code>com.alepo.se.crm.billing.model.impl.BillingStatisticsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing statisticses
     * @param end the upper bound of the range of billing statisticses (not inclusive)
     * @return the range of billing statisticses
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.BillingStatistics> getBillingStatisticses(int start, int end)
    {
        return _billingStatisticsLocalService.getBillingStatisticses(start, end);
    }


    /**
     * Returns the number of billing statisticses.
     *
     * @return the number of billing statisticses
     */
    @Override
    public int getBillingStatisticsesCount()
    {
        return _billingStatisticsLocalService.getBillingStatisticsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _billingStatisticsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billingStatisticsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billingStatisticsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the billing statistics in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingStatisticsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingStatistics the billing statistics
     * @return the billing statistics that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.BillingStatistics updateBillingStatistics(
            com.alepo.se.crm.billing.model.BillingStatistics billingStatistics)
    {
        return _billingStatisticsLocalService.updateBillingStatistics(billingStatistics);
    }


    @Override
    public BillingStatisticsLocalService getWrappedService()
    {
        return _billingStatisticsLocalService;
    }


    @Override
    public void setWrappedService(BillingStatisticsLocalService billingStatisticsLocalService)
    {
        _billingStatisticsLocalService = billingStatisticsLocalService;
    }

    private BillingStatisticsLocalService _billingStatisticsLocalService;
}