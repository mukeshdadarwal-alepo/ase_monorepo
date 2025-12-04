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
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.PlanContractMapping;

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
 * Provides the local service interface for PlanContractMapping. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PlanContractMappingLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PlanContractMappingLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PlanContractMappingLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the plan contract mapping local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * PlanContractMappingLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the plan contract mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMapping the plan contract mapping
     * @return the plan contract mapping that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public PlanContractMapping addPlanContractMapping(PlanContractMapping planContractMapping);


    /**
     * Creates an association between a plan and a contract in the system. This method
     * takes a plan index and a contract object and associates the two within the system's
     * database. If the association fails, a SystemException is thrown.
     *
     * @param planIndex The index of the plan to associate with a contract.
     * @param contractObj The contract object to associate with the plan.
     * @return The newly created PlanContractMapping object representing the association.
     * @throws SystemException if there is an error during the creation of the
     *             association. @AIGeneratedComment.
     */
    public PlanContractMapping createContractAssociationWithPlan(long planIndex, Contract contractObj) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new plan contract mapping with the primary key. Does not add the plan
     * contract mapping to the database.
     *
     * @param planContractMappingIndex the primary key for the new plan contract mapping
     * @return the new plan contract mapping
     */
    @Transactional(enabled = false)
    public PlanContractMapping createPlanContractMapping(long planContractMappingIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the plan contract mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping that was removed
     * @throws PortalException if a plan contract mapping with the primary key could not
     *             be found
     */
    @Indexable(type = IndexableType.DELETE)
    public PlanContractMapping deletePlanContractMapping(long planContractMappingIndex) throws PortalException;


    /**
     * Deletes the plan contract mapping from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMapping the plan contract mapping
     * @return the plan contract mapping that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public PlanContractMapping deletePlanContractMapping(PlanContractMapping planContractMapping);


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
     * <code>com.alepo.se.crm.pc.model.impl.PlanContractMappingModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanContractMappingModelImpl</code>.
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
    public PlanContractMapping fetchPlanContractMapping(long planContractMappingIndex);


    /**
     * Finds all plan-contract mappings for a given plan index. This method is used to
     * retrieve all mappings between plans and contracts that correspond to the specified
     * plan index. If there is an issue accessing the data, a SystemException is thrown.
     *
     * @param planIndex The plan index for which to find associated contract mappings.
     * @return A list of PlanContractMapping objects for the specified plan index.
     * @throws SystemException if there is a problem accessing the mappings in the
     *             database. @AIGeneratedComment.
     */
    public List<PlanContractMapping> findByPlan(long planIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a list of contracts associated with a given plan index. This method
     * queries the database to find all contracts linked to the specified plan. It is
     * useful for understanding the contractual obligations tied to a plan.
     *
     * @param planIndex The index of the plan for which to retrieve associated contracts.
     * @return A list of Contract objects associated with the specified plan
     *         index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Contract> getContractsByPlan(long planIndex);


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
     * Returns the plan contract mapping with the primary key.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping
     * @throws PortalException if a plan contract mapping with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PlanContractMapping getPlanContractMapping(long planContractMappingIndex) throws PortalException;


    /**
     * Returns a range of all the plan contract mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of plan contract mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PlanContractMapping> getPlanContractMappings(int start, int end);


    /**
     * Returns the number of plan contract mappings.
     *
     * @return the number of plan contract mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getPlanContractMappingsCount();


    /**
     * Updates the plan contract mapping in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanContractMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planContractMapping the plan contract mapping
     * @return the plan contract mapping that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public PlanContractMapping updatePlanContractMapping(PlanContractMapping planContractMapping);
}