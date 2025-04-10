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
package com.alepo.se.crm.provisioning.service.persistence.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchWebhookConfigException;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookConfigTable;
import com.alepo.se.crm.provisioning.model.impl.WebhookConfigImpl;
import com.alepo.se.crm.provisioning.model.impl.WebhookConfigModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.WebhookConfigPersistence;
import com.alepo.se.crm.provisioning.service.persistence.impl.constants.provisioningPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * The persistence implementation for the webhook config service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebhookConfigPersistence.class, BasePersistence.class})
public class WebhookConfigPersistenceImpl extends BasePersistenceImpl<WebhookConfig> implements WebhookConfigPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebhookConfigUtil</code> to access the webhook config persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebhookConfigImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the webhook configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook configs
     */
    @Override
    public List<WebhookConfig> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookConfig> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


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
    @Override
    public List<WebhookConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookConfig> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCompanyId;
                finderArgs = new Object[]{companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCompanyId;
            finderArgs = new Object[]{companyId, start, end, orderByComparator};
        }
        List<WebhookConfig> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookConfig>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookConfig webhookConfig : list)
                {
                    if (companyId != webhookConfig.getCompanyId())
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(3 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(3);
            }
            sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<WebhookConfig>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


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
    @Override
    public WebhookConfig findByCompanyId_First(long companyId, OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByCompanyId_First(companyId, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


    /**
     * Returns the first webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    @Override
    public WebhookConfig fetchByCompanyId_First(long companyId, OrderByComparator<WebhookConfig> orderByComparator)
    {
        List<WebhookConfig> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig findByCompanyId_Last(long companyId, OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByCompanyId_Last(companyId, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


    /**
     * Returns the last webhook config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook config, or <code>null</code> if a matching
     *         webhook config could not be found
     */
    @Override
    public WebhookConfig fetchByCompanyId_Last(long companyId, OrderByComparator<WebhookConfig> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookConfig> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig[] findByCompanyId_PrevAndNext(long webhookConfigId, long companyId, OrderByComparator<WebhookConfig> orderByComparator)
            throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = findByPrimaryKey(webhookConfigId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookConfig[] array = new WebhookConfigImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, webhookConfig, companyId, orderByComparator, true);
            array[1] = webhookConfig;
            array[2] = getByCompanyId_PrevAndNext(session, webhookConfig, companyId, orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected WebhookConfig getByCompanyId_PrevAndNext(Session session, WebhookConfig webhookConfig, long companyId,
            OrderByComparator<WebhookConfig> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    4 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(3);
        }
        sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
        sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookConfig))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookConfig> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the webhook configs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (WebhookConfig webhookConfig : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookConfig);
        }
    }


    /**
     * Returns the number of webhook configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook configs
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "webhookConfig.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByEventType;
    private FinderPath _finderPathWithoutPaginationFindByEventType;
    private FinderPath _finderPathCountByEventType;


    /**
     * Returns all the webhook configs where companyId = &#63; and eventType = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the matching webhook configs
     */
    @Override
    public List<WebhookConfig> findByEventType(long companyId, String eventType)
    {
        return findByEventType(companyId, eventType, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end)
    {
        return findByEventType(companyId, eventType, start, end, null);
    }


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
    @Override
    public List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return findByEventType(companyId, eventType, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookConfig> findByEventType(long companyId, String eventType, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache)
    {
        eventType = Objects.toString(eventType, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByEventType;
                finderArgs = new Object[]{companyId, eventType};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByEventType;
            finderArgs = new Object[]{companyId, eventType, start, end, orderByComparator};
        }
        List<WebhookConfig> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookConfig>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookConfig webhookConfig : list)
                {
                    if ((companyId != webhookConfig.getCompanyId()) || !eventType.equals(webhookConfig.getEventType()))
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_EVENTTYPE_COMPANYID_2);
            boolean bindEventType = false;
            if (eventType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EVENTTYPE_EVENTTYPE_3);
            }
            else
            {
                bindEventType = true;
                sb.append(_FINDER_COLUMN_EVENTTYPE_EVENTTYPE_2);
            }
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
                list = (List<WebhookConfig>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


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
    @Override
    public WebhookConfig findByEventType_First(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
            throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByEventType_First(companyId, eventType, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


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
    @Override
    public WebhookConfig fetchByEventType_First(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
    {
        List<WebhookConfig> list = findByEventType(companyId, eventType, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig findByEventType_Last(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
            throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByEventType_Last(companyId, eventType, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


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
    @Override
    public WebhookConfig fetchByEventType_Last(long companyId, String eventType, OrderByComparator<WebhookConfig> orderByComparator)
    {
        int count = countByEventType(companyId, eventType);
        if (count == 0)
        {
            return null;
        }
        List<WebhookConfig> list = findByEventType(companyId, eventType, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig[] findByEventType_PrevAndNext(long webhookConfigId, long companyId, String eventType,
            OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException
    {
        eventType = Objects.toString(eventType, "");
        WebhookConfig webhookConfig = findByPrimaryKey(webhookConfigId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookConfig[] array = new WebhookConfigImpl[3];
            array[0] = getByEventType_PrevAndNext(session, webhookConfig, companyId, eventType, orderByComparator, true);
            array[1] = webhookConfig;
            array[2] = getByEventType_PrevAndNext(session, webhookConfig, companyId, eventType, orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected WebhookConfig getByEventType_PrevAndNext(Session session, WebhookConfig webhookConfig, long companyId, String eventType,
            OrderByComparator<WebhookConfig> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
        sb.append(_FINDER_COLUMN_EVENTTYPE_COMPANYID_2);
        boolean bindEventType = false;
        if (eventType.isEmpty())
        {
            sb.append(_FINDER_COLUMN_EVENTTYPE_EVENTTYPE_3);
        }
        else
        {
            bindEventType = true;
            sb.append(_FINDER_COLUMN_EVENTTYPE_EVENTTYPE_2);
        }
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (bindEventType)
        {
            queryPos.add(eventType);
        }
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookConfig))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookConfig> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the webhook configs where companyId = &#63; and eventType = &#63; from
     * the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     */
    @Override
    public void removeByEventType(long companyId, String eventType)
    {
        for (WebhookConfig webhookConfig : findByEventType(companyId, eventType, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookConfig);
        }
    }


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType =
     * &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @return the number of matching webhook configs
     */
    @Override
    public int countByEventType(long companyId, String eventType)
    {
        eventType = Objects.toString(eventType, "");
        FinderPath finderPath = _finderPathCountByEventType;
        Object[] finderArgs = new Object[]{companyId, eventType};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_EVENTTYPE_COMPANYID_2);
            boolean bindEventType = false;
            if (eventType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EVENTTYPE_EVENTTYPE_3);
            }
            else
            {
                bindEventType = true;
                sb.append(_FINDER_COLUMN_EVENTTYPE_EVENTTYPE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_EVENTTYPE_COMPANYID_2 = "webhookConfig.companyId = ? AND ";
    private static final String _FINDER_COLUMN_EVENTTYPE_EVENTTYPE_2 = "webhookConfig.eventType = ?";
    private static final String _FINDER_COLUMN_EVENTTYPE_EVENTTYPE_3 = "(webhookConfig.eventType IS NULL OR webhookConfig.eventType = '')";
    private FinderPath _finderPathWithPaginationFindByIsActive;
    private FinderPath _finderPathWithoutPaginationFindByIsActive;
    private FinderPath _finderPathCountByIsActive;


    /**
     * Returns all the webhook configs where companyId = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @return the matching webhook configs
     */
    @Override
    public List<WebhookConfig> findByIsActive(long companyId, boolean active)
    {
        return findByIsActive(companyId, active, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end)
    {
        return findByIsActive(companyId, active, start, end, null);
    }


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
    @Override
    public List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return findByIsActive(companyId, active, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookConfig> findByIsActive(long companyId, boolean active, int start, int end, OrderByComparator<WebhookConfig> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByIsActive;
                finderArgs = new Object[]{companyId, active};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByIsActive;
            finderArgs = new Object[]{companyId, active, start, end, orderByComparator};
        }
        List<WebhookConfig> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookConfig>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookConfig webhookConfig : list)
                {
                    if ((companyId != webhookConfig.getCompanyId()) || (active != webhookConfig.isActive()))
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_ISACTIVE_COMPANYID_2);
            sb.append(_FINDER_COLUMN_ISACTIVE_ACTIVE_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                queryPos.add(active);
                list = (List<WebhookConfig>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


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
    @Override
    public WebhookConfig findByIsActive_First(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
            throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByIsActive_First(companyId, active, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append(", active=");
        sb.append(active);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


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
    @Override
    public WebhookConfig fetchByIsActive_First(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
    {
        List<WebhookConfig> list = findByIsActive(companyId, active, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig findByIsActive_Last(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
            throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByIsActive_Last(companyId, active, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append(", active=");
        sb.append(active);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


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
    @Override
    public WebhookConfig fetchByIsActive_Last(long companyId, boolean active, OrderByComparator<WebhookConfig> orderByComparator)
    {
        int count = countByIsActive(companyId, active);
        if (count == 0)
        {
            return null;
        }
        List<WebhookConfig> list = findByIsActive(companyId, active, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig[] findByIsActive_PrevAndNext(long webhookConfigId, long companyId, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = findByPrimaryKey(webhookConfigId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookConfig[] array = new WebhookConfigImpl[3];
            array[0] = getByIsActive_PrevAndNext(session, webhookConfig, companyId, active, orderByComparator, true);
            array[1] = webhookConfig;
            array[2] = getByIsActive_PrevAndNext(session, webhookConfig, companyId, active, orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected WebhookConfig getByIsActive_PrevAndNext(Session session, WebhookConfig webhookConfig, long companyId, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
        sb.append(_FINDER_COLUMN_ISACTIVE_COMPANYID_2);
        sb.append(_FINDER_COLUMN_ISACTIVE_ACTIVE_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        queryPos.add(active);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookConfig))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookConfig> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the webhook configs where companyId = &#63; and active = &#63; from the
     * database.
     *
     * @param companyId the company ID
     * @param active the active
     */
    @Override
    public void removeByIsActive(long companyId, boolean active)
    {
        for (WebhookConfig webhookConfig : findByIsActive(companyId, active, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookConfig);
        }
    }


    /**
     * Returns the number of webhook configs where companyId = &#63; and active = &#63;.
     *
     * @param companyId the company ID
     * @param active the active
     * @return the number of matching webhook configs
     */
    @Override
    public int countByIsActive(long companyId, boolean active)
    {
        FinderPath finderPath = _finderPathCountByIsActive;
        Object[] finderArgs = new Object[]{companyId, active};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_ISACTIVE_COMPANYID_2);
            sb.append(_FINDER_COLUMN_ISACTIVE_ACTIVE_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                queryPos.add(active);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_ISACTIVE_COMPANYID_2 = "webhookConfig.companyId = ? AND ";
    private static final String _FINDER_COLUMN_ISACTIVE_ACTIVE_2 = "webhookConfig.active = ?";
    private FinderPath _finderPathWithPaginationFindByActiveEventType;
    private FinderPath _finderPathWithoutPaginationFindByActiveEventType;
    private FinderPath _finderPathCountByActiveEventType;


    /**
     * Returns all the webhook configs where companyId = &#63; and eventType = &#63; and
     * active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @return the matching webhook configs
     */
    @Override
    public List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active)
    {
        return findByActiveEventType(companyId, eventType, active, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end)
    {
        return findByActiveEventType(companyId, eventType, active, start, end, null);
    }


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
    @Override
    public List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        return findByActiveEventType(companyId, eventType, active, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookConfig> findByActiveEventType(long companyId, String eventType, boolean active, int start, int end,
            OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache)
    {
        eventType = Objects.toString(eventType, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByActiveEventType;
                finderArgs = new Object[]{companyId, eventType, active};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByActiveEventType;
            finderArgs = new Object[]{companyId, eventType, active, start, end, orderByComparator};
        }
        List<WebhookConfig> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookConfig>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookConfig webhookConfig : list)
                {
                    if ((companyId != webhookConfig.getCompanyId()) || !eventType.equals(webhookConfig.getEventType())
                            || (active != webhookConfig.isActive()))
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_COMPANYID_2);
            boolean bindEventType = false;
            if (eventType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_3);
            }
            else
            {
                bindEventType = true;
                sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_2);
            }
            sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_ACTIVE_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
                queryPos.add(active);
                list = (List<WebhookConfig>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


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
    @Override
    public WebhookConfig findByActiveEventType_First(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByActiveEventType_First(companyId, eventType, active, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append(", active=");
        sb.append(active);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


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
    @Override
    public WebhookConfig fetchByActiveEventType_First(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        List<WebhookConfig> list = findByActiveEventType(companyId, eventType, active, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig findByActiveEventType_Last(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByActiveEventType_Last(companyId, eventType, active, orderByComparator);
        if (webhookConfig != null)
        {
            return webhookConfig;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append(", active=");
        sb.append(active);
        sb.append("}");
        throw new NoSuchWebhookConfigException(sb.toString());
    }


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
    @Override
    public WebhookConfig fetchByActiveEventType_Last(long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator)
    {
        int count = countByActiveEventType(companyId, eventType, active);
        if (count == 0)
        {
            return null;
        }
        List<WebhookConfig> list = findByActiveEventType(companyId, eventType, active, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookConfig[] findByActiveEventType_PrevAndNext(long webhookConfigId, long companyId, String eventType, boolean active,
            OrderByComparator<WebhookConfig> orderByComparator) throws NoSuchWebhookConfigException
    {
        eventType = Objects.toString(eventType, "");
        WebhookConfig webhookConfig = findByPrimaryKey(webhookConfigId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookConfig[] array = new WebhookConfigImpl[3];
            array[0] = getByActiveEventType_PrevAndNext(session, webhookConfig, companyId, eventType, active, orderByComparator, true);
            array[1] = webhookConfig;
            array[2] = getByActiveEventType_PrevAndNext(session, webhookConfig, companyId, eventType, active, orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected WebhookConfig getByActiveEventType_PrevAndNext(Session session, WebhookConfig webhookConfig, long companyId, String eventType,
            boolean active, OrderByComparator<WebhookConfig> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
        sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_COMPANYID_2);
        boolean bindEventType = false;
        if (eventType.isEmpty())
        {
            sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_3);
        }
        else
        {
            bindEventType = true;
            sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_2);
        }
        sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_ACTIVE_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(WebhookConfigModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (bindEventType)
        {
            queryPos.add(eventType);
        }
        queryPos.add(active);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookConfig))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookConfig> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the webhook configs where companyId = &#63; and eventType = &#63; and
     * active = &#63; from the database.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     */
    @Override
    public void removeByActiveEventType(long companyId, String eventType, boolean active)
    {
        for (WebhookConfig webhookConfig : findByActiveEventType(companyId, eventType, active, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookConfig);
        }
    }


    /**
     * Returns the number of webhook configs where companyId = &#63; and eventType = &#63;
     * and active = &#63;.
     *
     * @param companyId the company ID
     * @param eventType the event type
     * @param active the active
     * @return the number of matching webhook configs
     */
    @Override
    public int countByActiveEventType(long companyId, String eventType, boolean active)
    {
        eventType = Objects.toString(eventType, "");
        FinderPath finderPath = _finderPathCountByActiveEventType;
        Object[] finderArgs = new Object[]{companyId, eventType, active};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_COMPANYID_2);
            boolean bindEventType = false;
            if (eventType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_3);
            }
            else
            {
                bindEventType = true;
                sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_2);
            }
            sb.append(_FINDER_COLUMN_ACTIVEEVENTTYPE_ACTIVE_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
                queryPos.add(active);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_ACTIVEEVENTTYPE_COMPANYID_2 = "webhookConfig.companyId = ? AND ";
    private static final String _FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_2 = "webhookConfig.eventType = ? AND ";
    private static final String _FINDER_COLUMN_ACTIVEEVENTTYPE_EVENTTYPE_3 = "(webhookConfig.eventType IS NULL OR webhookConfig.eventType = '') AND ";
    private static final String _FINDER_COLUMN_ACTIVEEVENTTYPE_ACTIVE_2 = "webhookConfig.active = ?";
    private FinderPath _finderPathFetchByHttpMethod;
    private FinderPath _finderPathCountByHttpMethod;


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
    @Override
    public WebhookConfig findByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
            throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByHttpMethod(companyId, eventType, httpMethod, executionOrder);
        if (webhookConfig == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("companyId=");
            sb.append(companyId);
            sb.append(", eventType=");
            sb.append(eventType);
            sb.append(", httpMethod=");
            sb.append(httpMethod);
            sb.append(", executionOrder=");
            sb.append(executionOrder);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchWebhookConfigException(sb.toString());
        }
        return webhookConfig;
    }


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
    @Override
    public WebhookConfig fetchByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
    {
        return fetchByHttpMethod(companyId, eventType, httpMethod, executionOrder, true);
    }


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
    @Override
    public WebhookConfig fetchByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder, boolean useFinderCache)
    {
        eventType = Objects.toString(eventType, "");
        httpMethod = Objects.toString(httpMethod, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{companyId, eventType, httpMethod, executionOrder};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByHttpMethod, finderArgs);
        }
        if (result instanceof WebhookConfig)
        {
            WebhookConfig webhookConfig = (WebhookConfig) result;
            if ((companyId != webhookConfig.getCompanyId()) || !Objects.equals(eventType, webhookConfig.getEventType())
                    || !Objects.equals(httpMethod, webhookConfig.getHttpMethod()) || (executionOrder != webhookConfig.getExecutionOrder()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_HTTPMETHOD_COMPANYID_2);
            boolean bindEventType = false;
            if (eventType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_HTTPMETHOD_EVENTTYPE_3);
            }
            else
            {
                bindEventType = true;
                sb.append(_FINDER_COLUMN_HTTPMETHOD_EVENTTYPE_2);
            }
            boolean bindHttpMethod = false;
            if (httpMethod.isEmpty())
            {
                sb.append(_FINDER_COLUMN_HTTPMETHOD_HTTPMETHOD_3);
            }
            else
            {
                bindHttpMethod = true;
                sb.append(_FINDER_COLUMN_HTTPMETHOD_HTTPMETHOD_2);
            }
            sb.append(_FINDER_COLUMN_HTTPMETHOD_EXECUTIONORDER_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
                if (bindHttpMethod)
                {
                    queryPos.add(httpMethod);
                }
                queryPos.add(executionOrder);
                List<WebhookConfig> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByHttpMethod, finderArgs, list);
                    }
                }
                else
                {
                    WebhookConfig webhookConfig = list.get(0);
                    result = webhookConfig;
                    cacheResult(webhookConfig);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (WebhookConfig) result;
        }
    }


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
    @Override
    public WebhookConfig removeByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
            throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = findByHttpMethod(companyId, eventType, httpMethod, executionOrder);
        return remove(webhookConfig);
    }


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
    @Override
    public int countByHttpMethod(long companyId, String eventType, String httpMethod, long executionOrder)
    {
        eventType = Objects.toString(eventType, "");
        httpMethod = Objects.toString(httpMethod, "");
        FinderPath finderPath = _finderPathCountByHttpMethod;
        Object[] finderArgs = new Object[]{companyId, eventType, httpMethod, executionOrder};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_WEBHOOKCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_HTTPMETHOD_COMPANYID_2);
            boolean bindEventType = false;
            if (eventType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_HTTPMETHOD_EVENTTYPE_3);
            }
            else
            {
                bindEventType = true;
                sb.append(_FINDER_COLUMN_HTTPMETHOD_EVENTTYPE_2);
            }
            boolean bindHttpMethod = false;
            if (httpMethod.isEmpty())
            {
                sb.append(_FINDER_COLUMN_HTTPMETHOD_HTTPMETHOD_3);
            }
            else
            {
                bindHttpMethod = true;
                sb.append(_FINDER_COLUMN_HTTPMETHOD_HTTPMETHOD_2);
            }
            sb.append(_FINDER_COLUMN_HTTPMETHOD_EXECUTIONORDER_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
                if (bindHttpMethod)
                {
                    queryPos.add(httpMethod);
                }
                queryPos.add(executionOrder);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_HTTPMETHOD_COMPANYID_2 = "webhookConfig.companyId = ? AND ";
    private static final String _FINDER_COLUMN_HTTPMETHOD_EVENTTYPE_2 = "webhookConfig.eventType = ? AND ";
    private static final String _FINDER_COLUMN_HTTPMETHOD_EVENTTYPE_3 = "(webhookConfig.eventType IS NULL OR webhookConfig.eventType = '') AND ";
    private static final String _FINDER_COLUMN_HTTPMETHOD_HTTPMETHOD_2 = "webhookConfig.httpMethod = ? AND ";
    private static final String _FINDER_COLUMN_HTTPMETHOD_HTTPMETHOD_3 = "(webhookConfig.httpMethod IS NULL OR webhookConfig.httpMethod = '') AND ";
    private static final String _FINDER_COLUMN_HTTPMETHOD_EXECUTIONORDER_2 = "webhookConfig.executionOrder = ?";


    public WebhookConfigPersistenceImpl()
    {
        setModelClass(WebhookConfig.class);
        setModelImplClass(WebhookConfigImpl.class);
        setModelPKClass(long.class);
        setTable(WebhookConfigTable.INSTANCE);
    }


    /**
     * Caches the webhook config in the entity cache if it is enabled.
     *
     * @param webhookConfig the webhook config
     */
    @Override
    public void cacheResult(WebhookConfig webhookConfig)
    {
        entityCache.putResult(WebhookConfigImpl.class, webhookConfig.getPrimaryKey(), webhookConfig);
        finderCache.putResult(_finderPathFetchByHttpMethod, new Object[]{webhookConfig.getCompanyId(), webhookConfig.getEventType(),
                webhookConfig.getHttpMethod(), webhookConfig.getExecutionOrder()}, webhookConfig);
    }


    /**
     * Caches the webhook configs in the entity cache if it is enabled.
     *
     * @param webhookConfigs the webhook configs
     */
    @Override
    public void cacheResult(List<WebhookConfig> webhookConfigs)
    {
        for (WebhookConfig webhookConfig : webhookConfigs)
        {
            if (entityCache.getResult(WebhookConfigImpl.class, webhookConfig.getPrimaryKey()) == null)
            {
                cacheResult(webhookConfig);
            }
        }
    }


    /**
     * Clears the cache for all webhook configs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(WebhookConfigImpl.class);
        finderCache.clearCache(WebhookConfigImpl.class);
    }


    /**
     * Clears the cache for the webhook config.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebhookConfig webhookConfig)
    {
        entityCache.removeResult(WebhookConfigImpl.class, webhookConfig);
    }


    @Override
    public void clearCache(List<WebhookConfig> webhookConfigs)
    {
        for (WebhookConfig webhookConfig : webhookConfigs)
        {
            entityCache.removeResult(WebhookConfigImpl.class, webhookConfig);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(WebhookConfigImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(WebhookConfigImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(WebhookConfigModelImpl webhookConfigModelImpl)
    {
        Object[] args = new Object[]{webhookConfigModelImpl.getCompanyId(), webhookConfigModelImpl.getEventType(),
                webhookConfigModelImpl.getHttpMethod(), webhookConfigModelImpl.getExecutionOrder()};
        finderCache.putResult(_finderPathCountByHttpMethod, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByHttpMethod, args, webhookConfigModelImpl);
    }


    /**
     * Creates a new webhook config with the primary key. Does not add the webhook config
     * to the database.
     *
     * @param webhookConfigId the primary key for the new webhook config
     * @return the new webhook config
     */
    @Override
    public WebhookConfig create(long webhookConfigId)
    {
        WebhookConfig webhookConfig = new WebhookConfigImpl();
        webhookConfig.setNew(true);
        webhookConfig.setPrimaryKey(webhookConfigId);
        webhookConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webhookConfig;
    }


    /**
     * Removes the webhook config with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config that was removed
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    @Override
    public WebhookConfig remove(long webhookConfigId) throws NoSuchWebhookConfigException
    {
        return remove((Serializable) webhookConfigId);
    }


    /**
     * Removes the webhook config with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the webhook config
     * @return the webhook config that was removed
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    @Override
    public WebhookConfig remove(Serializable primaryKey) throws NoSuchWebhookConfigException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebhookConfig webhookConfig = (WebhookConfig) session.get(WebhookConfigImpl.class, primaryKey);
            if (webhookConfig == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebhookConfigException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webhookConfig);
        }
        catch (NoSuchWebhookConfigException noSuchEntityException)
        {
            throw noSuchEntityException;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    @Override
    protected WebhookConfig removeImpl(WebhookConfig webhookConfig)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webhookConfig))
            {
                webhookConfig = (WebhookConfig) session.get(WebhookConfigImpl.class, webhookConfig.getPrimaryKeyObj());
            }
            if (webhookConfig != null)
            {
                session.delete(webhookConfig);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        if (webhookConfig != null)
        {
            clearCache(webhookConfig);
        }
        return webhookConfig;
    }


    @Override
    public WebhookConfig updateImpl(WebhookConfig webhookConfig)
    {
        boolean isNew = webhookConfig.isNew();
        if (!(webhookConfig instanceof WebhookConfigModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(webhookConfig.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(webhookConfig);
                throw new IllegalArgumentException("Implement ModelWrapper in webhookConfig proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom WebhookConfig implementation " + webhookConfig.getClass());
        }
        WebhookConfigModelImpl webhookConfigModelImpl = (WebhookConfigModelImpl) webhookConfig;
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        Date now = new Date();
        if (isNew && (webhookConfig.getCreateDate() == null))
        {
            if (serviceContext == null)
            {
                webhookConfig.setCreateDate(now);
            }
            else
            {
                webhookConfig.setCreateDate(serviceContext.getCreateDate(now));
            }
        }
        if (!webhookConfigModelImpl.hasSetModifiedDate())
        {
            if (serviceContext == null)
            {
                webhookConfig.setModifiedDate(now);
            }
            else
            {
                webhookConfig.setModifiedDate(serviceContext.getModifiedDate(now));
            }
        }
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webhookConfig);
            }
            else
            {
                webhookConfig = (WebhookConfig) session.merge(webhookConfig);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        entityCache.putResult(WebhookConfigImpl.class, webhookConfigModelImpl, false, true);
        cacheUniqueFindersCache(webhookConfigModelImpl);
        if (isNew)
        {
            webhookConfig.setNew(false);
        }
        webhookConfig.resetOriginalValues();
        return webhookConfig;
    }


    /**
     * Returns the webhook config with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the webhook config
     * @return the webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    @Override
    public WebhookConfig findByPrimaryKey(Serializable primaryKey) throws NoSuchWebhookConfigException
    {
        WebhookConfig webhookConfig = fetchByPrimaryKey(primaryKey);
        if (webhookConfig == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebhookConfigException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webhookConfig;
    }


    /**
     * Returns the webhook config with the primary key or throws a
     * <code>NoSuchWebhookConfigException</code> if it could not be found.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config
     * @throws NoSuchWebhookConfigException if a webhook config with the primary key could
     *             not be found
     */
    @Override
    public WebhookConfig findByPrimaryKey(long webhookConfigId) throws NoSuchWebhookConfigException
    {
        return findByPrimaryKey((Serializable) webhookConfigId);
    }


    /**
     * Returns the webhook config with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param webhookConfigId the primary key of the webhook config
     * @return the webhook config, or <code>null</code> if a webhook config with the
     *         primary key could not be found
     */
    @Override
    public WebhookConfig fetchByPrimaryKey(long webhookConfigId)
    {
        return fetchByPrimaryKey((Serializable) webhookConfigId);
    }


    /**
     * Returns all the webhook configs.
     *
     * @return the webhook configs
     */
    @Override
    public List<WebhookConfig> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookConfig> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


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
    @Override
    public List<WebhookConfig> findAll(int start, int end, OrderByComparator<WebhookConfig> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookConfig> findAll(int start, int end, OrderByComparator<WebhookConfig> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindAll;
                finderArgs = FINDER_ARGS_EMPTY;
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindAll;
            finderArgs = new Object[]{start, end, orderByComparator};
        }
        List<WebhookConfig> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookConfig>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBHOOKCONFIG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBHOOKCONFIG;
                sql = sql.concat(WebhookConfigModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebhookConfig>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


    /**
     * Removes all the webhook configs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebhookConfig webhookConfig : findAll())
        {
            remove(webhookConfig);
        }
    }


    /**
     * Returns the number of webhook configs.
     *
     * @return the number of webhook configs
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_WEBHOOKCONFIG);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "webhookConfigId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_WEBHOOKCONFIG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebhookConfigModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the webhook config persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new WebhookConfigModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
        _finderPathWithPaginationFindByEventType = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByEventType", new String[]{Long.class.getName(), String.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId", "eventType"}, true);
        _finderPathWithoutPaginationFindByEventType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByEventType",
                new String[]{Long.class.getName(), String.class.getName()}, new String[]{"companyId", "eventType"}, true);
        _finderPathCountByEventType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEventType",
                new String[]{Long.class.getName(), String.class.getName()}, new String[]{"companyId", "eventType"}, false);
        _finderPathWithPaginationFindByIsActive = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByIsActive", new String[]{Long.class.getName(), Boolean.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId", "active"}, true);
        _finderPathWithoutPaginationFindByIsActive = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByIsActive",
                new String[]{Long.class.getName(), Boolean.class.getName()}, new String[]{"companyId", "active"}, true);
        _finderPathCountByIsActive = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByIsActive",
                new String[]{Long.class.getName(), Boolean.class.getName()}, new String[]{"companyId", "active"}, false);
        _finderPathWithPaginationFindByActiveEventType = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByActiveEventType", new String[]{Long.class.getName(), String.class.getName(),
                        Boolean.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId", "eventType", "active"}, true);
        _finderPathWithoutPaginationFindByActiveEventType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByActiveEventType",
                new String[]{Long.class.getName(), String.class.getName(), Boolean.class.getName()}, new String[]{"companyId", "eventType", "active"},
                true);
        _finderPathCountByActiveEventType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByActiveEventType",
                new String[]{Long.class.getName(), String.class.getName(), Boolean.class.getName()}, new String[]{"companyId", "eventType", "active"},
                false);
        _finderPathFetchByHttpMethod = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByHttpMethod",
                new String[]{Long.class.getName(), String.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"companyId", "eventType", "httpMethod", "executionOrder"}, true);
        _finderPathCountByHttpMethod = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByHttpMethod",
                new String[]{Long.class.getName(), String.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"companyId", "eventType", "httpMethod", "executionOrder"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(WebhookConfigImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_WEBHOOKCONFIG = "SELECT webhookConfig FROM WebhookConfig webhookConfig";
    private static final String _SQL_SELECT_WEBHOOKCONFIG_WHERE = "SELECT webhookConfig FROM WebhookConfig webhookConfig WHERE ";
    private static final String _SQL_COUNT_WEBHOOKCONFIG = "SELECT COUNT(webhookConfig) FROM WebhookConfig webhookConfig";
    private static final String _SQL_COUNT_WEBHOOKCONFIG_WHERE = "SELECT COUNT(webhookConfig) FROM WebhookConfig webhookConfig WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webhookConfig.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebhookConfig exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No WebhookConfig exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(WebhookConfigPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebhookConfigModelArgumentsResolver implements ArgumentsResolver
    {

        @Override
        public Object[] getArguments(FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn, boolean original)
        {
            String[] columnNames = finderPath.getColumnNames();
            if ((columnNames == null) || (columnNames.length == 0))
            {
                if (baseModel.isNew())
                {
                    return FINDER_ARGS_EMPTY;
                }
                return null;
            }
            WebhookConfigModelImpl webhookConfigModelImpl = (WebhookConfigModelImpl) baseModel;
            long columnBitmask = webhookConfigModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webhookConfigModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webhookConfigModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webhookConfigModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebhookConfigImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebhookConfigTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebhookConfigModelImpl webhookConfigModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webhookConfigModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webhookConfigModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}