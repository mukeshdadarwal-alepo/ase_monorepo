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
package com.alepo.se.crm.tt.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link EscalationJobLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see EscalationJobLocalService
 * @generated
 */
public class EscalationJobLocalServiceWrapper implements EscalationJobLocalService, ServiceWrapper<EscalationJobLocalService>
{

    public EscalationJobLocalServiceWrapper(EscalationJobLocalService escalationJobLocalService)
    {
        _escalationJobLocalService = escalationJobLocalService;
    }


    /**
     * Adds the escalation job to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EscalationJobLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param escalationJob the escalation job
     * @return the escalation job that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.EscalationJob addEscalationJob(com.alepo.se.crm.tt.model.EscalationJob escalationJob)
    {
        return _escalationJobLocalService.addEscalationJob(escalationJob);
    }


    /**
     * Creates a new escalation job with the primary key. Does not add the escalation job
     * to the database.
     *
     * @param escalationJobIndex the primary key for the new escalation job
     * @return the new escalation job
     */
    @Override
    public com.alepo.se.crm.tt.model.EscalationJob createEscalationJob(long escalationJobIndex)
    {
        return _escalationJobLocalService.createEscalationJob(escalationJobIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _escalationJobLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the escalation job from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EscalationJobLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param escalationJob the escalation job
     * @return the escalation job that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.EscalationJob deleteEscalationJob(com.alepo.se.crm.tt.model.EscalationJob escalationJob)
    {
        return _escalationJobLocalService.deleteEscalationJob(escalationJob);
    }


    /**
     * Deletes the escalation job with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EscalationJobLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job that was removed
     * @throws PortalException if a escalation job with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.EscalationJob deleteEscalationJob(long escalationJobIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _escalationJobLocalService.deleteEscalationJob(escalationJobIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _escalationJobLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _escalationJobLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _escalationJobLocalService.dynamicQuery();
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
        return _escalationJobLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.EscalationJobModelImpl</code>.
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
        return _escalationJobLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.EscalationJobModelImpl</code>.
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
        return _escalationJobLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _escalationJobLocalService.dynamicQueryCount(dynamicQuery);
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
        return _escalationJobLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.EscalationJob fetchEscalationJob(long escalationJobIndex)
    {
        return _escalationJobLocalService.fetchEscalationJob(escalationJobIndex);
    }


    /**
     * Retrieves the EscalationJob associated with the given trouble ticket index.
     *
     * @param troubleTicketIndex The index of the trouble ticket.
     * @return The EscalationJob corresponding to the specified trouble ticket index.
     * @throws NoSuchEscalationJobException if no EscalationJob is found for the given
     *             index.
     * @throws SystemException if a system-level error occurs during the
     *             operation. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.tt.model.EscalationJob findByTrroubleTicket(long troubleTicketIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException, com.liferay.portal.kernel.exception.SystemException
    {
        return _escalationJobLocalService.findByTrroubleTicket(troubleTicketIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _escalationJobLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the escalation job with the primary key.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job
     * @throws PortalException if a escalation job with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.EscalationJob getEscalationJob(long escalationJobIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _escalationJobLocalService.getEscalationJob(escalationJobIndex);
    }


    /**
     * Returns a range of all the escalation jobs.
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
     * <code>com.alepo.se.crm.tt.model.impl.EscalationJobModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @return the range of escalation jobs
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.EscalationJob> getEscalationJobs(int start, int end)
    {
        return _escalationJobLocalService.getEscalationJobs(start, end);
    }


    /**
     * Returns the number of escalation jobs.
     *
     * @return the number of escalation jobs
     */
    @Override
    public int getEscalationJobsCount()
    {
        return _escalationJobLocalService.getEscalationJobsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _escalationJobLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _escalationJobLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _escalationJobLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the escalation job in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EscalationJobLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param escalationJob the escalation job
     * @return the escalation job that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.EscalationJob updateEscalationJob(com.alepo.se.crm.tt.model.EscalationJob escalationJob)
    {
        return _escalationJobLocalService.updateEscalationJob(escalationJob);
    }


    @Override
    public EscalationJobLocalService getWrappedService()
    {
        return _escalationJobLocalService;
    }


    @Override
    public void setWrappedService(EscalationJobLocalService escalationJobLocalService)
    {
        _escalationJobLocalService = escalationJobLocalService;
    }

    private EscalationJobLocalService _escalationJobLocalService;
}