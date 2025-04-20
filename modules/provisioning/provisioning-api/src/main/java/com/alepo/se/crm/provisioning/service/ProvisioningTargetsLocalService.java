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
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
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

import java.lang.reflect.InvocationTargetException;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for ProvisioningTargets. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface ProvisioningTargetsLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.
     * ProvisioningTargetsLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the
     * provisioning targets local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ProvisioningTargetsLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the provisioning targets to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningTargets addProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException;


    /**
     * Clears the cache holding ProvisioningTargets. This method should be called when
     * there is a need to refresh the cache, typically after updates to the provisioning
     * targets data to ensure that subsequent retrievals reflect the most recent state.
     *
     * @AIGeneratedComment.
     */
    public void clearCache();


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new provisioning targets with the primary key. Does not add the
     * provisioning targets to the database.
     *
     * @param provisioningTargetIndex the primary key for the new provisioning targets
     * @return the new provisioning targets
     */
    @Transactional(enabled = false)
    public ProvisioningTargets createProvisioningTargets(long provisioningTargetIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the provisioning targets with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets that was removed
     * @throws PortalException if a provisioning targets with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningTargets deleteProvisioningTargets(long provisioningTargetIndex) throws PortalException;


    /**
     * Deletes the provisioning targets from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was removed
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningTargets deleteProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException;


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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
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
    public ProvisioningTargets fetchProvisioningTargets(long provisioningTargetIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a list of active provisioning targets. These are targets that are
     * currently operational and in use. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of active ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve active provisioning targets
     *             is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTargets> getActiveProvisioningTargets() throws ClassNotFoundException, IllegalAccessException, IllegalArgumentException,
            InvocationTargetException, NoSuchMethodException, SystemException;


    /**
     * Retrieves a list of asynchronous provisioning targets. These targets can be
     * processed without immediate response to the requester. The method checks the cache
     * first and then the persistent storage if necessary.
     *
     * @return A list of asynchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve asynchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTargets> getAsyncProvisioningTargets() throws ClassNotFoundException, IllegalAccessException, IllegalArgumentException,
            InvocationTargetException, NoSuchMethodException, SystemException;


    /**
     * Retrieves a list of inactive provisioning targets. These are targets that are not
     * currently in use or operational. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of inactive ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve inactive provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTargets> getInActiveProvisioningTargets() throws ClassNotFoundException, IllegalAccessException, IllegalArgumentException,
            InvocationTargetException, NoSuchMethodException, SystemException;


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
     * Returns the provisioning targets with the primary key.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets
     * @throws PortalException if a provisioning targets with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ProvisioningTargets getProvisioningTargets(long provisioningTargetIndex) throws PortalException;


    /**
     * Retrieves a provisioning target by its name. This method looks up the target in the
     * cache first and, if not found, attempts to retrieve it from persistent storage.
     *
     * @param provisioningTargetsName The name of the provisioning target to retrieve.
     * @return The ProvisioningTargets object associated with the given name.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchProvisioningTargetsException If the provisioning target does not
     *             exist. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ProvisioningTargets getProvisioningTargets(String provisioningTargetsName) throws NoSuchProvisioningTargetsException, SystemException;


    /**
     * Returns a range of all the provisioning targetses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of provisioning targetses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTargets> getProvisioningTargetses(int start, int end);


    /**
     * Returns the number of provisioning targetses.
     *
     * @return the number of provisioning targetses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getProvisioningTargetsesCount();


    /**
     * Retrieves a list of synchronous provisioning targets. These are provisioning
     * targets that require immediate processing. The method checks the cache first and
     * then the persistent storage if necessary.
     *
     * @return A list of synchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve synchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTargets> getSyncProvisioningTargets() throws ClassNotFoundException, IllegalAccessException, IllegalArgumentException,
            InvocationTargetException, NoSuchMethodException, SystemException;


    /**
     * Updates the provisioning targets in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was updated
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningTargets updateProvisioningTargets(ProvisioningTargets provisioningTargets) throws AlepoRollBackException, SystemException;
}