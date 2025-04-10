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

import com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException;
import com.alepo.se.crm.provisioning.model.WebhookConfig;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the webhook config service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookConfigUtil
 * @generated
 */
@ProviderType
public interface WebhookConfigPersistence extends BasePersistence<WebhookConfig>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * WebhookConfigUtil} to access the webhook config persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the webhook configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook configs
     */
    public java.util.List<WebhookConfig> findByCompanyId(long companyId);


    /**
     * Returns a range of all the webhook configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator)
            throws NoSuchWebhookConfigException;


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator)
            throws NoSuchWebhookConfigException;


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public WebhookConfig[] findByCompanyId_PrevAndNext(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Removes all the webhook configs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of webhook configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook configs
     */
    public int countByCompanyId(long companyId);


    /**
     * Returns all the webhook configs where companyId = &#63; and eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configs
     */
    public java.util.List<WebhookConfig> findByEventType(long companyId, String eventType);


    /**
     * Returns a range of all the webhook configs where companyId = &#63; and eventType =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByEventType_First(long companyId, String eventType,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByEventType_First(long companyId, String eventType,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByEventType_Last(long companyId, String eventType,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByEventType_Last(long companyId, String eventType,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63; and eventType = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param eventType the event type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public WebhookConfig[] findByEventType_PrevAndNext(long webhookConfigId, long companyId, String eventType,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Removes all the webhook configs where companyId = &#63; and eventType = &#63; from
     * the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     */
    public void removeByEventType(long companyId, String eventType);


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType =
     * &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the number of matching webhook configs
     */
    public int countByEventType(long companyId, String eventType);


    /**
     * Returns all the webhook configs where companyId = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @return the matching webhook configs
     */
    public java.util.List<WebhookConfig> findByIsActive(long companyId, boolean active);


    /**
     * Returns a range of all the webhook configs where companyId = &#63; and active =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByIsActive_First(long companyId, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByIsActive_First(long companyId, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByIsActive_Last(long companyId, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByIsActive_Last(long companyId, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63; and active = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public WebhookConfig[] findByIsActive_PrevAndNext(long webhookConfigId, long companyId, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Removes all the webhook configs where companyId = &#63; and active = &#63; from the
     * database.
     *
     * @param companyId the company ID
     * @param active the active
     */
    public void removeByIsActive(long companyId, boolean active);


    /**
     * Returns the number of webhook configs where companyId = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @return the number of matching webhook configs
     */
    public int countByIsActive(long companyId, boolean active);


    /**
     * Returns all the webhook configs where companyId = &#63; and eventType = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @return the matching webhook configs
     */
    public java.util.List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active);


    /**
     * Returns a range of all the webhook configs where companyId = &#63; and eventType =
     * &#63; and active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns an ordered range of all the webhook configs where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook configs
     */
    public java.util.List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByActiveEventType_First(long companyId, String eventType, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByActiveEventType_First(long companyId, String eventType, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByActiveEventType_Last(long companyId, String eventType, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63; and
     * eventType = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    public WebhookConfig fetchByActiveEventType_Last(long companyId, String eventType, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns the webhook configs before and after the current webhook config in the
     * ordered set where companyId = &#63; and eventType = &#63; and active = &#63;.
     *
     * @param webhookConfigId the primary key of the current webhook config
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public WebhookConfig[] findByActiveEventType_PrevAndNext(long webhookConfigId, long companyId, String eventType, boolean active,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException;


    /**
     * Removes all the webhook configs where companyId = &#63; and eventType = &#63; and
     * active = &#63; from the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     */
    public void removeByActiveEventType(long companyId, String eventType, boolean active);


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType = &#63;
     * and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @return the number of matching webhook configs
     */
    public int countByActiveEventType(long companyId, String eventType, boolean active);


    /**
     * Returns the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; or throws a
     * <code>NoSuchWebhookConfigException</code> if it could not be found.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the matching webhook config
     * @throws NoSuchWebhookConfigException if a matching webhook config could not be
     *             found
     */
    public WebhookConfig findByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
            throws NoSuchWebhookConfigException;


    /**
     * Returns the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the matching webhook config, or <code>null</code> if a matching webhook
     *         config could not be found
     */
    public WebhookConfig fetchByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder);


    /**
     * Returns the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @param useFinderCache whether to use the finder cache
     * @return the matching webhook config, or <code>null</code> if a matching webhook
     *         config could not be found
     */
    public WebhookConfig fetchByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder, boolean useFinderCache);


    /**
     * Removes the webhook config where companyId = &#63; and eventType = &#63; and
     * httpMethod = &#63; and executionOrder = &#63; from the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the webhook config that was removed
     */
    public WebhookConfig removeByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
            throws NoSuchWebhookConfigException;


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType = &#63;
     * and httpMethod = &#63; and executionOrder = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param httpMethod the http method
     * @param executionOrder the execution order
     * @return the number of matching webhook configs
     */
    public int countByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder);


    /**
     * Caches the webhook config in the entity cache if it is enabled.
     *
     * @param webhookConfig the webhook config
     */
    public void cacheResult(WebhookConfig webhookConfig);


    /**
     * Caches the webhook configs in the entity cache if it is enabled.
     *
     * @param webhookConfigs the webhook configs
     */
    public void cacheResult(java.util.List<WebhookConfig> webhookConfigs);


    /**
     * Creates a new webhook config with the primary key. Does not add the webhook config
     * to the database.
     *
     * @param webhookConfigId the primary key for the new webhook config
     * @return the new webhook config
     */
    public WebhookConfig create(long webhookConfigId);


    /**
     * Removes the webhook config with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config that was removed
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public WebhookConfig remove(long webhookConfigId) throws NoSuchWebhookConfigException;


    public WebhookConfig updateImpl(WebhookConfig webhookConfig);


    /**
     * Returns the webhook config with the primary key or throws a
     * <code>NoSuchWebhookConfigException</code> if it could not be found.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    public WebhookConfig findByPrimaryKey(long webhookConfigId) throws NoSuchWebhookConfigException;


    /**
     * Returns the webhook config with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config, or <code>null</code> if a webhook config with the
     *         primary key could not be found
     */
    public WebhookConfig fetchByPrimaryKey(long webhookConfigId);


    /**
     * Returns all the webhook configs.
     *
     * @return the webhook configs
     */
    public java.util.List<WebhookConfig> findAll();


    /**
     * Returns a range of all the webhook configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @return the range of webhook configs
     */
    public java.util.List<WebhookConfig> findAll(int start, int end);


    /**
     * Returns an ordered range of all the webhook configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of webhook configs
     */
    public java.util.List<WebhookConfig> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator);


    /**
     * Returns an ordered range of all the webhook configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook configs
     * @param end the upper bound of the range of webhook configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of webhook configs
     */
    public java.util.List<WebhookConfig> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the webhook configs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of webhook configs.
     *
     * @return the number of webhook configs
     */
    public int countAll();
}