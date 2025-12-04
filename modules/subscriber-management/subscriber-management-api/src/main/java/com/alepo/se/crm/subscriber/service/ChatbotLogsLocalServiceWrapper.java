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
 * Provides a wrapper for {@link ChatbotLogsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ChatbotLogsLocalService
 * @generated
 */
public class ChatbotLogsLocalServiceWrapper implements ChatbotLogsLocalService, ServiceWrapper<ChatbotLogsLocalService>
{

    public ChatbotLogsLocalServiceWrapper(ChatbotLogsLocalService chatbotLogsLocalService)
    {
        _chatbotLogsLocalService = chatbotLogsLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.ChatbotLogs addChatbotLogs(com.alepo.se.crm.subscriber.model.ChatbotLogs chatbotLogs)
    {
        return _chatbotLogsLocalService.addChatbotLogs(chatbotLogs);
    }


    /**
     * Creates a new chatbot logs with the primary key. Does not add the chatbot logs to
     * the database.
     *
     * @param chatbotLogIndex the primary key for the new chatbot logs
     * @return the new chatbot logs
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ChatbotLogs createChatbotLogs(long chatbotLogIndex)
    {
        return _chatbotLogsLocalService.createChatbotLogs(chatbotLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chatbotLogsLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.subscriber.model.ChatbotLogs deleteChatbotLogs(com.alepo.se.crm.subscriber.model.ChatbotLogs chatbotLogs)
    {
        return _chatbotLogsLocalService.deleteChatbotLogs(chatbotLogs);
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
    @Override
    public com.alepo.se.crm.subscriber.model.ChatbotLogs deleteChatbotLogs(long chatbotLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chatbotLogsLocalService.deleteChatbotLogs(chatbotLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chatbotLogsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _chatbotLogsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _chatbotLogsLocalService.dynamicQuery();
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
        return _chatbotLogsLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _chatbotLogsLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _chatbotLogsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _chatbotLogsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _chatbotLogsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ChatbotLogs fetchChatbotLogs(long chatbotLogIndex)
    {
        return _chatbotLogsLocalService.fetchChatbotLogs(chatbotLogIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ChatbotLogs> findBySubscriberId(String subscriberId)
    {
        return _chatbotLogsLocalService.findBySubscriberId(subscriberId);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ChatbotLogs> findBySubscriberIndex(long SubscriberIndex)
    {
        return _chatbotLogsLocalService.findBySubscriberIndex(SubscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _chatbotLogsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the chatbot logs with the primary key.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs
     * @throws PortalException if a chatbot logs with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ChatbotLogs getChatbotLogs(long chatbotLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chatbotLogsLocalService.getChatbotLogs(chatbotLogIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ChatbotLogs> getChatbotLogses(int start, int end)
    {
        return _chatbotLogsLocalService.getChatbotLogses(start, end);
    }


    /**
     * Returns the number of chatbot logses.
     *
     * @return the number of chatbot logses
     */
    @Override
    public int getChatbotLogsesCount()
    {
        return _chatbotLogsLocalService.getChatbotLogsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _chatbotLogsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _chatbotLogsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _chatbotLogsLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.subscriber.model.ChatbotLogs updateChatbotLogs(com.alepo.se.crm.subscriber.model.ChatbotLogs chatbotLogs)
    {
        return _chatbotLogsLocalService.updateChatbotLogs(chatbotLogs);
    }


    @Override
    public ChatbotLogsLocalService getWrappedService()
    {
        return _chatbotLogsLocalService;
    }


    @Override
    public void setWrappedService(ChatbotLogsLocalService chatbotLogsLocalService)
    {
        _chatbotLogsLocalService = chatbotLogsLocalService;
    }

    private ChatbotLogsLocalService _chatbotLogsLocalService;
}