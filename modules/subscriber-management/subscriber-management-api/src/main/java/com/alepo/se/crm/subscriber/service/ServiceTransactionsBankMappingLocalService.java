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
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;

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
 * Provides the local service interface for ServiceTransactionsBankMapping. Methods of
 * this service will not have security checks based on the propagated JAAS credentials
 * because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceTransactionsBankMappingLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface ServiceTransactionsBankMappingLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * ServiceTransactionsBankMappingLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the service
     * transactions bank mapping local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ServiceTransactionsBankMappingLocalServiceUtil} if injection and service tracking
     * are not available.
     */
    /**
     * Adds the service transactions bank mapping to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServiceTransactionsBankMapping addServiceTransactionsBankMapping(ServiceTransactionsBankMapping serviceTransactionsBankMapping);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    public ServiceTransactionsBankMapping createServiceBankMapping(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws AlepoRollBackException, PortalException, SystemException;


    public void createServiceBankMappingForMigration(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Creates a new service transactions bank mapping with the primary key. Does not add
     * the service transactions bank mapping to the database.
     *
     * @param serviceTransactionBankIndex the primary key for the new service transactions
     *            bank mapping
     * @return the new service transactions bank mapping
     */
    @Transactional(enabled = false)
    public ServiceTransactionsBankMapping createServiceTransactionsBankMapping(long serviceTransactionBankIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the service transactions bank mapping with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping that was removed
     * @throws PortalException if a service transactions bank mapping with the primary key
     *             could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public ServiceTransactionsBankMapping deleteServiceTransactionsBankMapping(long serviceTransactionBankIndex) throws PortalException;


    /**
     * Deletes the service transactions bank mapping from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public ServiceTransactionsBankMapping deleteServiceTransactionsBankMapping(ServiceTransactionsBankMapping serviceTransactionsBankMapping);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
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
    public ServiceTransactionsBankMapping fetchServiceTransactionsBankMapping(long serviceTransactionBankIndex);


    public List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(long serviceTransactionIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServiceTransactionsBankMapping> getAssociatedServiceTransactions(long bankInstanceIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServiceTransactionsBankMapping> getAssoiceteServiceTransactions(long bankInstanceIndex)
            throws AlepoRollBackException, PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Long> getBankInstanceIndices(long serviceTransactionIndex) throws SystemException;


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


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServiceTransactionsBankMapping getServiceBankMapping(long bankInstancesIndex) throws PortalException, SystemException;


    /**
     * Returns the service transactions bank mapping with the primary key.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping
     * @throws PortalException if a service transactions bank mapping with the primary key
     *             could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServiceTransactionsBankMapping getServiceTransactionsBankMapping(long serviceTransactionBankIndex) throws PortalException;


    /**
     * Returns a range of all the service transactions bank mappings.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of service transactions bank mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServiceTransactionsBankMapping> getServiceTransactionsBankMappings(int start, int end);


    /**
     * Returns the number of service transactions bank mappings.
     *
     * @return the number of service transactions bank mappings
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getServiceTransactionsBankMappingsCount();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isBankAssociateWithOneService(long bankInstanceIndex) throws PortalException, SystemException;


    public ServiceTransactionsBankMapping refresh(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
            throws AlepoRollBackException, SystemException;


    /**
     * Updates the service transactions bank mapping in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceTransactionsBankMappingLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     * @return the service transactions bank mapping that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public ServiceTransactionsBankMapping updateServiceTransactionsBankMapping(ServiceTransactionsBankMapping serviceTransactionsBankMapping);
}