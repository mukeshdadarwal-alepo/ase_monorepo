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

import com.alepo.se.crm.provisioning.model.WebhookParameter;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the webhook parameter service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.WebhookParameterPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameterPersistence
 * @generated
 */
public class WebhookParameterUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(WebhookParameter webhookParameter)
    {
        getPersistence().clearCache(webhookParameter);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, WebhookParameter> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<WebhookParameter> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<WebhookParameter> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<WebhookParameter> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static WebhookParameter update(WebhookParameter webhookParameter)
    {
        return getPersistence().update(webhookParameter);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static WebhookParameter update(WebhookParameter webhookParameter, ServiceContext serviceContext)
    {
        return getPersistence().update(webhookParameter, serviceContext);
    }


    /**
     * Returns all the webhook parameters where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook parameters
     */
    public static List<WebhookParameter> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<WebhookParameter> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<WebhookParameter> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<WebhookParameter> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookParameter> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebhookParameter findByCompanyId_First(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public static WebhookParameter fetchByCompanyId_First(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static WebhookParameter findByCompanyId_Last(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    public static WebhookParameter fetchByCompanyId_Last(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static WebhookParameter[] findByCompanyId_PrevAndNext(long webhookParameterId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByCompanyId_PrevAndNext(webhookParameterId, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook parameters where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of webhook parameters where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook parameters
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Returns all the webhook parameters where webhookConfigId = &#63; and companyId =
     * &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the matching webhook parameters
     */
    public static List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId);
    }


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
    public static List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId, start, end);
    }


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
    public static List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId, start, end, orderByComparator);
    }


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
    public static List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByWebhookConfigId(webhookConfigId, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebhookParameter findByWebhookConfigId_First(long webhookConfigId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByWebhookConfigId_First(webhookConfigId, companyId, orderByComparator);
    }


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
    public static WebhookParameter fetchByWebhookConfigId_First(long webhookConfigId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().fetchByWebhookConfigId_First(webhookConfigId, companyId, orderByComparator);
    }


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
    public static WebhookParameter findByWebhookConfigId_Last(long webhookConfigId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByWebhookConfigId_Last(webhookConfigId, companyId, orderByComparator);
    }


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
    public static WebhookParameter fetchByWebhookConfigId_Last(long webhookConfigId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().fetchByWebhookConfigId_Last(webhookConfigId, companyId, orderByComparator);
    }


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
    public static WebhookParameter[] findByWebhookConfigId_PrevAndNext(long webhookParameterId, long webhookConfigId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByWebhookConfigId_PrevAndNext(webhookParameterId, webhookConfigId, companyId, orderByComparator);
    }


    /**
     * Removes all the webhook parameters where webhookConfigId = &#63; and companyId =
     * &#63; from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     */
    public static void removeByWebhookConfigId(long webhookConfigId, long companyId)
    {
        getPersistence().removeByWebhookConfigId(webhookConfigId, companyId);
    }


    /**
     * Returns the number of webhook parameters where webhookConfigId = &#63; and
     * companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the number of matching webhook parameters
     */
    public static int countByWebhookConfigId(long webhookConfigId, long companyId)
    {
        return getPersistence().countByWebhookConfigId(webhookConfigId, companyId);
    }


    /**
     * Returns all the webhook parameters where webhookConfigId = &#63; and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @return the matching webhook parameters
     */
    public static List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type)
    {
        return getPersistence().findByWebhookConfigIdAndType(webhookConfigId, type);
    }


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
    public static List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end)
    {
        return getPersistence().findByWebhookConfigIdAndType(webhookConfigId, type, start, end);
    }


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
    public static List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().findByWebhookConfigIdAndType(webhookConfigId, type, start, end, orderByComparator);
    }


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
    public static List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByWebhookConfigIdAndType(webhookConfigId, type, start, end, orderByComparator, useFinderCache);
    }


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
    public static WebhookParameter findByWebhookConfigIdAndType_First(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByWebhookConfigIdAndType_First(webhookConfigId, type, orderByComparator);
    }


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
    public static WebhookParameter fetchByWebhookConfigIdAndType_First(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().fetchByWebhookConfigIdAndType_First(webhookConfigId, type, orderByComparator);
    }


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
    public static WebhookParameter findByWebhookConfigIdAndType_Last(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByWebhookConfigIdAndType_Last(webhookConfigId, type, orderByComparator);
    }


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
    public static WebhookParameter fetchByWebhookConfigIdAndType_Last(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().fetchByWebhookConfigIdAndType_Last(webhookConfigId, type, orderByComparator);
    }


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
    public static WebhookParameter[] findByWebhookConfigIdAndType_PrevAndNext(long webhookParameterId, long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByWebhookConfigIdAndType_PrevAndNext(webhookParameterId, webhookConfigId, type, orderByComparator);
    }


    /**
     * Removes all the webhook parameters where webhookConfigId = &#63; and type = &#63;
     * from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     */
    public static void removeByWebhookConfigIdAndType(long webhookConfigId, String type)
    {
        getPersistence().removeByWebhookConfigIdAndType(webhookConfigId, type);
    }


    /**
     * Returns the number of webhook parameters where webhookConfigId = &#63; and type =
     * &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @return the number of matching webhook parameters
     */
    public static int countByWebhookConfigIdAndType(long webhookConfigId, String type)
    {
        return getPersistence().countByWebhookConfigIdAndType(webhookConfigId, type);
    }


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
    public static WebhookParameter findByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByWebhookConfigIdAndName(companyId, webhookConfigId, name);
    }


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
    public static WebhookParameter fetchByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name)
    {
        return getPersistence().fetchByWebhookConfigIdAndName(companyId, webhookConfigId, name);
    }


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
    public static WebhookParameter fetchByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name, boolean useFinderCache)
    {
        return getPersistence().fetchByWebhookConfigIdAndName(companyId, webhookConfigId, name, useFinderCache);
    }


    /**
     * Removes the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; from the database.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the webhook parameter that was removed
     */
    public static WebhookParameter removeByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().removeByWebhookConfigIdAndName(companyId, webhookConfigId, name);
    }


    /**
     * Returns the number of webhook parameters where companyId = &#63; and
     * webhookConfigId = &#63; and name = &#63;.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the number of matching webhook parameters
     */
    public static int countByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name)
    {
        return getPersistence().countByWebhookConfigIdAndName(companyId, webhookConfigId, name);
    }


    /**
     * Caches the webhook parameter in the entity cache if it is enabled.
     *
     * @param webhookParameter the webhook parameter
     */
    public static void cacheResult(WebhookParameter webhookParameter)
    {
        getPersistence().cacheResult(webhookParameter);
    }


    /**
     * Caches the webhook parameters in the entity cache if it is enabled.
     *
     * @param webhookParameters the webhook parameters
     */
    public static void cacheResult(List<WebhookParameter> webhookParameters)
    {
        getPersistence().cacheResult(webhookParameters);
    }


    /**
     * Creates a new webhook parameter with the primary key. Does not add the webhook
     * parameter to the database.
     *
     * @param webhookParameterId the primary key for the new webhook parameter
     * @return the new webhook parameter
     */
    public static WebhookParameter create(long webhookParameterId)
    {
        return getPersistence().create(webhookParameterId);
    }


    /**
     * Removes the webhook parameter with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter that was removed
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    public static WebhookParameter remove(long webhookParameterId) throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().remove(webhookParameterId);
    }


    public static WebhookParameter updateImpl(WebhookParameter webhookParameter)
    {
        return getPersistence().updateImpl(webhookParameter);
    }


    /**
     * Returns the webhook parameter with the primary key or throws a
     * <code>NoSuchWebhookParameterException</code> if it could not be found.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    public static WebhookParameter findByPrimaryKey(long webhookParameterId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException
    {
        return getPersistence().findByPrimaryKey(webhookParameterId);
    }


    /**
     * Returns the webhook parameter with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter, or <code>null</code> if a webhook parameter with the
     *         primary key could not be found
     */
    public static WebhookParameter fetchByPrimaryKey(long webhookParameterId)
    {
        return getPersistence().fetchByPrimaryKey(webhookParameterId);
    }


    /**
     * Returns all the webhook parameters.
     *
     * @return the webhook parameters
     */
    public static List<WebhookParameter> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<WebhookParameter> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<WebhookParameter> findAll(int start, int end, OrderByComparator<WebhookParameter> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<WebhookParameter> findAll(int start, int end, OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the webhook parameters from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of webhook parameters.
     *
     * @return the number of webhook parameters
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static WebhookParameterPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<WebhookParameterPersistence, WebhookParameterPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(WebhookParameterPersistence.class);
        ServiceTracker<WebhookParameterPersistence, WebhookParameterPersistence> serviceTracker = new ServiceTracker<WebhookParameterPersistence, WebhookParameterPersistence>(
                bundle.getBundleContext(), WebhookParameterPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}