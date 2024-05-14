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
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;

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
 * Provides the local service interface for SubscriptionIdentifier. Methods of this
 * service will not have security checks based on the propagated JAAS credentials because
 * this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface SubscriptionIdentifierLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * SubscriptionIdentifierLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the
     * subscription identifier local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SubscriptionIdentifierLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the subscription identifier to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifier the subscription identifier
     * @return the subscription identifier that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriptionIdentifier addSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new subscription identifier with the primary key. Does not add the
     * subscription identifier to the database.
     *
     * @param subscriptionIdentifierIndex the primary key for the new subscription
     *            identifier
     * @return the new subscription identifier
     */
    @Transactional(enabled = false)
    public SubscriptionIdentifier createSubscriptionIdentifier(long subscriptionIdentifierIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the subscription identifier with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier that was removed
     * @throws PortalException if a subscription identifier with the primary key could not
     *             be found
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriptionIdentifier deleteSubscriptionIdentifier(long subscriptionIdentifierIndex) throws PortalException;


    /**
     * Deletes the subscription identifier from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifier the subscription identifier
     * @return the subscription identifier that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriptionIdentifier deleteSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierModelImpl</code>.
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
    public SubscriptionIdentifier fetchSubscriptionIdentifier(long subscriptionIdentifierIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Long, String> fetchUnqiueSubscriptionIdentifierIndexValueMap(long subscriberIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, String> fetchUnqiueSubscriptionIdentifierKeyValueMap(long subscriberIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriptionIdentifier getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws AlepoRollBackException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriptionIdentifier getBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriptionIdentifier> getBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriptionIdentifier> getBySubscriberIndex(long subscriberIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifierWithDescOrder(long subscriberIndex, String identifierKey,
            String subscriptionType);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, List<SubscriptionIdentifier>> getOrderedSubscriptionTypeIdentifierMap(long subscriberIndex);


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
    public long getServiceRequestSubscriptionIdentifier(long userIndex, ServiceRequest serviceRequest, String subscriptionType);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriptionIdentifier getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws NoSuchSubscriptionIdentifierException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriptionIdentifier getSubscriberIdentifierByIDKeyAndType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType) throws AlepoRollBackException;


    /**
     * Returns the subscription identifier with the primary key.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws PortalException if a subscription identifier with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriptionIdentifier getSubscriptionIdentifier(long subscriptionIdentifierIndex) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriptionIdentifier getSubscriptionIdentifierByIdentifierKeyAndValue(String identifierKey, String identifierValue);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriptionIdentifier getSubscriptionIdentifierByIdentifierValue(String IdentifierValue);


    /**
     * Returns a range of all the subscription identifiers.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of subscription identifiers
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriptionIdentifier> getSubscriptionIdentifiers(int start, int end);


    /**
     * Returns the number of subscription identifiers.
     *
     * @return the number of subscription identifiers
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSubscriptionIdentifiersCount();


    public SubscriptionIdentifier manageSubscriptionIdentifierEntity(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * This method configures subscriberIdentifierindex to servicesTransactions.
     *
     * @param serviceParameter
     * @param identifierValue
     * @param servicesTransaction
     * @param isDependentRequest
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public SubscriptionIdentifier manageSubscriptionIdentifierEntity(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction, boolean isDependentRequest) throws AlepoRollBackException, PortalException, SystemException;


    public SubscriptionIdentifier manageSubscriptionIdentifierForAddon(ServiceParameters serviceParameter, String identifierValue,
            ServicesTransactions servicesTransaction) throws AlepoRollBackException, PortalException, SystemException;


    public void resetSubscriptionIdentifier(ServicesTransactions servicesTransaction);


    /**
     * Updates the subscription identifier in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifier the subscription identifier
     * @return the subscription identifier that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriptionIdentifier updateSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier);
}