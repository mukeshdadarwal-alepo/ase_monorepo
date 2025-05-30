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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchChatbotLogsException;
import com.alepo.se.crm.subscriber.model.ChatbotLogs;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the chatbot logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChatbotLogsUtil
 * @generated
 */
@ProviderType
public interface ChatbotLogsPersistence extends BasePersistence<ChatbotLogs>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ChatbotLogsUtil} to access the chatbot logs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the chatbot logses where subscriberId = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns a range of all the chatbot logses where subscriberId = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @return the range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the chatbot logses where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns an ordered range of all the chatbot logses where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first chatbot logs in the ordered set where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    public ChatbotLogs findBySubscriberId_First(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException;


    /**
     * Returns the first chatbot logs in the ordered set where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    public ChatbotLogs fetchBySubscriberId_First(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns the last chatbot logs in the ordered set where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    public ChatbotLogs findBySubscriberId_Last(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException;


    /**
     * Returns the last chatbot logs in the ordered set where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    public ChatbotLogs fetchBySubscriberId_Last(String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns the chatbot logses before and after the current chatbot logs in the ordered
     * set where subscriberId = &#63; and companyId = &#63;.
     *
     * @param chatbotLogIndex the primary key of the current chatbot logs
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next chatbot logs
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    public ChatbotLogs[] findBySubscriberId_PrevAndNext(long chatbotLogIndex, String subscriberId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException;


    /**
     * Removes all the chatbot logses where subscriberId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     */
    public void removeBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns the number of chatbot logses where subscriberId = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching chatbot logses
     */
    public int countBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns all the chatbot logses where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns a range of all the chatbot logses where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @return the range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the chatbot logses where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns an ordered range of all the chatbot logses where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first chatbot logs in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    public ChatbotLogs findBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException;


    /**
     * Returns the first chatbot logs in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    public ChatbotLogs fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns the last chatbot logs in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    public ChatbotLogs findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException;


    /**
     * Returns the last chatbot logs in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    public ChatbotLogs fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns the chatbot logses before and after the current chatbot logs in the ordered
     * set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param chatbotLogIndex the primary key of the current chatbot logs
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next chatbot logs
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    public ChatbotLogs[] findBySubscriberIndex_PrevAndNext(long chatbotLogIndex, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException;


    /**
     * Removes all the chatbot logses where subscriberIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the number of chatbot logses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching chatbot logses
     */
    public int countBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns all the chatbot logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findByCompanyId(long companyId);


    /**
     * Returns a range of all the chatbot logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @return the range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the chatbot logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns an ordered range of all the chatbot logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching chatbot logses
     */
    public java.util.List<ChatbotLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    public ChatbotLogs findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator)
            throws NoSuchChatbotLogsException;


    /**
     * Returns the first chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    public ChatbotLogs fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns the last chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    public ChatbotLogs findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator)
            throws NoSuchChatbotLogsException;


    /**
     * Returns the last chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    public ChatbotLogs fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns the chatbot logses before and after the current chatbot logs in the ordered
     * set where companyId = &#63;.
     *
     * @param chatbotLogIndex the primary key of the current chatbot logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next chatbot logs
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    public ChatbotLogs[] findByCompanyId_PrevAndNext(long chatbotLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException;


    /**
     * Removes all the chatbot logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of chatbot logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching chatbot logses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the chatbot logs in the entity cache if it is enabled.
     *
     * @param chatbotLogs the chatbot logs
     */
    public void cacheResult(ChatbotLogs chatbotLogs);


    /**
     * Caches the chatbot logses in the entity cache if it is enabled.
     *
     * @param chatbotLogses the chatbot logses
     */
    public void cacheResult(java.util.List<ChatbotLogs> chatbotLogses);


    /**
     * Creates a new chatbot logs with the primary key. Does not add the chatbot logs to
     * the database.
     *
     * @param chatbotLogIndex the primary key for the new chatbot logs
     * @return the new chatbot logs
     */
    public ChatbotLogs create(long chatbotLogIndex);


    /**
     * Removes the chatbot logs with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs that was removed
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    public ChatbotLogs remove(long chatbotLogIndex) throws NoSuchChatbotLogsException;


    public ChatbotLogs updateImpl(ChatbotLogs chatbotLogs);


    /**
     * Returns the chatbot logs with the primary key or throws a
     * <code>NoSuchChatbotLogsException</code> if it could not be found.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    public ChatbotLogs findByPrimaryKey(long chatbotLogIndex) throws NoSuchChatbotLogsException;


    /**
     * Returns the chatbot logs with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs, or <code>null</code> if a chatbot logs with the primary
     *         key could not be found
     */
    public ChatbotLogs fetchByPrimaryKey(long chatbotLogIndex);


    /**
     * Returns all the chatbot logses.
     *
     * @return the chatbot logses
     */
    public java.util.List<ChatbotLogs> findAll();


    /**
     * Returns a range of all the chatbot logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @return the range of chatbot logses
     */
    public java.util.List<ChatbotLogs> findAll(int start, int end);


    /**
     * Returns an ordered range of all the chatbot logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of chatbot logses
     */
    public java.util.List<ChatbotLogs> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator);


    /**
     * Returns an ordered range of all the chatbot logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChatbotLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chatbot logses
     * @param end the upper bound of the range of chatbot logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of chatbot logses
     */
    public java.util.List<ChatbotLogs> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ChatbotLogs> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the chatbot logses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of chatbot logses.
     *
     * @return the number of chatbot logses
     */
    public int countAll();
}