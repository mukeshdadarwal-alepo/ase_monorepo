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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SubscriptionIdentifierLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierLocalService
 * @generated
 */
public class SubscriptionIdentifierLocalServiceWrapper
        implements
            ServiceWrapper<SubscriptionIdentifierLocalService>,
            SubscriptionIdentifierLocalService
{

    public SubscriptionIdentifierLocalServiceWrapper(SubscriptionIdentifierLocalService subscriptionIdentifierLocalService)
    {
        _subscriptionIdentifierLocalService = subscriptionIdentifierLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier addSubscriptionIdentifier(
            com.alepo.se.crm.subscriber.model.SubscriptionIdentifier subscriptionIdentifier)
    {
        return _subscriptionIdentifierLocalService.addSubscriptionIdentifier(subscriptionIdentifier);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscription identifier with the primary key. Does not add the
     * subscription identifier to the database.
     *
     * @param subscriptionIdentifierIndex the primary key for the new subscription
     *            identifier
     * @return the new subscription identifier
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier createSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        return _subscriptionIdentifierLocalService.createSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.deletePersistedModel(persistedModel);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier deleteSubscriptionIdentifier(long subscriptionIdentifierIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.deleteSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier deleteSubscriptionIdentifier(
            com.alepo.se.crm.subscriber.model.SubscriptionIdentifier subscriptionIdentifier)
    {
        return _subscriptionIdentifierLocalService.deleteSubscriptionIdentifier(subscriptionIdentifier);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriptionIdentifierLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriptionIdentifierLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _subscriptionIdentifierLocalService.dynamicQuery(dynamicQuery);
    }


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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _subscriptionIdentifierLocalService.dynamicQuery(dynamicQuery, start, end);
    }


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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _subscriptionIdentifierLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _subscriptionIdentifierLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _subscriptionIdentifierLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier fetchSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        return _subscriptionIdentifierLocalService.fetchSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a map of unique subscription identifiers and their corresponding index
     * values for a subscriber. This method is useful for operations that require a
     * reverse lookup from identifier value to its index, and can be used in various data
     * processing scenarios.
     *
     * @param subscriberIndex The index of the subscriber for whom the identifier
     *            index-value map is to be fetched.
     * @return A map where keys are subscription identifier indices and values are the
     *         identifier values.
     * @throws PortalException If a portal-related exception occurs during the operation.
     * @throws SystemException If a system-level exception occurs during the
     *             operation. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<Long, String> fetchUnqiueSubscriptionIdentifierIndexValueMap(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.fetchUnqiueSubscriptionIdentifierIndexValueMap(subscriberIndex);
    }


    /**
     * Fetches a map of unique subscription identifiers and their corresponding values for
     * a specific subscriber. This method constructs a key-value mapping of subscription
     * identifiers, which can be used for various lookup and validation purposes.
     *
     * @param subscriberIndex The index of the subscriber for whom the identifier map is
     *            to be fetched.
     * @return A map where keys are subscription identifier keys and values are their
     *         corresponding values.
     * @throws PortalException If a portal-related exception occurs during the operation.
     * @throws SystemException If a system-level exception occurs during the
     *             operation. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, String> fetchUnqiueSubscriptionIdentifierKeyValueMap(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.fetchUnqiueSubscriptionIdentifierKeyValueMap(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriptionIdentifierLocalService.getActionableDynamicQuery();
    }


    /**
     * Attempts to retrieve any SubscriptionIdentifier based on the provided criteria. If
     * no identifier is present, it may perform additional operations to handle the
     * absence, potentially including the creation of a new identifier or triggering a
     * rollback exception.
     *
     * @param subscriberIndex The subscriber index to search for.
     * @param identifierKey The key for the identifier to retrieve.
     * @param identifierValue The value of the identifier to match.
     * @param subscriptionType The subscription type associated with the identifier.
     * @return A SubscriptionIdentifier if one is found or meets certain conditions;
     *         otherwise, an exception is thrown.
     * @throws AlepoRollBackException If the operation cannot be completed and a rollback
     *             is required. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(long subscriberIndex,
            String identifierKey, String identifierValue, String subscriptionType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _subscriptionIdentifierLocalService.getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(subscriberIndex, identifierKey,
                identifierValue, subscriptionType);
    }


    /**
     * Fetches a single SubscriptionIdentifier for a subscriber based on both an
     * identifier key and value. This method is particularly useful when a unique
     * identifier is required for a subscriber, and ensures that the correct identifier is
     * retrieved based on the specified criteria.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key part of the identifier to search for.
     * @param identifierValue The value part of the identifier to search for.
     * @return The SubscriptionIdentifier that matches the key and value, or null if there
     *         is no match. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getBySubscriberAndIdentifier(long subscriberIndex, String identifierKey,
            String identifierValue)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue);
    }


    /**
     * Obtains a list of SubscriptionIdentifier objects for a subscriber based on a
     * specific identifier key. This method filters subscription identifiers by key for a
     * given subscriber, which can be useful in scenarios where identifiers need to be
     * segregated or processed based on their types or categories.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The identifier key to filter the subscription identifiers.
     * @return A list of SubscriptionIdentifier objects that match the specified key for
     *         the subscriber. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberAndIdentifierKey(long subscriberIndex,
            String identifierKey)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberAndIdentifierKey(subscriberIndex, identifierKey);
    }


    /**
     * Retrieves a list of SubscriptionIdentifier objects associated with a given
     * subscriber index. This method is used to fetch all subscription identifiers linked
     * to a specific subscriber, which can then be used for various business logic
     * operations.
     *
     * @param subscriberIndex The index identifying the subscriber.
     * @return A list of SubscriptionIdentifier objects associated with the subscriber
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberIndex(long subscriberIndex)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberIndex(subscriberIndex);
    }


    /**
     * Retrieves a list of SubscriptionIdentifier objects filtered by subscriber type and
     * identifier. It uses the subscriber index to narrow down the search scope and the
     * identifier key and subscription type to further filter the results. Useful for
     * obtaining all identifiers associated with a particular subscriber type and key.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key that identifies the subscriber.
     * @param subscriptionType The type of subscription to filter by.
     * @return A list of SubscriptionIdentifier objects that match the given
     *         criteria. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberTypeAndIdentifier(long subscriberIndex,
            String identifierKey, String subscriptionType)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
    }


    /**
     * Retrieves a list of SubscriptionIdentifier objects for a given subscriber type and
     * identifier, sorted in descending order. This method is useful when the most
     * recently created identifiers are to be fetched first.
     *
     * @param subscriberIndex The index of the subscriber to filter by.
     * @param identifierKey The key associated with the subscriber's identifier.
     * @param subscriptionType The type of subscription to filter the results.
     * @return A list of SubscriptionIdentifier objects sorted in descending
     *         order. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberTypeAndIdentifierWithDescOrder(
            long subscriberIndex, String identifierKey, String subscriptionType)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberTypeAndIdentifierWithDescOrder(subscriberIndex, identifierKey, subscriptionType);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriptionIdentifierLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Compiles a map of subscription types to their ordered list of
     * SubscriptionIdentifier objects for a subscriber. This method is used to organize
     * subscription identifiers by their types and order them in a predefined manner,
     * facilitating easy access and management of these identifiers.
     *
     * @param subscriberIndex The index of the subscriber for whom the map is to be
     *            constructed.
     * @return A map with subscription type strings as keys and lists of
     *         SubscriptionIdentifier objects as values. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier>> getOrderedSubscriptionTypeIdentifierMap(
            long subscriberIndex)
    {
        return _subscriptionIdentifierLocalService.getOrderedSubscriptionTypeIdentifierMap(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriptionIdentifierLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Obtains a unique subscription identifier for a given service request. This method
     * is used to fetch a subscription identifier that is linked to a particular user and
     * service request of a specified subscription type.
     *
     * @param userIndex The index of the user associated with the service request.
     * @param serviceRequest The service request for which the subscription identifier is
     *            required.
     * @param subscriptionType The type of subscription associated with the service
     *            request.
     * @return The subscription identifier as a long value. @AIGeneratedComment.
     */
    @Override
    public long getServiceRequestSubscriptionIdentifier(long userIndex, com.alepo.se.crm.subscriber.pojo.ServiceRequest serviceRequest,
            String subscriptionType)
    {
        return _subscriptionIdentifierLocalService.getServiceRequestSubscriptionIdentifier(userIndex, serviceRequest, subscriptionType);
    }


    /**
     * Fetches a single SubscriptionIdentifier object based on the provided subscriber
     * index, identifier key, identifier value, and subscription type, with results
     * ordered in descending order. If no matching SubscriptionIdentifier is found, a
     * NoSuchSubscriptionIdentifierException is thrown.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key used for the identifier.
     * @param identifierValue The value of the identifier.
     * @param subscriptionType The type of the subscription.
     * @return The SubscriptionIdentifier object that matches the provided criteria.
     * @throws NoSuchSubscriptionIdentifierException If no SubscriptionIdentifier is
     *             found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(long subscriberIndex,
            String identifierKey, String identifierValue, String subscriptionType)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return _subscriptionIdentifierLocalService.getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(subscriberIndex, identifierKey,
                identifierValue, subscriptionType);
    }


    /**
     * Retrieves a SubscriptionIdentifier object that matches the given subscriber index,
     * identifier key, identifier value, and subscription type. Throws an
     * AlepoRollBackException if the identifier cannot be found or if any other error
     * occurs during retrieval.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key for the identifier.
     * @param identifierValue The value of the identifier.
     * @param subscriptionType The type of subscription associated with the identifier.
     * @return The matching SubscriptionIdentifier object.
     * @throws AlepoRollBackException If the identifier cannot be retrieved or if an error
     *             occurs. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriberIdentifierByIDKeyAndType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _subscriptionIdentifierLocalService.getSubscriberIdentifierByIDKeyAndType(subscriberIndex, identifierKey, identifierValue,
                subscriptionType);
    }


    /**
     * Returns the subscription identifier with the primary key.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws PortalException if a subscription identifier with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriptionIdentifier(long subscriptionIdentifierIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a specific SubscriptionIdentifier based on a combination of identifier
     * key and value. This method locates a subscription identifier that matches both the
     * provided key and value, ensuring a precise match for operations that require a high
     * level of specificity.
     *
     * @param identifierKey The key part of the identifier to match.
     * @param identifierValue The value part of the identifier to match.
     * @return The matching SubscriptionIdentifier object, or null if no match is
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriptionIdentifierByIdentifierKeyAndValue(String identifierKey,
            String identifierValue)
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
    }


    /**
     * Retrieves a SubscriptionIdentifier object based on the provided identifier value.
     * This method searches through the available subscription identifiers and returns the
     * one that matches the given identifier value.
     *
     * @param IdentifierValue The value of the identifier to search for.
     * @return The SubscriptionIdentifier object that corresponds to the provided value,
     *         or null if no matching identifier is found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriptionIdentifierByIdentifierValue(String IdentifierValue)
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifierByIdentifierValue(IdentifierValue);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getSubscriptionIdentifiers(int start, int end)
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifiers(start, end);
    }


    /**
     * Returns the number of subscription identifiers.
     *
     * @return the number of subscription identifiers
     */
    @Override
    public int getSubscriptionIdentifiersCount()
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifiersCount();
    }


    /**
     * Manages the lifecycle of a SubscriptionIdentifier entity for a given service. This
     * method is responsible for creating or updating the SubscriptionIdentifier based on
     * the provided service parameters and identifier value. It plays a crucial role in
     * ensuring that services transactions are correctly associated with their
     * identifiers.
     *
     * @param serviceParameter The parameters of the service that may affect the
     *            management of the identifier.
     * @param identifierValue The value of the identifier that needs to be managed.
     * @param servicesTransaction The services transaction that is associated with this
     *            identifier.
     * @return The SubscriptionIdentifier object that has been managed.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the transaction. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierEntity(
            com.alepo.se.crm.pc.model.ServiceParameters serviceParameter, String identifierValue,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction);
    }


    /**
     * Manages the lifecycle of a SubscriptionIdentifier entity, with additional
     * consideration for whether the request is dependent on another service. This method
     * may create or update subscription identifiers as needed.
     *
     * @param serviceParameter The service parameters that may influence the management
     *            process.
     * @param identifierValue The value of the identifier to be managed.
     * @param servicesTransaction The transaction associated with the service.
     * @param isDependentRequest A flag indicating whether the request is dependent on
     *            another service.
     * @return The managed SubscriptionIdentifier object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierEntity(
            com.alepo.se.crm.pc.model.ServiceParameters serviceParameter, String identifierValue,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction, boolean isDependentRequest)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction,
                isDependentRequest);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierEntity(
            com.alepo.se.crm.pc.model.ServiceParameters addonParams, String identifierValue,
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchTransaction, boolean isDependentRequest)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierEntity(addonParams, identifierValue, switchTransaction,
                isDependentRequest);
    }


    /**
     * Manages the subscription identifier for an add-on service, handling the creation or
     * update of a SubscriptionIdentifier based on the given service parameters,
     * identifier value, and services transaction. This method ensures the correct
     * association between add-ons and their corresponding subscription identifiers.
     *
     * @param serviceParameter The parameters defining the service.
     * @param identifierValue The value of the identifier to be managed.
     * @param servicesTransaction The transaction associated with the service.
     * @return The updated or newly created SubscriptionIdentifier object.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierForAddon(
            com.alepo.se.crm.pc.model.ServiceParameters serviceParameter, String identifierValue,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierForAddon(serviceParameter, identifierValue, servicesTransaction);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierForAddon(
            com.alepo.se.crm.pc.model.ServiceParameters addonParams, String requestedIdentifier,
            com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails productSwitch)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierForAddon(addonParams, requestedIdentifier, productSwitch);
    }


    /**
     * Resets the subscription identifier associated with a given service transaction.
     * This method is typically used to clear or reinitialize the subscription identifier
     * in cases such as transaction rollback or cleanup operations.
     *
     * @param servicesTransaction The service transaction whose subscription identifier
     *            needs to be reset. @AIGeneratedComment.
     */
    @Override
    public void resetSubscriptionIdentifier(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
    {
        _subscriptionIdentifierLocalService.resetSubscriptionIdentifier(servicesTransaction);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier updateSubscriptionIdentifier(
            com.alepo.se.crm.subscriber.model.SubscriptionIdentifier subscriptionIdentifier)
    {
        return _subscriptionIdentifierLocalService.updateSubscriptionIdentifier(subscriptionIdentifier);
    }


    @Override
    public SubscriptionIdentifierLocalService getWrappedService()
    {
        return _subscriptionIdentifierLocalService;
    }


    @Override
    public void setWrappedService(SubscriptionIdentifierLocalService subscriptionIdentifierLocalService)
    {
        _subscriptionIdentifierLocalService = subscriptionIdentifierLocalService;
    }

    private SubscriptionIdentifierLocalService _subscriptionIdentifierLocalService;
}