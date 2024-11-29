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

import com.alepo.se.crm.rc.model.TieredTariffPolicy;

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
 * Provides the local service interface for TieredTariffPolicy. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicyLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface TieredTariffPolicyLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.TieredTariffPolicyLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the tiered tariff policy local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * TieredTariffPolicyLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the tiered tariff policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public TieredTariffPolicy addTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new tiered tariff policy with the primary key. Does not add the tiered
     * tariff policy to the database.
     *
     * @param tieredTariffPolicyIndex the primary key for the new tiered tariff policy
     * @return the new tiered tariff policy
     */
    @Transactional(enabled = false)
    public TieredTariffPolicy createTieredTariffPolicy(long tieredTariffPolicyIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the tiered tariff policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws PortalException if a tiered tariff policy with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public TieredTariffPolicy deleteTieredTariffPolicy(long tieredTariffPolicyIndex) throws PortalException;


    /**
     * Deletes the tiered tariff policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public TieredTariffPolicy deleteTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException;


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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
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
    public TieredTariffPolicy fetchTieredTariffPolicy(long tieredTariffPolicyIndex);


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
     * Returns a range of all the tiered tariff policies.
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
     * <code>com.alepo.se.crm.rc.model.impl.TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of tiered tariff policies
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<TieredTariffPolicy> getTieredTariffPolicies(int start, int end);


    /**
     * Returns the number of tiered tariff policies.
     *
     * @return the number of tiered tariff policies
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getTieredTariffPoliciesCount();


    /**
     * Returns the tiered tariff policy with the primary key.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy
     * @throws PortalException if a tiered tariff policy with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public TieredTariffPolicy getTieredTariffPolicy(long tieredTariffPolicyIndex) throws PortalException;


    /**
     * Retrieves a TieredTariffPolicy entity by its name. This method is used to fetch a
     * specific tariff policy given its unique name.
     *
     * @param name The name of the TieredTariffPolicy to retrieve.
     * @return The TieredTariffPolicy entity if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public TieredTariffPolicy getTieredTariffPolicy(String name);


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated rating group
     * identifier. This method fetches all tariff policies that are linked to a specific
     * rating group.
     *
     * @param ratingGroupIdentifier The unique identifier of the rating group.
     * @return A list of TieredTariffPolicy entities associated with the given rating
     *         group identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<TieredTariffPolicy> getTieredTariffPolicyByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException;


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated service
     * identifier. This method fetches all tariff policies that are linked to a specific
     * service.
     *
     * @param serviceIdentifier The unique identifier of the service.
     * @return A list of TieredTariffPolicy entities associated with the given service
     *         identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<TieredTariffPolicy> getTieredTariffPolicyByServiceIdentifier(int serviceIdentifier) throws SystemException;


    /**
     * Updates the tiered tariff policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TieredTariffPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param tieredTariffPolicy the tiered tariff policy
     * @return the tiered tariff policy that was updated
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public TieredTariffPolicy updateTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException;
}