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
package com.alepo.se.crm.pc.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.*;
import com.alepo.se.crm.pc.model.LocationPlanMapping;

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

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for LocationPlanMapping. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see LocationPlanMappingLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface LocationPlanMappingLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.LocationPlanMappingLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the location plan mapping local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * LocationPlanMappingLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the location plan mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMapping the location plan mapping
     * @return the location plan mapping that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public LocationPlanMapping addLocationPlanMapping(LocationPlanMapping locationPlanMapping);


    /**
     * Creates a new location plan mapping with the primary key. Does not add the location
     * plan mapping to the database.
     *
     * @param locationPlanMappingIndex the primary key for the new location plan mapping
     * @return the new location plan mapping
     */
    @Transactional(enabled = false)
    public LocationPlanMapping createLocationPlanMapping(long locationPlanMappingIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates mappings between a plan and multiple locations. The locations parameter
     * contains location indexes separated by commas.
     *
     * @param planIndex The index of the plan for which mappings are to be created.
     * @param locations A comma-separated string of location indexes to be mapped to the
     *            plan.
     * @throws SystemException if there is an error while creating the
     *             mappings. @AIGeneratedComment.
     */
    public void createPlanLocationMapping(long planIndex, String locations) throws SystemException;


    /**
     * Deletes the location plan mapping from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMapping the location plan mapping
     * @return the location plan mapping that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public LocationPlanMapping deleteLocationPlanMapping(LocationPlanMapping locationPlanMapping);


    /**
     * Deletes the location plan mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping that was removed
     * @throws PortalException if a location plan mapping with the primary key could not
     *             be found
     */
    @Indexable(type = IndexableType.DELETE)
    public LocationPlanMapping deleteLocationPlanMapping(long locationPlanMappingIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
     * <code>com.alepo.se.crm.pc.model.impl.LocationPlanMappingModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.LocationPlanMappingModelImpl</code>.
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
    public LocationPlanMapping fetchLocationPlanMapping(long locationPlanMappingIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the location plan mapping with the primary key.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping
     * @throws PortalException if a location plan mapping with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public LocationPlanMapping getLocationPlanMapping(long locationPlanMappingIndex) throws PortalException;


    /**
     * Returns a range of all the location plan mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of location plan mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<LocationPlanMapping> getLocationPlanMappings(int start, int end);


    /**
     * Returns the number of location plan mappings.
     *
     * @return the number of location plan mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getLocationPlanMappingsCount();


    /**
     * Retrieves a list of location identifiers associated with a given plan index.
     *
     * @param planIndex The index of the plan for which to retrieve location identifiers.
     * @return A list of location identifiers.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Long> getLocations(long planIndex) throws SystemException;


    /**
     * Gets location indices for a plan (optimized for company).
     *
     * @param planIndex The plan index
     * @return List of location indices
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Long> getLocationsByPlanIndex(long planIndex);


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
     * Fetches a list of LocationPlanMapping objects for a specific plan index. Each
     * object represents a mapping between a plan and a location.
     *
     * @param planIndex The plan index used to retrieve the mappings.
     * @return A list of LocationPlanMapping objects.
     * @throws SystemException if there is an error during the data retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<LocationPlanMapping> getPlanLocationList(long planIndex) throws SystemException;


    /**
     * Gets plan location mappings for a plan (optimized for company).
     *
     * @param planIndex The plan index
     * @return List of LocationPlanMapping objects
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<LocationPlanMapping> getPlanLocationMappings(long planIndex);


    /**
     * Removes all mappings between locations and a specific plan indexed by planIndex.
     *
     * @param planIndex The index of the plan for which mappings should be removed.
     * @throws SystemException if there is an error while removing the
     *             mappings. @AIGeneratedComment.
     */
    public void removePlanLocationMapping(long planIndex) throws SystemException;


    /**
     * Updates the location plan mapping in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LocationPlanMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param locationPlanMapping the location plan mapping
     * @return the location plan mapping that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public LocationPlanMapping updateLocationPlanMapping(LocationPlanMapping locationPlanMapping);
}