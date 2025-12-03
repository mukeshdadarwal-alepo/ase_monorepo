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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link OperationsEventLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see OperationsEventLocalService
 * @generated
 */
public class OperationsEventLocalServiceWrapper implements OperationsEventLocalService, ServiceWrapper<OperationsEventLocalService>
{

    public OperationsEventLocalServiceWrapper(OperationsEventLocalService operationsEventLocalService)
    {
        _operationsEventLocalService = operationsEventLocalService;
    }


    /**
     * Adds the operations event to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsEvent the operations event
     * @return the operations event that was added
     */
    @Override
    public com.alepo.se.administrator.model.OperationsEvent addOperationsEvent(com.alepo.se.administrator.model.OperationsEvent operationsEvent)
    {
        return _operationsEventLocalService.addOperationsEvent(operationsEvent);
    }


    /**
     * Creates a new operations event with the primary key. Does not add the operations
     * event to the database.
     *
     * @param operationsEventIndex the primary key for the new operations event
     * @return the new operations event
     */
    @Override
    public com.alepo.se.administrator.model.OperationsEvent createOperationsEvent(long operationsEventIndex)
    {
        return _operationsEventLocalService.createOperationsEvent(operationsEventIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsEventLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the operations event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event that was removed
     * @throws PortalException if a operations event with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.OperationsEvent deleteOperationsEvent(long operationsEventIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsEventLocalService.deleteOperationsEvent(operationsEventIndex);
    }


    /**
     * Deletes the operations event from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsEvent the operations event
     * @return the operations event that was removed
     */
    @Override
    public com.alepo.se.administrator.model.OperationsEvent deleteOperationsEvent(com.alepo.se.administrator.model.OperationsEvent operationsEvent)
    {
        return _operationsEventLocalService.deleteOperationsEvent(operationsEvent);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsEventLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _operationsEventLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _operationsEventLocalService.dynamicQuery();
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
        return _operationsEventLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.OperationsEventModelImpl</code>.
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
        return _operationsEventLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.OperationsEventModelImpl</code>.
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
        return _operationsEventLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _operationsEventLocalService.dynamicQueryCount(dynamicQuery);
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
        return _operationsEventLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.OperationsEvent fetchOperationsEvent(long operationsEventIndex)
    {
        return _operationsEventLocalService.fetchOperationsEvent(operationsEventIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _operationsEventLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a comma-separated string of entity classes associated with a given
     * operation code. This method is used to understand which entities are impacted by a
     * particular operation.
     *
     * @param operationCode The code representing the operation for which to fetch
     *            associated entity classes.
     * @return A string containing a comma-separated list of entity class names.
     * @throws NoSuchOperationsEventException If the operation code provided does not
     *             correspond to any known operation.
     * @throws SystemException If there is a system-level error accessing the data.
     * @throws AlepoRollBackException If a rollback occurs due to a transaction
     *             failure. @AIGeneratedComment.
     */
    @Override
    public String getEntityClasses(String operationCode) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        return _operationsEventLocalService.getEntityClasses(operationCode);
    }


    /**
     * Retrieves a string representing the fields that need to be updated for a given
     * operation code. This method is typically used to determine which fields of an
     * entity need to be changed as part of an operation.
     *
     * @param operationCode The code representing the operation for which to fetch the
     *            fields to update.
     * @return A string representing the fields to be updated, or an empty string if no
     *         updates are necessary.
     * @throws NoSuchOperationsEventException If the operation code provided does not
     *             correspond to any known operation.
     * @throws SystemException If there is a system-level error retrieving the
     *             information. @AIGeneratedComment.
     */
    @Override
    public String getFieldsToUpdate(String operationCode)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        return _operationsEventLocalService.getFieldsToUpdate(operationCode);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _operationsEventLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the operations event with the primary key.
     *
     * @param operationsEventIndex the primary key of the operations event
     * @return the operations event
     * @throws PortalException if a operations event with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.OperationsEvent getOperationsEvent(long operationsEventIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsEventLocalService.getOperationsEvent(operationsEventIndex);
    }


    /**
     * Retrieves an OperationsEvent object based on a given command name. This method is
     * used to fetch the details of an operations event, such as the event's operation
     * code, associated entity classes, and fields to update, based on the command name.
     *
     * @param commandName The name of the command for which to retrieve the
     *            OperationsEvent.
     * @return The OperationsEvent object corresponding to the given command name.
     * @throws NoSuchOperationsEventException If no OperationsEvent is found for the given
     *             command name.
     * @throws SystemException If there is a system-level error accessing the
     *             data. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.administrator.model.OperationsEvent getOperationsEvent(String commandName)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        return _operationsEventLocalService.getOperationsEvent(commandName);
    }


    /**
     * Returns a range of all the operations events.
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
     * <code>com.alepo.se.administrator.model.impl.OperationsEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations events
     * @param end the upper bound of the range of operations events (not inclusive)
     * @return the range of operations events
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.OperationsEvent> getOperationsEvents(int start, int end)
    {
        return _operationsEventLocalService.getOperationsEvents(start, end);
    }


    /**
     * Returns the number of operations events.
     *
     * @return the number of operations events
     */
    @Override
    public int getOperationsEventsCount()
    {
        return _operationsEventLocalService.getOperationsEventsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _operationsEventLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsEventLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the operations event in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsEventLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsEvent the operations event
     * @return the operations event that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.administrator.model.OperationsEvent updateOperationsEvent(com.alepo.se.administrator.model.OperationsEvent operationsEvent)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _operationsEventLocalService.updateOperationsEvent(operationsEvent);
    }


    @Override
    public OperationsEventLocalService getWrappedService()
    {
        return _operationsEventLocalService;
    }


    @Override
    public void setWrappedService(OperationsEventLocalService operationsEventLocalService)
    {
        _operationsEventLocalService = operationsEventLocalService;
    }

    private OperationsEventLocalService _operationsEventLocalService;
}