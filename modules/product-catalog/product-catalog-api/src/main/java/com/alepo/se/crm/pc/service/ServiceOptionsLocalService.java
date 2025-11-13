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
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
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

import java.util.Date;
import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for ServiceOptions. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface ServiceOptionsLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ServiceOptionsLocalServiceImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the service options local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ServiceOptionsLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the service options to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptions the service options
     * @return the service options that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServiceOptions addServiceOptions(ServiceOptions serviceOptions) throws SystemException;


    /**
     * Clones an existing service option to create a new one with a given name. This
     * method is used to duplicate service options while preserving the original's
     * properties.
     *
     * @param newServiceOptionName The name for the new service option.
     * @param oldServiceOptionIndex The index of the service option to be cloned.
     * @return A new ServiceOptions object with properties copied from the original.
     * @throws PortalException If the cloning process encounters any portal-specific
     *             exceptions.
     * @throws SystemException If a system-level error occurs during the cloning
     *             process. @AIGeneratedComment.
     */
    public ServiceOptions cloneServiceOption(String newServiceOptionName, long oldServiceOptionIndex) throws PortalException, SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new service options with the primary key. Does not add the service
     * options to the database.
     *
     * @param serviceOptionIndex the primary key for the new service options
     * @return the new service options
     */
    @Transactional(enabled = false)
    public ServiceOptions createServiceOptions(long serviceOptionIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the service options with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options that was removed
     * @throws PortalException if a service options with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public ServiceOptions deleteServiceOptions(long serviceOptionIndex) throws PortalException;


    /**
     * Deletes the service options from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptions the service options
     * @return the service options that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Indexable(type = IndexableType.DELETE)
    public ServiceOptions deleteServiceOptions(ServiceOptions serviceOptions) throws AlepoRollBackException, SystemException;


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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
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
    public ServiceOptions fetchServiceOptions(long serviceOptionIndex);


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
     * Generates a JSON string representing the priority tokens associated with a service
     * option. The method takes into account the service transaction end date to determine
     * token priorities.
     *
     * @param serviceTxnEndDate The end date of the service transaction.
     * @param serviceOption The service option for which the priority tokens are to be
     *            generated.
     * @return JSON string representation of the priority tokens. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getPriorityTokensJSON(Date serviceTxnEndDate, ServiceOptions serviceOption)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Returns the service options with the primary key.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options
     * @throws PortalException if a service options with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServiceOptions getServiceOptions(long serviceOptionIndex) throws PortalException;


    /**
     * Retrieves the ServiceOptions object based on the service option name. Throws a
     * NoSuchServiceOptionsException if the ServiceOptions cannot be found.
     *
     * @param serviceOptionName The name of the service option to retrieve.
     * @return The ServiceOptions object associated with the given name.
     * @throws NoSuchServiceOptionsException if the ServiceOptions does not exist.
     * @throws SystemException if there is a system error during
     *             retrieval. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServiceOptions getServiceOptions(String serviceOptionName) throws NoSuchServiceOptionsException, SystemException;


    /**
     * Retrieves the ServiceOptions object for a specific service name and service option
     * name. Throws a PortalException if the service cannot be found, or a SystemException
     * on other errors.
     *
     * @param serviceName The name of the service.
     * @param serviceOptionName The name of the service option.
     * @return The ServiceOptions object associated with the given service and option
     *         names.
     * @throws PortalException if the service name is not found.
     * @throws SystemException if there is a system error during
     *             retrieval. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServiceOptions getServiceOptions(String serviceName, String serviceOptionName) throws PortalException, SystemException;


    /**
     * Retrieves a list of service options associated with a given plan. This method is
     * typically used to display or manage the service options for a particular plan.
     *
     * @param planIndex The index of the plan whose service options are to be retrieved.
     * @return A list of service options associated with the specified plan.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Object> getServiceOptionsAssociatedWithPlan(Long planIndex) throws AlepoRollBackException;


    /**
     * Returns a range of all the service optionses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @return the range of service optionses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServiceOptions> getServiceOptionses(int start, int end);


    /**
     * Returns the number of service optionses.
     *
     * @return the number of service optionses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getServiceOptionsesCount();


    /**
     * Checks if a service is associated with the given service index.
     *
     * @param serviceIndex The index of the service to check association for.
     * @return True if the service is associated, false otherwise.
     * @throws SystemException if there is a system error while performing the
     *             check. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isServiceAssociated(Long serviceIndex) throws SystemException;


    /**
     * Checks whether a given service option is available to a specific user. This method
     * is used to enforce service availability rules based on user eligibility.
     *
     * @param serviceName The name of the service to check for availability.
     * @param serviceOptionName The name of the service option to check within the
     *            service.
     * @param subscriberIndex The index of the subscriber to check for service option
     *            availability.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public void isServiceOptionAvailableToUser(String serviceName, String serviceOptionName, Long subscriberIndex) throws AlepoRollBackException;


    /**
     * Updates the service options in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptions the service options
     * @return the service options that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServiceOptions updateServiceOptions(ServiceOptions serviceOptions);


    /**
     * Validates the number of purchases for a given service option by a subscriber. This
     * method ensures that the subscriber does not exceed the allowed number of purchases
     * within a specified period.
     *
     * @param serviceOptions The service option to validate the purchase count for.
     * @param subscriberIndex The index of the subscriber whose purchases are being
     *            validated.
     * @param currentDate The current date used for validation purposes.
     * @throws AlepoRollBackException If the validation fails and requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public void validatePurchaseCount(ServiceOptions serviceOptions, Long subscriberIndex, Date currentDate) throws AlepoRollBackException;


    /**
     * Validates the provided ServiceOptions against business rules using the subscriber's
     * token. Throws an exception if validation fails.
     *
     * @param serviceOptions The ServiceOptions to validate.
     * @param subscriberToken The token associated with the subscriber for additional
     *            validation.
     * @throws AlepoRollBackException if validation fails and a rollback is
     *             required. @AIGeneratedComment.
     */
    public void validateServices(ServiceOptions serviceOptions, String subscriberToken) throws AlepoRollBackException;
}