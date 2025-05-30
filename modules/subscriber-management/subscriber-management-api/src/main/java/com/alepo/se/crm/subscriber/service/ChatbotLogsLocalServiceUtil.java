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

import com.alepo.se.crm.subscriber.model.ChatbotLogs;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ChatbotLogs. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.ChatbotLogsLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ChatbotLogsLocalService
 * @generated
 */
public class ChatbotLogsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.ChatbotLogsLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the chatbot logs to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChatbotLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chatbotLogs the chatbot logs
     * @return the chatbot logs that was added
     */
    public static ChatbotLogs addChatbotLogs(ChatbotLogs chatbotLogs)
    {
        return getService().addChatbotLogs(chatbotLogs);
    }


    /**
     * Creates a new chatbot logs with the primary key. Does not add the chatbot logs to
     * the database.
     *
     * @param chatbotLogIndex the primary key for the new chatbot logs
     * @return the new chatbot logs
     */
    public static ChatbotLogs createChatbotLogs(long chatbotLogIndex)
    {
        return getService().createChatbotLogs(chatbotLogIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the chatbot logs from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChatbotLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chatbotLogs the chatbot logs
     * @return the chatbot logs that was removed
     */
    public static ChatbotLogs deleteChatbotLogs(ChatbotLogs chatbotLogs)
    {
        return getService().deleteChatbotLogs(chatbotLogs);
    }


    /**
     * Deletes the chatbot logs with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChatbotLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs that was removed
     * @throws PortalException if a chatbot logs with the primary key could not be found
     */
    public static ChatbotLogs deleteChatbotLogs(long chatbotLogIndex) throws PortalException
    {
        return getService().deleteChatbotLogs(chatbotLogIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ChatbotLogsModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ChatbotLogsModelImpl</code>.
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


    public static ChatbotLogs fetchChatbotLogs(long chatbotLogIndex)
    {
        return getService().fetchChatbotLogs(chatbotLogIndex);
    }


    /**
     * Retrieves a list of ChatbotLogs entities based on the provided subscriberId. This
     * method is typically used to fetch all chatbot interaction logs for a specific
     * subscriber.
     *
     * @param subscriberId The unique identifier of the subscriber whose logs are to be
     *            retrieved.
     * @return A list of ChatbotLogs entities associated with the given subscriberId. If
     *         no logs are found, an empty list is returned. @AIGeneratedComment.
     */
    public static List<ChatbotLogs> findBySubscriberId(String subscriberId)
    {
        return getService().findBySubscriberId(subscriberId);
    }


    /**
     * Fetches chatbot logs by a numeric subscriber index. This method is useful when logs
     * are indexed by a numeric ID rather than a string-based subscriber ID.
     *
     * @param SubscriberIndex The index of the subscriber for which to retrieve the
     *            chatbot logs.
     * @return A list of ChatbotLogs entities that correspond to the specified
     *         SubscriberIndex. If no logs are found, an empty list is
     *         returned. @AIGeneratedComment.
     */
    public static List<ChatbotLogs> findBySubscriberIndex(long SubscriberIndex)
    {
        return getService().findBySubscriberIndex(SubscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the chatbot logs with the primary key.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs
     * @throws PortalException if a chatbot logs with the primary key could not be found
     */
    public static ChatbotLogs getChatbotLogs(long chatbotLogIndex) throws PortalException
    {
        return getService().getChatbotLogs(chatbotLogIndex);
    }


    /**
     * Returns a range of all the chatbot logses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @return the range of chatbot logses
     */
    public static List<ChatbotLogs> getChatbotLogses(int start, int end)
    {
        return getService().getChatbotLogses(start, end);
    }


    /**
     * Returns the number of chatbot logses.
     *
     * @return the number of chatbot logses
     */
    public static int getChatbotLogsesCount()
    {
        return getService().getChatbotLogsesCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
     * Updates the chatbot logs in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ChatbotLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param chatbotLogs the chatbot logs
     * @return the chatbot logs that was updated
     */
    public static ChatbotLogs updateChatbotLogs(ChatbotLogs chatbotLogs)
    {
        return getService().updateChatbotLogs(chatbotLogs);
    }


    public static ChatbotLogsLocalService getService()
    {
        return _service;
    }

    private static volatile ChatbotLogsLocalService _service;
}