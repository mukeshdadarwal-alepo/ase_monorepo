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


    public static Map<Long, String> fetchUnqiueSubscriptionIdentifierIndexValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        return getService().fetchUnqiueSubscriptionIdentifierIndexValueMap(subscriberIndex);
    }


    public static Map<String, String> fetchUnqiueSubscriptionIdentifierKeyValueMap(long subscriberIndex) throws PortalException, SystemException
    {
        return getService().fetchUnqiueSubscriptionIdentifierKeyValueMap(subscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static SubscriptionIdentifier getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(subscriberIndex, identifierKey, identifierValue,
                subscriptionType);
    }


    public static SubscriptionIdentifier getBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
    {
        return getService().getBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue);
    }


    public static List<SubscriptionIdentifier> getBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey)
    {
        return getService().getBySubscriberAndIdentifierKey(subscriberIndex, identifierKey);
    }


    public static List<SubscriptionIdentifier> getBySubscriberIndex(long subscriberIndex)
    {
        return getService().getBySubscriberIndex(subscriberIndex);
    }


    public static List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType)
    {
        return getService().getBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
    }


    public static List<SubscriptionIdentifier> getBySubscriberTypeAndIdentifierWithDescOrder(long subscriberIndex, String identifierKey,
            String subscriptionType)
    {
        return getService().getBySubscriberTypeAndIdentifierWithDescOrder(subscriberIndex, identifierKey, subscriptionType);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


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


    public static long getServiceRequestSubscriptionIdentifier(long userIndex, com.alepo.se.crm.subscriber.pojo.ServiceRequest serviceRequest,
            String subscriptionType)
    {
        return getService().getServiceRequestSubscriptionIdentifier(userIndex, serviceRequest, subscriptionType);
    }


    public static SubscriptionIdentifier getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return getService().getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(subscriberIndex, identifierKey, identifierValue,
                subscriptionType);
    }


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


    public static SubscriptionIdentifier getSubscriptionIdentifierByIdentifierKeyAndValue(String identifierKey, String identifierValue)
    {
        return getService().getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
    }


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


    public static SubscriptionIdentifier manageSubscriptionIdentifierEntity(com.alepo.se.crm.pc.model.ServiceParameters serviceParameter,
            String identifierValue, com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction);
    }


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
    public static SubscriptionIdentifier manageSubscriptionIdentifierEntity(com.alepo.se.crm.pc.model.ServiceParameters serviceParameter,
            String identifierValue, com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction, boolean isDependentRequest)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction, isDependentRequest);
    }


    public static SubscriptionIdentifier manageSubscriptionIdentifierForAddon(com.alepo.se.crm.pc.model.ServiceParameters serviceParameter,
            String identifierValue, com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().manageSubscriptionIdentifierForAddon(serviceParameter, identifierValue, servicesTransaction);
    }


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