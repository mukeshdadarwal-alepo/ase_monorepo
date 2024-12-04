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

import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for SubscriptionIdentifier. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SubscriptionIdentifierLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierLocalService
 * @generated
 */
public class SubscriptionIdentifierLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * SubscriptionIdentifierLocalServiceImpl</code> and rerun ServiceBuilder to
     * regenerate this class.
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
    public static SubscriptionIdentifier addSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier)
    {
        return getService().addSubscriptionIdentifier(subscriptionIdentifier);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscription identifier with the primary key. Does not add the
     * subscription identifier to the database.
     *
     * @param subscriptionIdentifierIndex the primary key for the new subscription
     *            identifier
     * @return the new subscription identifier
     */
    public static SubscriptionIdentifier createSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        return getService().createSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static SubscriptionIdentifier deleteSubscriptionIdentifier(long subscriptionIdentifierIndex) throws PortalException
    {
        return getService().deleteSubscriptionIdentifier(subscriptionIdentifierIndex);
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
    public static SubscriptionIdentifier deleteSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier)
    {
        return getService().deleteSubscriptionIdentifier(subscriptionIdentifier);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static SubscriptionIdentifier fetchSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        return getService().fetchSubscriptionIdentifier(subscriptionIdentifierIndex);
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
    public static Map<Long, String> fetchUnqiueSubscriptionIdentifierIndexValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        return getService().fetchUnqiueSubscriptionIdentifierIndexValueMap(subscriberIndex);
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
    public static Map<String, String> fetchUnqiueSubscriptionIdentifierKeyValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        return getService().fetchUnqiueSubscriptionIdentifierKeyValueMap(subscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static SubscriptionIdentifier getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(subscriberIndex, identifierKey, identifierValue,
                subscriptionType);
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
    public static SubscriptionIdentifier getBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
    {
        return getService().getBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue);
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
    public static List<SubscriptionIdentifier> getBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey)
    {
        return getService().getBySubscriberAndIdentifierKey(subscriberIndex, identifierKey);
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
    public static List<SubscriptionIdentifier> getBySubscriberIndex(long subscriberIndex)
    {
        return getService().getBySubscriberIndex(subscriberIndex);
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
    public static List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType)
    {
        return getService().getBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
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
    public static List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifierWithDescOrder(long subscriberIndex, String identifierKey,
            String subscriptionType)
    {
        return getService().getBySubscriberTypeAndIdentifierWithDescOrder(subscriberIndex, identifierKey, subscriptionType);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
    public static Map<String, List<SubscriptionIdentifier>> getOrderedSubscriptionTypeIdentifierMap(long subscriberIndex)
    {
        return getService().getOrderedSubscriptionTypeIdentifierMap(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static long getServiceRequestSubscriptionIdentifier(long userIndex, com.alepo.se.crm.subscriber.pojo.ServiceRequest serviceRequest,
            String subscriptionType)
    {
        return getService().getServiceRequestSubscriptionIdentifier(userIndex, serviceRequest, subscriptionType);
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
    public static SubscriptionIdentifier getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getService().getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(subscriberIndex, identifierKey, identifierValue,
                subscriptionType);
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
    public static SubscriptionIdentifier getSubscriberIdentifierByIDKeyAndType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getSubscriberIdentifierByIDKeyAndType(subscriberIndex, identifierKey, identifierValue, subscriptionType);
    }


    /**
     * Returns the subscription identifier with the primary key.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws PortalException if a subscription identifier with the primary key could not
     *             be found
     */
    public static SubscriptionIdentifier getSubscriptionIdentifier(long subscriptionIdentifierIndex) throws PortalException
    {
        return getService().getSubscriptionIdentifier(subscriptionIdentifierIndex);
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
    public static SubscriptionIdentifier getSubscriptionIdentifierByIdentifierKeyAndValue(String identifierKey, String identifierValue)
    {
        return getService().getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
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
    public static SubscriptionIdentifier getSubscriptionIdentifierByIdentifierValue(String IdentifierValue)
    {
        return getService().getSubscriptionIdentifierByIdentifierValue(IdentifierValue);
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
    public static List<SubscriptionIdentifier> getSubscriptionIdentifiers(int start, int end)
    {
        return getService().getSubscriptionIdentifiers(start, end);
    }


    /**
     * Returns the number of subscription identifiers.
     *
     * @return the number of subscription identifiers
     */
    public static int getSubscriptionIdentifiersCount()
    {
        return getService().getSubscriptionIdentifiersCount();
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
    public static SubscriptionIdentifier manageSubscriptionIdentifierEntity(com.alepo.se.crm.pc.model.ServiceParameters serviceParameter,
            String identifierValue, com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction);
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
    public static SubscriptionIdentifier manageSubscriptionIdentifierEntity(com.alepo.se.crm.pc.model.ServiceParameters serviceParameter,
            String identifierValue, com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction, boolean isDependentRequest)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction, isDependentRequest);
    }


    public static SubscriptionIdentifier manageSubscriptionIdentifierEntity(com.alepo.se.crm.pc.model.ServiceParameters addonParams,
            String identifierValue, com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails switchTransaction, boolean isDependentRequest)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierEntity(addonParams, identifierValue, switchTransaction, isDependentRequest);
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
    public static SubscriptionIdentifier manageSubscriptionIdentifierForAddon(com.alepo.se.crm.pc.model.ServiceParameters serviceParameter,
            String identifierValue, com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierForAddon(serviceParameter, identifierValue, servicesTransaction);
    }


    public static SubscriptionIdentifier manageSubscriptionIdentifierForAddon(com.alepo.se.crm.pc.model.ServiceParameters addonParams,
            String requestedIdentifier, com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails productSwitch)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierForAddon(addonParams, requestedIdentifier, productSwitch);
    }


    /**
     * Resets the subscription identifier associated with a given service transaction.
     * This method is typically used to clear or reinitialize the subscription identifier
     * in cases such as transaction rollback or cleanup operations.
     *
     * @param servicesTransaction The service transaction whose subscription identifier
     *            needs to be reset. @AIGeneratedComment.
     */
    public static void resetSubscriptionIdentifier(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
    {
        getService().resetSubscriptionIdentifier(servicesTransaction);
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
    public static SubscriptionIdentifier updateSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier)
    {
        return getService().updateSubscriptionIdentifier(subscriptionIdentifier);
    }


    public static SubscriptionIdentifierLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriptionIdentifierLocalService _service;
}