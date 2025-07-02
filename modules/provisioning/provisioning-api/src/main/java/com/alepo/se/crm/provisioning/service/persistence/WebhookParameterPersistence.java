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

import com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException;
import com.alepo.se.crm.provisioning.model.WebhookParameter;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the webhook parameter service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameterUtil
 * @generated
 */
@ProviderType
public interface WebhookParameterPersistence extends BasePersistence<WebhookParameter>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * WebhookParameterUtil} to access the webhook parameter persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the webhook parameters where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByCompanyId(long companyId);


    /**
     * Returns a range of all the webhook parameters where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook parameters where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns an ordered range of all the webhook parameters where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    public WebhookParameter findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Returns the first webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public WebhookParameter fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns the last webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    public WebhookParameter findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator)
            throws NoSuchWebhookParameterException;


    /**
     * Returns the last webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public WebhookParameter fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns the webhook parameters before and after the current webhook parameter in
     * the ordered set where companyId = &#63;.
     *
     * @param webhookParameterId the primary key of the current webhook parameter
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    public WebhookParameter[] findByCompanyId_PrevAndNext(long webhookParameterId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Removes all the webhook parameters where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of webhook parameters where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook parameters
     */
    public int countByCompanyId(long companyId);


    /**
     * Returns all the webhook parameters where webhookConfigId = &#63; and companyId =
     * &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId);


    /**
     * Returns a range of all the webhook parameters where webhookConfigId = &#63; and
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
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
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
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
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
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    public WebhookParameter findByWebhookConfigId_First(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public WebhookParameter fetchByWebhookConfigId_First(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    public WebhookParameter findByWebhookConfigId_Last(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public WebhookParameter fetchByWebhookConfigId_Last(long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns the webhook parameters before and after the current webhook parameter in
     * the ordered set where webhookConfigId = &#63; and companyId = &#63;.
     *
     * @param webhookParameterId the primary key of the current webhook parameter
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    public WebhookParameter[] findByWebhookConfigId_PrevAndNext(long webhookParameterId, long webhookConfigId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Removes all the webhook parameters where webhookConfigId = &#63; and companyId =
     * &#63; from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     */
    public void removeByWebhookConfigId(long webhookConfigId, long companyId);


    /**
     * Returns the number of webhook parameters where webhookConfigId = &#63; and
     * companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the number of matching webhook parameters
     */
    public int countByWebhookConfigId(long webhookConfigId, long companyId);


    /**
     * Returns all the webhook parameters where webhookConfigId = &#63; and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @return the matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type);


    /**
     * Returns a range of all the webhook parameters where webhookConfigId = &#63; and
     * type = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end);


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook parameters
     */
    public java.util.List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    public WebhookParameter findByWebhookConfigIdAndType_First(long webhookConfigId, String type,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public WebhookParameter fetchByWebhookConfigIdAndType_First(long webhookConfigId, String type,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    public WebhookParameter findByWebhookConfigIdAndType_Last(long webhookConfigId, String type,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public WebhookParameter fetchByWebhookConfigIdAndType_Last(long webhookConfigId, String type,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns the webhook parameters before and after the current webhook parameter in
     * the ordered set where webhookConfigId = &#63; and type = &#63;.
     *
     * @param webhookParameterId the primary key of the current webhook parameter
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    public WebhookParameter[] findByWebhookConfigIdAndType_PrevAndNext(long webhookParameterId, long webhookConfigId, String type,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException;


    /**
     * Removes all the webhook parameters where webhookConfigId = &#63; and type = &#63;
     * from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     */
    public void removeByWebhookConfigIdAndType(long webhookConfigId, String type);


    /**
     * Returns the number of webhook parameters where webhookConfigId = &#63; and type =
     * &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @return the number of matching webhook parameters
     */
    public int countByWebhookConfigIdAndType(long webhookConfigId, String type);


    /**
     * Returns the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; or throws a <code>NoSuchWebhookParameterException</code> if it
     * could not be found.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    public WebhookParameter findByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name) throws NoSuchWebhookParameterException;


    /**
     * Returns the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the matching webhook parameter, or <code>null</code> if a matching webhook
     *         parameter could not be found
     */
    public WebhookParameter fetchByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name);


    /**
     * Returns the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @param useFinderCache whether to use the finder cache
     * @return the matching webhook parameter, or <code>null</code> if a matching webhook
     *         parameter could not be found
     */
    public WebhookParameter fetchByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name, boolean useFinderCache);


    /**
     * Removes the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; from the database.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the webhook parameter that was removed
     */
    public WebhookParameter removeByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name) throws NoSuchWebhookParameterException;


    /**
     * Returns the number of webhook parameters where companyId = &#63; and
     * webhookConfigId = &#63; and name = &#63;.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the number of matching webhook parameters
     */
    public int countByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name);


    /**
     * Caches the webhook parameter in the entity cache if it is enabled.
     *
     * @param webhookParameter the webhook parameter
     */
    public void cacheResult(WebhookParameter webhookParameter);


    /**
     * Caches the webhook parameters in the entity cache if it is enabled.
     *
     * @param webhookParameters the webhook parameters
     */
    public void cacheResult(java.util.List<WebhookParameter> webhookParameters);


    /**
     * Creates a new webhook parameter with the primary key. Does not add the webhook
     * parameter to the database.
     *
     * @param webhookParameterId the primary key for the new webhook parameter
     * @return the new webhook parameter
     */
    public WebhookParameter create(long webhookParameterId);


    /**
     * Removes the webhook parameter with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter that was removed
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    public WebhookParameter remove(long webhookParameterId) throws NoSuchWebhookParameterException;


    public WebhookParameter updateImpl(WebhookParameter webhookParameter);


    /**
     * Returns the webhook parameter with the primary key or throws a
     * <code>NoSuchWebhookParameterException</code> if it could not be found.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    public WebhookParameter findByPrimaryKey(long webhookParameterId) throws NoSuchWebhookParameterException;


    /**
     * Returns the webhook parameter with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter, or <code>null</code> if a webhook parameter with the
     *         primary key could not be found
     */
    public WebhookParameter fetchByPrimaryKey(long webhookParameterId);


    /**
     * Returns all the webhook parameters.
     *
     * @return the webhook parameters
     */
    public java.util.List<WebhookParameter> findAll();


    /**
     * Returns a range of all the webhook parameters.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of webhook parameters
     */
    public java.util.List<WebhookParameter> findAll(int start, int end);


    /**
     * Returns an ordered range of all the webhook parameters.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of webhook parameters
     */
    public java.util.List<WebhookParameter> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator);


    /**
     * Returns an ordered range of all the webhook parameters.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of webhook parameters
     */
    public java.util.List<WebhookParameter> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the webhook parameters from the database.
     */
    public void removeAll();


    /**
     * Returns the number of webhook parameters.
     *
     * @return the number of webhook parameters
     */
    public int countAll();
}