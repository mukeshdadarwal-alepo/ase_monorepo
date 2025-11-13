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
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;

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
 * Provides the local service interface for ServiceOptionContractFees. Methods of this
 * service will not have security checks based on the propagated JAAS credentials because
 * this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFeesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface ServiceOptionContractFeesLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ServiceOptionContractFeesLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the service option contract fees local service via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ServiceOptionContractFeesLocalServiceUtil} if injection and service tracking are
     * not available.
     */

    /**
     * Adds the service option contract fees to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServiceOptionContractFees addServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees);


    /**
     * Clones the contract fees associated with an old service option to a new service
     * option. This method is used when creating a new service option that should inherit
     * the contract fees from an existing service option.
     *
     * @param oldServiceOptionIndex The index of the old service option whose contract
     *            fees are to be cloned.
     * @param newServiceOptionIndex The index of the new service option to which the
     *            contract fees will be associated.
     * @throws SystemException If there is a system-level error during the cloning
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic. @AIGeneratedComment.
     */
    public void cloneServiceOptionContractFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws PortalException, SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new service option contract fees with the primary key. Does not add the
     * service option contract fees to the database.
     *
     * @param serviceOptionContractFeeIndex the primary key for the new service option
     *            contract fees
     * @return the new service option contract fees
     */
    @Transactional(enabled = false)
    public ServiceOptionContractFees createServiceOptionContractFees(long serviceOptionContractFeeIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the service option contract fees with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees that was removed
     * @throws PortalException if a service option contract fees with the primary key
     *             could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public ServiceOptionContractFees deleteServiceOptionContractFees(long serviceOptionContractFeeIndex) throws PortalException;


    /**
     * Deletes the service option contract fees from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public ServiceOptionContractFees deleteServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees);


    /**
     * Deletes all contract fees associated with a specific service option. This method is
     * typically called when a service option is being removed and all related contract
     * fees need to be cleaned up to maintain data integrity.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic. @AIGeneratedComment.
     */
    public void deleteServiceOptionContractFeesByServiceOption(long serviceOptionIndex) throws PortalException, SystemException;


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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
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
    public ServiceOptionContractFees fetchServiceOptionContractFees(long serviceOptionContractFeeIndex);


    /**
     * Retrieves a specific service option contract fee entry based on the service option
     * index, GL code, and contract index. This method is used to locate a particular
     * contract fee entry that matches the given criteria, typically for display or
     * further processing.
     *
     * @param serviceOptionIndex The index of the service option to search within.
     * @param glCode The GL code associated with the contract fee.
     * @param contractIndex The index of the contract to which the fee is associated.
     * @return The matching ServiceOptionContractFees entry, or null if no match is found.
     * @throws SystemException If there is a system-level error during the search
     *             process. @AIGeneratedComment.
     */
    public ServiceOptionContractFees findByContractSpecificFee(long serviceOptionIndex, long glCode, long contractIndex) throws SystemException;


    /**
     * Finds all contract fee entries associated with a given service option. This method
     * is typically used to retrieve all fees for a particular service option, for
     * example, when displaying them to an administrator or processing them as part of a
     * billing routine.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be retrieved.
     * @return A list of ServiceOptionContractFees associated with the specified service
     *         option. @AIGeneratedComment.
     */
    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex);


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
     * Returns the service option contract fees with the primary key.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees
     * @throws PortalException if a service option contract fees with the primary key
     *             could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServiceOptionContractFees getServiceOptionContractFees(long serviceOptionContractFeeIndex) throws PortalException;


    /**
     * Returns a range of all the service option contract feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of service option contract feeses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServiceOptionContractFees> getServiceOptionContractFeeses(int start, int end);


    /**
     * Returns the number of service option contract feeses.
     *
     * @return the number of service option contract feeses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getServiceOptionContractFeesesCount();


    /**
     * Updates the service option contract fees in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServiceOptionContractFees updateServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees);
}