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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException;
import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the webhook execution log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookExecutionLogUtil
 * @generated
 */
@ProviderType
public interface WebhookExecutionLogPersistence extends BasePersistence<WebhookExecutionLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * WebhookExecutionLogUtil} to access the webhook execution log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the webhook execution logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the webhook execution logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook execution logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns an ordered range of all the webhook execution logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the first webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the last webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the last webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public WebhookExecutionLog[] findByCompanyId_PrevAndNext(long executionLogId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Removes all the webhook execution logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of webhook execution logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Returns all the webhook execution logs where webhookConfigId = &#63; and companyId
     * = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId);


    /**
     * Returns a range of all the webhook execution logs where webhookConfigId = &#63; and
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
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook execution logs where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns an ordered range of all the webhook execution logs where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByWebhookConfigId_First(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the first webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByWebhookConfigId_First(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the last webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByWebhookConfigId_Last(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the last webhook execution log in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByWebhookConfigId_Last(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where webhookConfigId = &#63; and companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public WebhookExecutionLog[] findByWebhookConfigId_PrevAndNext(long executionLogId, long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Removes all the webhook execution logs where webhookConfigId = &#63; and companyId
     * = &#63; from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     */
    public void removeByWebhookConfigId(long webhookConfigId, long companyId);


    /**
     * Returns the number of webhook execution logs where webhookConfigId = &#63; and
     * companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public int countByWebhookConfigId(long webhookConfigId, long companyId);


    /**
     * Returns all the webhook execution logs where eventType = &#63; and companyId =
     * &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByEventType(String eventType, long companyId);


    /**
     * Returns a range of all the webhook execution logs where eventType = &#63; and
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
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook execution logs where eventType = &#63;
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
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns an ordered range of all the webhook execution logs where eventType = &#63;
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
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByEventType_First(String eventType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the first webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByEventType_First(String eventType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the last webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByEventType_Last(String eventType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the last webhook execution log in the ordered set where eventType = &#63;
     * and companyId = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByEventType_Last(String eventType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where eventType = &#63; and companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param eventType the event type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public WebhookExecutionLog[] findByEventType_PrevAndNext(long executionLogId, String eventType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Removes all the webhook execution logs where eventType = &#63; and companyId =
     * &#63; from the database.
     *
     * @param eventType the event type
     * @param companyId the company ID
     */
    public void removeByEventType(String eventType, long companyId);


    /**
     * Returns the number of webhook execution logs where eventType = &#63; and companyId
     * = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public int countByEventType(String eventType, long companyId);


    /**
     * Returns all the webhook execution logs where success = &#63; and companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findBySuccess(boolean success, long companyId);


    /**
     * Returns a range of all the webhook execution logs where success = &#63; and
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
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param success the success
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook execution logs where success = &#63;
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
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param success the success
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns an ordered range of all the webhook execution logs where success = &#63;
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
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param success the success
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook execution log in the ordered set where success = &#63;
     * and companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findBySuccess_First(boolean success, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the first webhook execution log in the ordered set where success = &#63;
     * and companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public WebhookExecutionLog fetchBySuccess_First(boolean success, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the last webhook execution log in the ordered set where success = &#63; and
     * companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findBySuccess_Last(boolean success, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the last webhook execution log in the ordered set where success = &#63; and
     * companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public WebhookExecutionLog fetchBySuccess_Last(boolean success, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where success = &#63; and companyId = &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param success the success
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public WebhookExecutionLog[] findBySuccess_PrevAndNext(long executionLogId, boolean success, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Removes all the webhook execution logs where success = &#63; and companyId = &#63;
     * from the database.
     *
     * @param success the success
     * @param companyId the company ID
     */
    public void removeBySuccess(boolean success, long companyId);


    /**
     * Returns the number of webhook execution logs where success = &#63; and companyId =
     * &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public int countBySuccess(boolean success, long companyId);


    /**
     * Returns all the webhook execution logs where modelName = &#63; and modelId = &#63;
     * and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId);


    /**
     * Returns a range of all the webhook execution logs where modelName = &#63; and
     * modelId = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook execution logs where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns an ordered range of all the webhook execution logs where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByModelInfo_First(String modelName, String modelId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the first webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByModelInfo_First(String modelName, String modelId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the last webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    public WebhookExecutionLog findByModelInfo_Last(String modelName, String modelId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the last webhook execution log in the ordered set where modelName = &#63;
     * and modelId = &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    public WebhookExecutionLog fetchByModelInfo_Last(String modelName, String modelId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns the webhook execution logs before and after the current webhook execution
     * log in the ordered set where modelName = &#63; and modelId = &#63; and companyId =
     * &#63;.
     *
     * @param executionLogId the primary key of the current webhook execution log
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public WebhookExecutionLog[] findByModelInfo_PrevAndNext(long executionLogId, String modelName, String modelId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException;


    /**
     * Removes all the webhook execution logs where modelName = &#63; and modelId = &#63;
     * and companyId = &#63; from the database.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     */
    public void removeByModelInfo(String modelName, String modelId, long companyId);


    /**
     * Returns the number of webhook execution logs where modelName = &#63; and modelId =
     * &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    public int countByModelInfo(String modelName, String modelId, long companyId);


    /**
     * Caches the webhook execution log in the entity cache if it is enabled.
     *
     * @param webhookExecutionLog the webhook execution log
     */
    public void cacheResult(WebhookExecutionLog webhookExecutionLog);


    /**
     * Caches the webhook execution logs in the entity cache if it is enabled.
     *
     * @param webhookExecutionLogs the webhook execution logs
     */
    public void cacheResult(java.util.List<WebhookExecutionLog> webhookExecutionLogs);


    /**
     * Creates a new webhook execution log with the primary key. Does not add the webhook
     * execution log to the database.
     *
     * @param executionLogId the primary key for the new webhook execution log
     * @return the new webhook execution log
     */
    public WebhookExecutionLog create(long executionLogId);


    /**
     * Removes the webhook execution log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log that was removed
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public WebhookExecutionLog remove(long executionLogId) throws NoSuchWebhookExecutionLogException;


    public WebhookExecutionLog updateImpl(WebhookExecutionLog webhookExecutionLog);


    /**
     * Returns the webhook execution log with the primary key or throws a
     * <code>NoSuchWebhookExecutionLogException</code> if it could not be found.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    public WebhookExecutionLog findByPrimaryKey(long executionLogId) throws NoSuchWebhookExecutionLogException;


    /**
     * Returns the webhook execution log with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log, or <code>null</code> if a webhook execution log
     *         with the primary key could not be found
     */
    public WebhookExecutionLog fetchByPrimaryKey(long executionLogId);


    /**
     * Returns all the webhook execution logs.
     *
     * @return the webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findAll();


    /**
     * Returns a range of all the webhook execution logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @return the range of webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the webhook execution logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator);


    /**
     * Returns an ordered range of all the webhook execution logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookExecutionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook execution logs
     * @param end the upper bound of the range of webhook execution logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of webhook execution logs
     */
    public java.util.List<WebhookExecutionLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the webhook execution logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of webhook execution logs.
     *
     * @return the number of webhook execution logs
     */
    public int countAll();
}