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
package com.alepo.se.crm.provisioning.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;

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
 * Provides the local service interface for ProvisioningTargetParameters. Methods of this
 * service will not have security checks based on the propagated JAAS credentials because
 * this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetParametersLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface ProvisioningTargetParametersLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.
     * ProvisioningTargetParametersLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the
     * provisioning target parameters local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ProvisioningTargetParametersLocalServiceUtil} if injection and service tracking are
     * not available.
     */
    /**
     * Adds the provisioning target parameters to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @return the provisioning target parameters that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningTargetParameters addProvisioningTargetParameters(ProvisioningTargetParameters provisioningTargetParameters);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new provisioning target parameters with the primary key. Does not add the
     * provisioning target parameters to the database.
     *
     * @param targetParameterIndex the primary key for the new provisioning target
     *            parameters
     * @return the new provisioning target parameters
     */
    @Transactional(enabled = false)
    public ProvisioningTargetParameters createProvisioningTargetParameters(long targetParameterIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the provisioning target parameters with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws PortalException if a provisioning target parameters with the primary key
     *             could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningTargetParameters deleteProvisioningTargetParameters(long targetParameterIndex) throws PortalException;


    /**
     * Deletes the provisioning target parameters from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningTargetParameters deleteProvisioningTargetParameters(ProvisioningTargetParameters provisioningTargetParameters)
            throws SystemException;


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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersModelImpl</code>.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersModelImpl</code>.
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
    public ProvisioningTargetParameters fetchProvisioningTargetParameters(long targetParameterIndex);


    /**
     * Finds a specific ProvisioningTargetParameters entry based on a provisioning target
     * index and service parameter index. This method is useful when you need to retrieve
     * the parameter settings for a particular combination of provisioning target and
     * service parameter.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param serviceParameterIndex The index of the service parameter.
     * @return The corresponding ProvisioningTargetParameters object, or null if no
     *         matching parameters are found. @AIGeneratedComment.
     */
    public ProvisioningTargetParameters findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws PortalException, SystemException;


    /**
     * Retrieves a list of ProvisioningTargetParameters based on a provisioning target
     * index. This method is used to gather all parameters related to a specific
     * provisioning target, which is essential for service configuration.
     *
     * @param provisioningTargetIndex The index of the provisioning target for which to
     *            retrieve parameters.
     * @return A list of ProvisioningTargetParameters related to the given index, which
     *         may be empty if no parameters are found.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Fetches a list of all ProvisioningTargetParameters associated with a given
     * provisioning target index. This method is useful for retrieving all parameter
     * configurations for a specific provisioning target.
     *
     * @param provisioningTargetIndex The index of the provisioning target to retrieve
     *            parameters for.
     * @return A list of ProvisioningTargetParameters, which may be empty if no parameters
     *         are associated with the given index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTargetParameters> getAllParametersByProvisioningTarget(Long provisioningTargetIndex)
            throws AlepoRollBackException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Retrieves the maximum index value among all target parameters. This method is
     * typically used to generate a new unique index when adding a new target parameter.
     *
     * @return The highest index number found among target parameters or null if no
     *         parameters are defined. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Long getMaxTargetParameterIndex();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * Retrieves the parameter mapping as a JSONObject for a specific provisioning target
     * and service parameter. This method is used to obtain the configuration details
     * necessary to map service options to provisioning targets.
     *
     * @param provisioningTargetName The name of the provisioning target.
     * @param serviceOptionIndex The index of the service option.
     * @return A JSONObject containing the mapping information, or null if no mapping
     *         exists. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public JSONObject getParameterMappingByProvisioningTargetAndServiceParameter(String provisioningTargetName, long serviceOptionIndex);


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Returns the provisioning target parameters with the primary key.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters
     * @throws PortalException if a provisioning target parameters with the primary key
     *             could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ProvisioningTargetParameters getProvisioningTargetParameters(long targetParameterIndex) throws PortalException;


    /**
     * Returns a range of all the provisioning target parameterses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of provisioning target parameterses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTargetParameters> getProvisioningTargetParameterses(int start, int end);


    /**
     * Returns the number of provisioning target parameterses.
     *
     * @return the number of provisioning target parameterses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getProvisioningTargetParametersesCount();


    /**
     * Updates the provisioning target parameters in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @return the provisioning target parameters that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningTargetParameters updateProvisioningTargetParameters(ProvisioningTargetParameters provisioningTargetParameters);
}