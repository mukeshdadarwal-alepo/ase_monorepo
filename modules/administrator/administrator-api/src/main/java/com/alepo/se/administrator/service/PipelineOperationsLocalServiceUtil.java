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

import com.alepo.se.administrator.model.PipelineOperations;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PipelineOperations. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.PipelineOperationsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PipelineOperationsLocalService
 * @generated
 */
public class PipelineOperationsLocalServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.PipelineOperationsLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */

    /**
     * Adds the pipeline operations to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineOperations the pipeline operations
     * @return the pipeline operations that was added
     */
    public static PipelineOperations addPipelineOperations(PipelineOperations pipelineOperations)
    {
        return getService().addPipelineOperations(pipelineOperations);
    }


    /**
     * Clears all data related to a specific pipeline operation. This is typically used to
     * remove obsolete or redundant information from the system.
     *
     * @param operationIndex The index of the operation for which data should be cleared.
     * @throws SystemException If there is an error during the cleaning
     *             process. @AIGeneratedComment.
     */
    public static void cleanPipelineOperationsData(long operationIndex) throws SystemException
    {
        getService().cleanPipelineOperationsData(operationIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new pipeline operations with the primary key. Does not add the pipeline
     * operations to the database.
     *
     * @param operationIndex the primary key for the new pipeline operations
     * @return the new pipeline operations
     */
    public static PipelineOperations createPipelineOperations(long operationIndex)
    {
        return getService().createPipelineOperations(operationIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the pipeline operations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations that was removed
     * @throws PortalException if a pipeline operations with the primary key could not be
     *             found
     * @throws SystemException
     */
    public static PipelineOperations deletePipelineOperations(long operationIndex) throws PortalException, SystemException
    {
        return getService().deletePipelineOperations(operationIndex);
    }


    /**
     * Deletes the pipeline operations from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineOperations the pipeline operations
     * @return the pipeline operations that was removed
     * @throws SystemException
     */
    public static PipelineOperations deletePipelineOperations(PipelineOperations pipelineOperations) throws SystemException
    {
        return getService().deletePipelineOperations(pipelineOperations);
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
     * <code>com.alepo.se.administrator.model.impl.PipelineOperationsModelImpl</code>.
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
     * <code>com.alepo.se.administrator.model.impl.PipelineOperationsModelImpl</code>.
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


    public static PipelineOperations fetchPipelineOperations(long operationIndex)
    {
        return getService().fetchPipelineOperations(operationIndex);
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
     * Retrieves a PipelineOperations object based on the operation name provided. If the
     * operation name does not correspond to an existing PipelineOperations, a
     * SystemException is thrown.
     *
     * @param operationName The name of the operation to retrieve.
     * @return The PipelineOperations object associated with the given operation name.
     * @throws SystemException If no operation is found with the given name or if there is
     *             an issue accessing the data. @AIGeneratedComment.
     */
    public static PipelineOperations getPipelineOperation(String operationName) throws SystemException
    {
        return getService().getPipelineOperation(operationName);
    }


    /**
     * Returns the pipeline operations with the primary key.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations
     * @throws PortalException if a pipeline operations with the primary key could not be
     *             found
     */
    public static PipelineOperations getPipelineOperations(long operationIndex) throws PortalException
    {
        return getService().getPipelineOperations(operationIndex);
    }


    /**
     * Returns a range of all the pipeline operationses.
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
     * <code>com.alepo.se.administrator.model.impl.PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @return the range of pipeline operationses
     */
    public static List<PipelineOperations> getPipelineOperationses(int start, int end)
    {
        return getService().getPipelineOperationses(start, end);
    }


    /**
     * Returns the number of pipeline operationses.
     *
     * @return the number of pipeline operationses
     */
    public static int getPipelineOperationsesCount()
    {
        return getService().getPipelineOperationsesCount();
    }


    /**
     * Overloaded method to save or update a PipelineOperations object without the need to
     * specify export mode, as it defaults to a non-export operation. This method will
     * either create a new entry or update an existing entry for a pipeline operation
     * based on the addMode flag.
     *
     * @param pipelineOperations The PipelineOperations object to save or update.
     * @param addMode True to add a new operation, false to update an existing one.
     * @param processorData Additional data for the operation in JSON format.
     * @return The saved or updated PipelineOperations object.
     * @throws SystemException If there is an error during the save or update
     *             process. @AIGeneratedComment.
     */
    public static PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode,
            com.liferay.portal.kernel.json.JSONObject processorData) throws SystemException
    {
        return getService().savePipelineOperations(pipelineOperations, addMode, processorData);
    }


    /**
     * Saves or updates a PipelineOperations object in the system. The behavior of the
     * method changes based on the addMode flag, which determines whether to add a new
     * operation or update an existing one. The processorData JSONObject contains
     * additional data required for the operation, and the exportMode flag indicates if
     * this is part of an export process.
     *
     * @param pipelineOperations The PipelineOperations object to save or update.
     * @param addMode True to add a new operation, false to update an existing one.
     * @param processorData Additional data for the operation in JSON format.
     * @param exportMode True if the operation is being saved as part of an export
     *            process.
     * @return The saved or updated PipelineOperations object.
     * @throws SystemException If there is an error during the save or update
     *             process. @AIGeneratedComment.
     */
    public static PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode,
            com.liferay.portal.kernel.json.JSONObject processorData, boolean exportMode) throws SystemException
    {
        return getService().savePipelineOperations(pipelineOperations, addMode, processorData, exportMode);
    }


    /**
     * Updates the pipeline operations in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineOperations the pipeline operations
     * @return the pipeline operations that was updated
     */
    public static PipelineOperations updatePipelineOperations(PipelineOperations pipelineOperations)
    {
        return getService().updatePipelineOperations(pipelineOperations);
    }


    public static PipelineOperationsLocalService getService()
    {
        return _service;
    }

    private static volatile PipelineOperationsLocalService _service;
}