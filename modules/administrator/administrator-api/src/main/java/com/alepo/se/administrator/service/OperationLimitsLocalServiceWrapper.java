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
 * Provides a wrapper for {@link OperationLimitsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimitsLocalService
 * @generated
 */
public class OperationLimitsLocalServiceWrapper implements OperationLimitsLocalService, ServiceWrapper<OperationLimitsLocalService>
{

    public OperationLimitsLocalServiceWrapper(OperationLimitsLocalService operationLimitsLocalService)
    {
        _operationLimitsLocalService = operationLimitsLocalService;
    }


    /**
     * Adds the operation limits to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationLimitsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationLimits the operation limits
     * @return the operation limits that was added
     */
    @Override
    public com.alepo.se.administrator.model.OperationLimits addOperationLimits(com.alepo.se.administrator.model.OperationLimits operationLimits)
    {
        return _operationLimitsLocalService.addOperationLimits(operationLimits);
    }


    /**
     * Creates a new operation limits with the primary key. Does not add the operation
     * limits to the database.
     *
     * @param operationLimitIndex the primary key for the new operation limits
     * @return the new operation limits
     */
    @Override
    public com.alepo.se.administrator.model.OperationLimits createOperationLimits(long operationLimitIndex)
    {
        return _operationLimitsLocalService.createOperationLimits(operationLimitIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationLimitsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the operation limits with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationLimitsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits that was removed
     * @throws PortalException if a operation limits with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.OperationLimits deleteOperationLimits(long operationLimitIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationLimitsLocalService.deleteOperationLimits(operationLimitIndex);
    }


    /**
     * Deletes the operation limits from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationLimitsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationLimits the operation limits
     * @return the operation limits that was removed
     */
    @Override
    public com.alepo.se.administrator.model.OperationLimits deleteOperationLimits(com.alepo.se.administrator.model.OperationLimits operationLimits)
    {
        return _operationLimitsLocalService.deleteOperationLimits(operationLimits);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationLimitsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _operationLimitsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _operationLimitsLocalService.dynamicQuery();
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
        return _operationLimitsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.OperationLimitsModelImpl</code>.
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
        return _operationLimitsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.OperationLimitsModelImpl</code>.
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
        return _operationLimitsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _operationLimitsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _operationLimitsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.OperationLimits fetchOperationLimits(long operationLimitIndex)
    {
        return _operationLimitsLocalService.fetchOperationLimits(operationLimitIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _operationLimitsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _operationLimitsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves a list of OperationLimits based on a specific event and limit type. This
     * method is crucial for determining the limitations that are applied to certain
     * operations based on their event index and the type of limit that is being enforced.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param applyLimitFor The type of limit to apply, often represented as an integer
     *            constant.
     * @return A list of OperationLimits objects that match the event index and limit
     *         type.
     * @throws SystemException If there's an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.OperationLimits> getListByEventAndLimitType(long operationsEventIndex, int applyLimitFor)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _operationLimitsLocalService.getListByEventAndLimitType(operationsEventIndex, applyLimitFor);
    }


    /**
     * Retrieves a list of OperationLimits based on a specific event and role ID. This
     * method is used to fetch all operation limits that are associated with a given event
     * and are applicable to a specific role, aiding in permission and restriction
     * management.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param roleId The ID of the role to filter the operation limits by.
     * @return A list of OperationLimits objects that match the event index and role ID.
     * @throws SystemException If there's an issue accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.OperationLimits> getListByEventAndRoleId(long operationsEventIndex, long roleId)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _operationLimitsLocalService.getListByEventAndRoleId(operationsEventIndex, roleId);
    }


    /**
     * Returns the operation limits with the primary key.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits
     * @throws PortalException if a operation limits with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.OperationLimits getOperationLimits(long operationLimitIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationLimitsLocalService.getOperationLimits(operationLimitIndex);
    }


    /**
     * Returns a range of all the operation limitses.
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
     * <code>com.alepo.se.administrator.model.impl.OperationLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operation limitses
     * @param end the upper bound of the range of operation limitses (not inclusive)
     * @return the range of operation limitses
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.OperationLimits> getOperationLimitses(int start, int end)
    {
        return _operationLimitsLocalService.getOperationLimitses(start, end);
    }


    /**
     * Returns the number of operation limitses.
     *
     * @return the number of operation limitses
     */
    @Override
    public int getOperationLimitsesCount()
    {
        return _operationLimitsLocalService.getOperationLimitsesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _operationLimitsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationLimitsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Checks if a configuration exists for a given event and role ID. This method is used
     * to verify the existence of operation limit configurations tied to a specific event
     * and role, which is critical for enforcing access controls and operational
     * constraints.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param roleId The role ID to check the configuration against.
     * @return true if a matching configuration exists, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isConfigurationExistForEventAndRoleId(long operationsEventIndex, long roleId)
    {
        return _operationLimitsLocalService.isConfigurationExistForEventAndRoleId(operationsEventIndex, roleId);
    }


    /**
     * Checks if a configuration exists for a given limit type and event. This method
     * serves as a boolean check to quickly ascertain the presence of operation limit
     * configurations that match a specific event and limit type, which is essential for
     * validation before performing certain operations.
     *
     * @param operationsEventIndex The index of the operations event.
     * @param applyLimitFor The limit type to check for.
     * @return true if a matching configuration exists, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isConfigurationExistForLimitTypeAndEvent(long operationsEventIndex, int applyLimitFor)
    {
        return _operationLimitsLocalService.isConfigurationExistForLimitTypeAndEvent(operationsEventIndex, applyLimitFor);
    }


    /**
     * Determines if an operation exists for a given operations event index. This method
     * is a fundamental check used to confirm the presence of an operation within the
     * system's event index, which is a precursor to many operation-related tasks.
     *
     * @param operationsEventIndex The index of the operations event to check.
     * @return true if the operation exists, false otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isOperationExist(long operationsEventIndex)
    {
        return _operationLimitsLocalService.isOperationExist(operationsEventIndex);
    }


    /**
     * Updates the operation limits in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationLimitsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationLimits the operation limits
     * @return the operation limits that was updated
     */
    @Override
    public com.alepo.se.administrator.model.OperationLimits updateOperationLimits(com.alepo.se.administrator.model.OperationLimits operationLimits)
    {
        return _operationLimitsLocalService.updateOperationLimits(operationLimits);
    }


    @Override
    public OperationLimitsLocalService getWrappedService()
    {
        return _operationLimitsLocalService;
    }


    @Override
    public void setWrappedService(OperationLimitsLocalService operationLimitsLocalService)
    {
        _operationLimitsLocalService = operationLimitsLocalService;
    }

    private OperationLimitsLocalService _operationLimitsLocalService;
}