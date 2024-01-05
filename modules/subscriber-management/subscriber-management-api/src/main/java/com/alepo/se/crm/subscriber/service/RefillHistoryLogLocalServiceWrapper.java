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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link RefillHistoryLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryLogLocalService
 * @generated
 */
public class RefillHistoryLogLocalServiceWrapper implements RefillHistoryLogLocalService, ServiceWrapper<RefillHistoryLogLocalService>
{

    public RefillHistoryLogLocalServiceWrapper(RefillHistoryLogLocalService refillHistoryLogLocalService)
    {
        _refillHistoryLogLocalService = refillHistoryLogLocalService;
    }


    /**
     * Adds the refill history log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RefillHistoryLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param refillHistoryLog the refill history log
     * @return the refill history log that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RefillHistoryLog addRefillHistoryLog(com.alepo.se.crm.subscriber.model.RefillHistoryLog refillHistoryLog)
    {
        return _refillHistoryLogLocalService.addRefillHistoryLog(refillHistoryLog);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _refillHistoryLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new refill history log with the primary key. Does not add the refill
     * history log to the database.
     *
     * @param refillhistoryindex the primary key for the new refill history log
     * @return the new refill history log
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RefillHistoryLog createRefillHistoryLog(long refillhistoryindex)
    {
        return _refillHistoryLogLocalService.createRefillHistoryLog(refillhistoryindex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _refillHistoryLogLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the refill history log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RefillHistoryLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log that was removed
     * @throws PortalException if a refill history log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RefillHistoryLog deleteRefillHistoryLog(long refillhistoryindex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _refillHistoryLogLocalService.deleteRefillHistoryLog(refillhistoryindex);
    }


    /**
     * Deletes the refill history log from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RefillHistoryLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param refillHistoryLog the refill history log
     * @return the refill history log that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RefillHistoryLog deleteRefillHistoryLog(
            com.alepo.se.crm.subscriber.model.RefillHistoryLog refillHistoryLog)
    {
        return _refillHistoryLogLocalService.deleteRefillHistoryLog(refillHistoryLog);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _refillHistoryLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _refillHistoryLogLocalService.dynamicQuery();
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
        return _refillHistoryLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RefillHistoryLogModelImpl</code>.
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
        return _refillHistoryLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RefillHistoryLogModelImpl</code>.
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
        return _refillHistoryLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _refillHistoryLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _refillHistoryLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.RefillHistoryLog fetchRefillHistoryLog(long refillhistoryindex)
    {
        return _refillHistoryLogLocalService.fetchRefillHistoryLog(refillhistoryindex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _refillHistoryLogLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _refillHistoryLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _refillHistoryLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _refillHistoryLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the refill history log with the primary key.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log
     * @throws PortalException if a refill history log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RefillHistoryLog getRefillHistoryLog(long refillhistoryindex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _refillHistoryLogLocalService.getRefillHistoryLog(refillhistoryindex);
    }


    /**
     * Returns a range of all the refill history logs.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @return the range of refill history logs
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.RefillHistoryLog> getRefillHistoryLogs(int start, int end)
    {
        return _refillHistoryLogLocalService.getRefillHistoryLogs(start, end);
    }


    /**
     * Returns the number of refill history logs.
     *
     * @return the number of refill history logs
     */
    @Override
    public int getRefillHistoryLogsCount()
    {
        return _refillHistoryLogLocalService.getRefillHistoryLogsCount();
    }


    /**
     * Updates the refill history log in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RefillHistoryLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param refillHistoryLog the refill history log
     * @return the refill history log that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RefillHistoryLog updateRefillHistoryLog(
            com.alepo.se.crm.subscriber.model.RefillHistoryLog refillHistoryLog)
    {
        return _refillHistoryLogLocalService.updateRefillHistoryLog(refillHistoryLog);
    }


    @Override
    public RefillHistoryLogLocalService getWrappedService()
    {
        return _refillHistoryLogLocalService;
    }


    @Override
    public void setWrappedService(RefillHistoryLogLocalService refillHistoryLogLocalService)
    {
        _refillHistoryLogLocalService = refillHistoryLogLocalService;
    }

    private RefillHistoryLogLocalService _refillHistoryLogLocalService;
}