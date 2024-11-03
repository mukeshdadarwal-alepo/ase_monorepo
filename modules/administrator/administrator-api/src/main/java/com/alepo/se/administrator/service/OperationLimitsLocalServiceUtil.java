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

import com.alepo.se.administrator.model.OperationLimits;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for OperationLimits. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.OperationLimitsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimitsLocalService
 * @generated
 */
public class OperationLimitsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.OperationLimitsLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static OperationLimits addOperationLimits(OperationLimits operationLimits)
    {
        return getService().addOperationLimits(operationLimits);
    }


    /**
     * Creates a new operation limits with the primary key. Does not add the operation
     * limits to the database.
     *
     * @param operationLimitIndex the primary key for the new operation limits
     * @return the new operation limits
     */
    public static OperationLimits createOperationLimits(long operationLimitIndex)
    {
        return getService().createOperationLimits(operationLimitIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static OperationLimits deleteOperationLimits(long operationLimitIndex) throws PortalException
    {
        return getService().deleteOperationLimits(operationLimitIndex);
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
    public static OperationLimits deleteOperationLimits(OperationLimits operationLimits)
    {
        return getService().deleteOperationLimits(operationLimits);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static OperationLimits fetchOperationLimits(long operationLimitIndex)
    {
        return getService().fetchOperationLimits(operationLimitIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
    public static List<OperationLimits> getListByEventAndLimitType(long operationsEventIndex, int applyLimitFor) throws SystemException
    {
        return getService().getListByEventAndLimitType(operationsEventIndex, applyLimitFor);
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
    public static List<OperationLimits> getListByEventAndRoleId(long operationsEventIndex, long roleId) throws SystemException
    {
        return getService().getListByEventAndRoleId(operationsEventIndex, roleId);
    }


    /**
     * Returns the operation limits with the primary key.
     *
     * @param operationLimitIndex the primary key of the operation limits
     * @return the operation limits
     * @throws PortalException if a operation limits with the primary key could not be
     *             found
     */
    public static OperationLimits getOperationLimits(long operationLimitIndex) throws PortalException
    {
        return getService().getOperationLimits(operationLimitIndex);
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
    public static List<OperationLimits> getOperationLimitses(int start, int end)
    {
        return getService().getOperationLimitses(start, end);
    }


    /**
     * Returns the number of operation limitses.
     *
     * @return the number of operation limitses
     */
    public static int getOperationLimitsesCount()
    {
        return getService().getOperationLimitsesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static boolean isConfigurationExistForEventAndRoleId(long operationsEventIndex, long roleId)
    {
        return getService().isConfigurationExistForEventAndRoleId(operationsEventIndex, roleId);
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
    public static boolean isConfigurationExistForLimitTypeAndEvent(long operationsEventIndex, int applyLimitFor)
    {
        return getService().isConfigurationExistForLimitTypeAndEvent(operationsEventIndex, applyLimitFor);
    }


    /**
     * Determines if an operation exists for a given operations event index. This method
     * is a fundamental check used to confirm the presence of an operation within the
     * system's event index, which is a precursor to many operation-related tasks.
     *
     * @param operationsEventIndex The index of the operations event to check.
     * @return true if the operation exists, false otherwise. @AIGeneratedComment.
     */
    public static boolean isOperationExist(long operationsEventIndex)
    {
        return getService().isOperationExist(operationsEventIndex);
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
    public static OperationLimits updateOperationLimits(OperationLimits operationLimits)
    {
        return getService().updateOperationLimits(operationLimits);
    }


    public static OperationLimitsLocalService getService()
    {
        return _service;
    }

    private static volatile OperationLimitsLocalService _service;
}