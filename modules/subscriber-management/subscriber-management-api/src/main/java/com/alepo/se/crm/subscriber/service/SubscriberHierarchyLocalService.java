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
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;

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
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for SubscriberHierarchy. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchyLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SubscriberHierarchyLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberHierarchyLocalServiceImpl<
     * /code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the subscriber hierarchy local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SubscriberHierarchyLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the subscriber hierarchy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberHierarchy the subscriber hierarchy
     * @return the subscriber hierarchy that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberHierarchy addSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new subscriber hierarchy with the primary key. Does not add the
     * subscriber hierarchy to the database.
     *
     * @param subscriberIndex the primary key for the new subscriber hierarchy
     * @return the new subscriber hierarchy
     */
    @Transactional(enabled = false)
    public SubscriberHierarchy createSubscriberHierarchy(long subscriberIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the subscriber hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     * @throws PortalException if a subscriber hierarchy with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriberHierarchy deleteSubscriberHierarchy(long subscriberIndex) throws PortalException;


    /**
     * Deletes the subscriber hierarchy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberHierarchy the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriberHierarchy deleteSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyModelImpl</code>.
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
    public SubscriberHierarchy fetchSubscriberHierarchy(long subscriberIndex);


    /**
     * Finds and returns a list of SubscriberHierarchy objects that have the specified
     * subscriber index as their parent. This method is typically used to retrieve all
     * direct children in the hierarchy.
     *
     * @param parentSubscriberIndex The subscriber index of the parent for which child
     *            hierarchies are to be found.
     * @return A list of SubscriberHierarchy objects that are children of the specified
     *         parent subscriber.
     * @throws SystemException If there is a system-level error during the
     *             operation. @AIGeneratedComment.
     */
    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex) throws SystemException;


    /**
     * Finds and returns the SubscriberHierarchy object associated with the given
     * subscriber ID. This method provides a way to retrieve hierarchy data based on a
     * subscriber's unique identifier.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @return The SubscriberHierarchy object corresponding to the given subscriber ID, or
     *         null if not found. @AIGeneratedComment.
     */
    public SubscriberHierarchy findBySubscriberId(String subscriberId);


    /**
     * Retrieves the SubscriberHierarchy object associated with the specified subscriber
     * index. This method is used to fetch the hierarchy information of a single
     * subscriber based on their index.
     *
     * @param SubscriberIndex The index of the subscriber whose hierarchy information is
     *            being requested.
     * @return The SubscriberHierarchy object for the given subscriber index, or null if
     *         it does not exist. @AIGeneratedComment.
     */
    public SubscriberHierarchy findBySubscriberIndex(long SubscriberIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a map of subscriber hierarchy levels and their corresponding
     * SubscriberHierarchy objects for a given subscriber. The map's keys represent the
     * hierarchy levels, and the values are the SubscriberHierarchy objects at each level.
     *
     * @param subscriberIndex The unique index of the subscriber for whom the hierarchy is
     *            to be retrieved.
     * @return A Map where the keys are integers representing hierarchy levels and the
     *         values are SubscriberHierarchy objects. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Integer, SubscriberHierarchy> getHierarchyForSubscriber(Long subscriberIndex);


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
     * Returns a range of all the subscriber hierarchies.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of subscriber hierarchies
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberHierarchy> getSubscriberHierarchies(int start, int end);


    /**
     * Returns the number of subscriber hierarchies.
     *
     * @return the number of subscriber hierarchies
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSubscriberHierarchiesCount();


    /**
     * Returns the subscriber hierarchy with the primary key.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy
     * @throws PortalException if a subscriber hierarchy with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberHierarchy getSubscriberHierarchy(long subscriberIndex) throws PortalException;


    /**
     * Updates the subscriber hierarchy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberHierarchy the subscriber hierarchy
     * @return the subscriber hierarchy that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberHierarchy updateSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy);
}