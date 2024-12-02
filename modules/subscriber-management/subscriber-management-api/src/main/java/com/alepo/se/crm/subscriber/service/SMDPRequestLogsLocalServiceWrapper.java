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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SMDPRequestLogsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SMDPRequestLogsLocalService
 * @generated
 */
public class SMDPRequestLogsLocalServiceWrapper implements ServiceWrapper<SMDPRequestLogsLocalService>, SMDPRequestLogsLocalService
{

    public SMDPRequestLogsLocalServiceWrapper(SMDPRequestLogsLocalService smdpRequestLogsLocalService)
    {
        _smdpRequestLogsLocalService = smdpRequestLogsLocalService;
    }


    /**
     * Adds the smdp request logs to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMDPRequestLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param smdpRequestLogs the smdp request logs
     * @return the smdp request logs that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs addSMDPRequestLogs(com.alepo.se.crm.subscriber.model.SMDPRequestLogs smdpRequestLogs)
    {
        return _smdpRequestLogsLocalService.addSMDPRequestLogs(smdpRequestLogs);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smdpRequestLogsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new smdp request logs with the primary key. Does not add the smdp request
     * logs to the database.
     *
     * @param smdpRequestLogIndex the primary key for the new smdp request logs
     * @return the new smdp request logs
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs createSMDPRequestLogs(long smdpRequestLogIndex)
    {
        return _smdpRequestLogsLocalService.createSMDPRequestLogs(smdpRequestLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smdpRequestLogsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the smdp request logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMDPRequestLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs that was removed
     * @throws PortalException if a smdp request logs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs deleteSMDPRequestLogs(long smdpRequestLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smdpRequestLogsLocalService.deleteSMDPRequestLogs(smdpRequestLogIndex);
    }


    /**
     * Deletes the smdp request logs from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMDPRequestLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param smdpRequestLogs the smdp request logs
     * @return the smdp request logs that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs deleteSMDPRequestLogs(com.alepo.se.crm.subscriber.model.SMDPRequestLogs smdpRequestLogs)
    {
        return _smdpRequestLogsLocalService.deleteSMDPRequestLogs(smdpRequestLogs);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _smdpRequestLogsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _smdpRequestLogsLocalService.dynamicQuery();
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
        return _smdpRequestLogsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SMDPRequestLogsModelImpl</code>.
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
        return _smdpRequestLogsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SMDPRequestLogsModelImpl</code>.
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
        return _smdpRequestLogsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _smdpRequestLogsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _smdpRequestLogsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs fetchSMDPRequestLogs(long smdpRequestLogIndex)
    {
        return _smdpRequestLogsLocalService.fetchSMDPRequestLogs(smdpRequestLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _smdpRequestLogsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _smdpRequestLogsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _smdpRequestLogsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smdpRequestLogsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the smdp request logs with the primary key.
     *
     * @param smdpRequestLogIndex the primary key of the smdp request logs
     * @return the smdp request logs
     * @throws PortalException if a smdp request logs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs getSMDPRequestLogs(long smdpRequestLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smdpRequestLogsLocalService.getSMDPRequestLogs(smdpRequestLogIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs getSMDPRequestLogsByTransactionId(String transactionId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSMDPRequestLogsException
    {
        return _smdpRequestLogsLocalService.getSMDPRequestLogsByTransactionId(transactionId);
    }


    /**
     * Returns a range of all the smdp request logses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SMDPRequestLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smdp request logses
     * @param end the upper bound of the range of smdp request logses (not inclusive)
     * @return the range of smdp request logses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SMDPRequestLogs> getSMDPRequestLogses(int start, int end)
    {
        return _smdpRequestLogsLocalService.getSMDPRequestLogses(start, end);
    }


    /**
     * Returns the number of smdp request logses.
     *
     * @return the number of smdp request logses
     */
    @Override
    public int getSMDPRequestLogsesCount()
    {
        return _smdpRequestLogsLocalService.getSMDPRequestLogsesCount();
    }


    /**
     * Updates the smdp request logs in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMDPRequestLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param smdpRequestLogs the smdp request logs
     * @return the smdp request logs that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SMDPRequestLogs updateSMDPRequestLogs(com.alepo.se.crm.subscriber.model.SMDPRequestLogs smdpRequestLogs)
    {
        return _smdpRequestLogsLocalService.updateSMDPRequestLogs(smdpRequestLogs);
    }


    @Override
    public SMDPRequestLogsLocalService getWrappedService()
    {
        return _smdpRequestLogsLocalService;
    }


    @Override
    public void setWrappedService(SMDPRequestLogsLocalService smdpRequestLogsLocalService)
    {
        _smdpRequestLogsLocalService = smdpRequestLogsLocalService;
    }

    private SMDPRequestLogsLocalService _smdpRequestLogsLocalService;
}