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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.*;
import com.alepo.se.administrator.model.PipelineOperations;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for PipelineOperations. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PipelineOperationsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PipelineOperationsLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.PipelineOperationsLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the pipeline operations local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * PipelineOperationsLocalServiceUtil} if injection and service tracking are not
     * available.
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
    @Indexable(type = IndexableType.REINDEX)
    public PipelineOperations addPipelineOperations(PipelineOperations pipelineOperations);


    /**
     * Clears all data related to a specific pipeline operation. This is typically used to
     * remove obsolete or redundant information from the system.
     *
     * @param operationIndex The index of the operation for which data should be cleared.
     * @throws SystemException If there is an error during the cleaning
     *             process. @AIGeneratedComment.
     */
    public void cleanPipelineOperationsData(long operationIndex) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new pipeline operations with the primary key. Does not add the pipeline
     * operations to the database.
     *
     * @param operationIndex the primary key for the new pipeline operations
     * @return the new pipeline operations
     */
    @Transactional(enabled = false)
    public PipelineOperations createPipelineOperations(long operationIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public PipelineOperations deletePipelineOperations(long operationIndex) throws PortalException, SystemException;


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
    @Indexable(type = IndexableType.DELETE)
    public PipelineOperations deletePipelineOperations(PipelineOperations pipelineOperations) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PipelineOperations fetchPipelineOperations(long operationIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PipelineOperations getPipelineOperation(String operationName) throws SystemException;


    /**
     * Returns the pipeline operations with the primary key.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations
     * @throws PortalException if a pipeline operations with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PipelineOperations getPipelineOperations(long operationIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PipelineOperations> getPipelineOperationses(int start, int end);


    /**
     * Returns the number of pipeline operationses.
     *
     * @return the number of pipeline operationses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getPipelineOperationsesCount();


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
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData)
            throws SystemException;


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
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData,
            boolean exportMode) throws SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public PipelineOperations updatePipelineOperations(PipelineOperations pipelineOperations);
}