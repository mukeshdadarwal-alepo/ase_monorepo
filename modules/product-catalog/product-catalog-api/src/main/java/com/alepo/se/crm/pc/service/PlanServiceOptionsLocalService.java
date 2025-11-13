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
import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptions;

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
 * Provides the local service interface for PlanServiceOptions. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptionsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PlanServiceOptionsLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.PlanServiceOptionsLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the plan service options local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * PlanServiceOptionsLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the plan service options to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptions the plan service options
     * @return the plan service options that was added
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public PlanServiceOptions addPlanServiceOptions(PlanServiceOptions planServiceOptions) throws AlepoRollBackException, SystemException;


    /**
     * Clones the plan service option from an old service option index to a new service
     * option index. This method is used to duplicate the configuration of a plan service
     * option for a different service option.
     *
     * @param oldServiceOptionIndex The index of the existing service option to clone
     *            from.
     * @param newServiceOptionIndex The index where the new cloned service option will be
     *            created.
     * @throws SystemException If there is a system-level error during the clone
     *             operation.
     * @throws AlepoRollBackException If there is an error that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    public void clonePlanServiceOption(long oldServiceOptionIndex, long newServiceOptionIndex) throws AlepoRollBackException, SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new plan service options with the primary key. Does not add the plan
     * service options to the database.
     *
     * @param planServiceOptionIndex the primary key for the new plan service options
     * @return the new plan service options
     */
    @Transactional(enabled = false)
    public PlanServiceOptions createPlanServiceOptions(long planServiceOptionIndex);


    /**
     * Creates an association between a plan and a service option. This method facilitates
     * the linking of a specific service option to a plan, which is a common operation
     * during plan setup and modification.
     *
     * @param planIndex The index of the plan to which the service option will be
     *            associated.
     * @param serviceOption The ServiceOptions object representing the service option to
     *            be associated.
     * @return The created PlanServiceOptions object representing the new
     *         association. @AIGeneratedComment.
     */
    public PlanServiceOptions createServiceOptionAssociationWithPlan(long planIndex, ServiceOptions serviceOption)
            throws AlepoRollBackException, SystemException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the plan service options with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options that was removed
     * @throws PortalException if a plan service options with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public PlanServiceOptions deletePlanServiceOptions(long planServiceOptionIndex) throws PortalException;


    /**
     * Deletes the plan service options from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptions the plan service options
     * @return the plan service options that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public PlanServiceOptions deletePlanServiceOptions(PlanServiceOptions planServiceOptions) throws AlepoRollBackException, SystemException;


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
     * <code>com.alepo.se.crm.pc.model.impl.PlanServiceOptionsModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanServiceOptionsModelImpl</code>.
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
    public PlanServiceOptions fetchPlanServiceOptions(long planServiceOptionIndex);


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
     * Returns the plan service options with the primary key.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options
     * @throws PortalException if a plan service options with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PlanServiceOptions getPlanServiceOptions(long planServiceOptionIndex) throws PortalException;


    /**
     * Retrieves a specific plan service option using plan index, service index, and
     * service option index. This method allows for precise retrieval of a plan service
     * option, which is useful when editing or viewing detailed information about a plan's
     * service option.
     *
     * @param planIndex The index of the plan to which the service option is associated.
     * @param serviceIndex The index of the service within the plan.
     * @param serviceOptionIndex The index of the service option to be retrieved.
     * @return The PlanServiceOptions object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PlanServiceOptions getPlanServiceOptions(long planIndex, long serviceIndex, long serviceOptionIndex)
            throws NoSuchPlanServiceOptionsException, SystemException;


    /**
     * Retrieves a list of plan service options for a specific service option index. This
     * method is primarily used to obtain all plans that include a particular service
     * option, which can be useful in plan management and reporting.
     *
     * @param serviceOptionIndex The index of the service option for which plans are to be
     *            retrieved.
     * @return A list of PlanServiceOptions that include the specified service option
     *         index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PlanServiceOptions> getPlanServiceOptionsByServiceOption(long serviceOptionIndex)
            throws NoSuchPlanServiceOptionsException, SystemException;


    /**
     * Returns a range of all the plan service optionses.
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
     * <code>com.alepo.se.crm.pc.model.impl.PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of plan service optionses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PlanServiceOptions> getPlanServiceOptionses(int start, int end);


    /**
     * Returns the number of plan service optionses.
     *
     * @return the number of plan service optionses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getPlanServiceOptionsesCount();


    /**
     * Retrieves a list of plan service options associated with a given plan index. This
     * method is used to fetch all service options linked to a specific plan, which could
     * be used for displaying or editing plan details.
     *
     * @param planIndex The index of the plan for which service options are to be
     *            retrieved.
     * @return A list of PlanServiceOptions associated with the specified plan index.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     * @throws NoSuchPlanServiceOptionsException If no service options are found for the
     *             given plan index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PlanServiceOptions> getPlanServiceOptionsListByPlan(long planIndex) throws NoSuchPlanServiceOptionsException, SystemException;


    /**
     * Checks if a service is associated with any plan service options. This method is
     * used to determine whether a particular service is currently in use within any plan,
     * which is useful for validation before service modifications or deletions.
     *
     * @param serviceIndex The index of the service to check for associations.
     * @return True if the service is associated with any plan service options, false
     *         otherwise.
     * @throws SystemException If there is a system-level error during the
     *             check. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isServiceAssociated(long serviceIndex) throws SystemException;


    /**
     * Updates the plan service options in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PlanServiceOptionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param planServiceOptions the plan service options
     * @return the plan service options that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public PlanServiceOptions updatePlanServiceOptions(PlanServiceOptions planServiceOptions);
}