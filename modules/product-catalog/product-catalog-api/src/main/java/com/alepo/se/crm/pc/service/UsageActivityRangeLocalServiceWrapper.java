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
 * Provides a wrapper for {@link UsageActivityRangeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UsageActivityRangeLocalService
 * @generated
 */
public class UsageActivityRangeLocalServiceWrapper implements ServiceWrapper<UsageActivityRangeLocalService>, UsageActivityRangeLocalService
{

    public UsageActivityRangeLocalServiceWrapper(UsageActivityRangeLocalService usageActivityRangeLocalService)
    {
        _usageActivityRangeLocalService = usageActivityRangeLocalService;
    }


    /**
     * Adds the usage activity range to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UsageActivityRangeLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param usageActivityRange the usage activity range
     * @return the usage activity range that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.UsageActivityRange addUsageActivityRange(com.alepo.se.crm.pc.model.UsageActivityRange usageActivityRange)
    {
        return _usageActivityRangeLocalService.addUsageActivityRange(usageActivityRange);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _usageActivityRangeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new usage activity range with the primary key. Does not add the usage
     * activity range to the database.
     *
     * @param activityRangeID the primary key for the new usage activity range
     * @return the new usage activity range
     */
    @Override
    public com.alepo.se.crm.pc.model.UsageActivityRange createUsageActivityRange(long activityRangeID)
    {
        return _usageActivityRangeLocalService.createUsageActivityRange(activityRangeID);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _usageActivityRangeLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the usage activity range with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UsageActivityRangeLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range that was removed
     * @throws PortalException if a usage activity range with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.UsageActivityRange deleteUsageActivityRange(long activityRangeID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _usageActivityRangeLocalService.deleteUsageActivityRange(activityRangeID);
    }


    /**
     * Deletes the usage activity range from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UsageActivityRangeLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param usageActivityRange the usage activity range
     * @return the usage activity range that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.UsageActivityRange deleteUsageActivityRange(com.alepo.se.crm.pc.model.UsageActivityRange usageActivityRange)
    {
        return _usageActivityRangeLocalService.deleteUsageActivityRange(usageActivityRange);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _usageActivityRangeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _usageActivityRangeLocalService.dynamicQuery();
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
        return _usageActivityRangeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.UsageActivityRangeModelImpl</code>.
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
        return _usageActivityRangeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.UsageActivityRangeModelImpl</code>.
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
        return _usageActivityRangeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _usageActivityRangeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _usageActivityRangeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.UsageActivityRange fetchUsageActivityRange(long activityRangeID)
    {
        return _usageActivityRangeLocalService.fetchUsageActivityRange(activityRangeID);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _usageActivityRangeLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _usageActivityRangeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _usageActivityRangeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _usageActivityRangeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the usage activity range with the primary key.
     *
     * @param activityRangeID the primary key of the usage activity range
     * @return the usage activity range
     * @throws PortalException if a usage activity range with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.UsageActivityRange getUsageActivityRange(long activityRangeID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _usageActivityRangeLocalService.getUsageActivityRange(activityRangeID);
    }


    /**
     * Returns a range of all the usage activity ranges.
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
     * <code>com.alepo.se.crm.pc.model.impl.UsageActivityRangeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of usage activity ranges
     * @param end the upper bound of the range of usage activity ranges (not inclusive)
     * @return the range of usage activity ranges
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.UsageActivityRange> getUsageActivityRanges(int start, int end)
    {
        return _usageActivityRangeLocalService.getUsageActivityRanges(start, end);
    }


    /**
     * Returns the number of usage activity ranges.
     *
     * @return the number of usage activity ranges
     */
    @Override
    public int getUsageActivityRangesCount()
    {
        return _usageActivityRangeLocalService.getUsageActivityRangesCount();
    }


    /**
     * Updates the usage activity range in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UsageActivityRangeLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param usageActivityRange the usage activity range
     * @return the usage activity range that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.UsageActivityRange updateUsageActivityRange(com.alepo.se.crm.pc.model.UsageActivityRange usageActivityRange)
    {
        return _usageActivityRangeLocalService.updateUsageActivityRange(usageActivityRange);
    }


    @Override
    public UsageActivityRangeLocalService getWrappedService()
    {
        return _usageActivityRangeLocalService;
    }


    @Override
    public void setWrappedService(UsageActivityRangeLocalService usageActivityRangeLocalService)
    {
        _usageActivityRangeLocalService = usageActivityRangeLocalService;
    }

    private UsageActivityRangeLocalService _usageActivityRangeLocalService;
}