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
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;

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
 * Provides the local service interface for PlanBusinessRuleMapping. Methods of this
 * service will not have security checks based on the propagated JAAS credentials because
 * this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PlanBusinessRuleMappingLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PlanBusinessRuleMappingLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PlanBusinessRuleMappingLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the plan business rule mapping local service via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * PlanBusinessRuleMappingLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the plan business rule mapping to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public PlanBusinessRuleMapping addPlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping);


    /**
     * Adds business rules to a plan. The rules parameter contains rule indexes separated
     * by commas.
     */
    public void addRulesToPlan(long planIndex, String rules, String ruleCombinationLogic, int priority) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new plan business rule mapping with the primary key. Does not add the
     * plan business rule mapping to the database.
     *
     * @param planRuleMappingIndex the primary key for the new plan business rule mapping
     * @return the new plan business rule mapping
     */
    @Transactional(enabled = false)
    public PlanBusinessRuleMapping createPlanBusinessRuleMapping(long planRuleMappingIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the plan business rule mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping that was removed
     * @throws PortalException if a plan business rule mapping with the primary key could
     *             not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public PlanBusinessRuleMapping deletePlanBusinessRuleMapping(long planRuleMappingIndex) throws PortalException;


    /**
     * Deletes the plan business rule mapping from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public PlanBusinessRuleMapping deletePlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping);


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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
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
    public PlanBusinessRuleMapping fetchPlanBusinessRuleMapping(long planRuleMappingIndex);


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
     * Returns the plan business rule mapping with the primary key.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping
     * @throws PortalException if a plan business rule mapping with the primary key could
     *             not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PlanBusinessRuleMapping getPlanBusinessRuleMapping(long planRuleMappingIndex) throws PortalException;


    /**
     * Returns a range of all the plan business rule mappings.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of plan business rule mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PlanBusinessRuleMapping> getPlanBusinessRuleMappings(int start, int end);


    /**
     * Returns the number of plan business rule mappings.
     *
     * @return the number of plan business rule mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getPlanBusinessRuleMappingsCount();


    /**
     * Gets all rule mappings for a specific plan.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PlanBusinessRuleMapping> getPlanRuleMappings(long planIndex) throws SystemException;


    /**
     * Gets all plans that use a specific business rule.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PlanBusinessRuleMapping> getPlansUsingRule(long businessRuleIndex) throws SystemException;


    /**
     * Removes all rule mappings for a specific plan.
     */
    public void removePlanRuleMappings(long planIndex) throws SystemException;


    /**
     * Updates the plan business rule mapping in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanBusinessRuleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     * @return the plan business rule mapping that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public PlanBusinessRuleMapping updatePlanBusinessRuleMapping(PlanBusinessRuleMapping planBusinessRuleMapping);


    /**
     * Updates the rule combination logic for a plan.
     */
    public void updateRuleCombinationLogic(long planIndex, String ruleCombinationLogic) throws SystemException;
}