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
package com.alepo.se.crm.rc.service;

import com.alepo.se.crm.rc.model.RatePlan;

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
 * Provides the local service interface for RatePlan. Methods of this service will not
 * have security checks based on the propagated JAAS credentials because this service can
 * only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface RatePlanLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.RatePlanLocalServiceImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     * Consume the rate plan local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * RatePlanLocalServiceUtil} if injection and service tracking are not available.
     */
    /**
     * Adds the rate plan to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public RatePlan addRatePlan(RatePlan ratePlan) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new rate plan with the primary key. Does not add the rate plan to the
     * database.
     *
     * @param ratePlanIndex the primary key for the new rate plan
     * @return the new rate plan
     */
    @Transactional(enabled = false)
    public RatePlan createRatePlan(long ratePlanIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the rate plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan that was removed
     * @throws PortalException if a rate plan with the primary key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public RatePlan deleteRatePlan(long ratePlanIndex) throws PortalException;


    /**
     * Deletes the rate plan from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was removed
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public RatePlan deleteRatePlan(RatePlan ratePlan) throws SystemException;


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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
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
    public RatePlan fetchRatePlan(long ratePlanIndex);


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
     * Returns the rate plan with the primary key.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan
     * @throws PortalException if a rate plan with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public RatePlan getRatePlan(long ratePlanIndex) throws PortalException;


    /**
     * Retrieves a rate plan by its unique name. Throws a SystemException if there is an
     * issue accessing the data.
     *
     * @param name The name of the rate plan to retrieve.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public RatePlan getRatePlan(String name) throws SystemException;


    /**
     * Retrieves a rate plan by its name and associated identifiers for the rating group
     * and service. Throws a SystemException if there is an issue accessing the data.
     *
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @param serviceIdentifier The identifier for the service.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public RatePlan getRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier) throws SystemException;


    /**
     * Retrieves a list of rate plans associated with a specific rating group identifier.
     * Throws a SystemException if there is an issue accessing the data.
     *
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @return A list of RatePlan objects associated with the given rating group
     *         identifier.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<RatePlan> getRatePlanByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException;


    /**
     * Retrieves a list of rate plans associated with a specific service identifier.
     * Throws a SystemException if there is an issue accessing the data.
     *
     * @param serviceIdentifier The identifier for the service.
     * @return A list of RatePlan objects associated with the given service identifier.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<RatePlan> getRatePlanByServiceIdentifier(int serviceIdentifier) throws SystemException;


    /**
     * Returns a range of all the rate plans.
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
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of rate plans
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<RatePlan> getRatePlans(int start, int end);


    /**
     * Returns the number of rate plans.
     *
     * @return the number of rate plans
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getRatePlansCount();


    /**
     * Updates the rate plan in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RatePlanLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ratePlan the rate plan
     * @return the rate plan that was updated
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public RatePlan updateRatePlan(RatePlan ratePlan) throws SystemException;
}