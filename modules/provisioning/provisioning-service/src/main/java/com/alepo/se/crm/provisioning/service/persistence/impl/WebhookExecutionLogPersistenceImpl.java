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

import com.alepo.se.crm.provisioning.exception.NoSuchWebhookExecutionLogException;
import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;
import com.alepo.se.crm.provisioning.model.WebhookExecutionLogTable;
import com.alepo.se.crm.provisioning.model.impl.WebhookExecutionLogImpl;
import com.alepo.se.crm.provisioning.model.impl.WebhookExecutionLogModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.WebhookExecutionLogPersistence;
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
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the webhook execution log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebhookExecutionLogPersistence.class, BasePersistence.class})
public class WebhookExecutionLogPersistenceImpl extends BasePersistenceImpl<WebhookExecutionLog> implements WebhookExecutionLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebhookExecutionLogUtil</code> to access the webhook execution log
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebhookExecutionLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the webhook execution logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    @Override
    public List<WebhookExecutionLog> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookExecutionLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookExecutionLog> orderByComparator,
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
        List<WebhookExecutionLog> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookExecutionLog>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookExecutionLog webhookExecutionLog : list)
                {
                    if (companyId != webhookExecutionLog.getCompanyId())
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
            sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<WebhookExecutionLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a matching webhook execution log
     *             could not be found
     */
    @Override
    public WebhookExecutionLog findByCompanyId_First(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByCompanyId_First(companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


    /**
     * Returns the first webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook execution log, or <code>null</code> if a
     *         matching webhook execution log could not be found
     */
    @Override
    public WebhookExecutionLog fetchByCompanyId_First(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        List<WebhookExecutionLog> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog findByCompanyId_Last(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByCompanyId_Last(companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


    /**
     * Returns the last webhook execution log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook execution log, or <code>null</code> if a matching
     *         webhook execution log could not be found
     */
    @Override
    public WebhookExecutionLog fetchByCompanyId_Last(long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookExecutionLog> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog[] findByCompanyId_PrevAndNext(long executionLogId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = findByPrimaryKey(executionLogId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookExecutionLog[] array = new WebhookExecutionLogImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, webhookExecutionLog, companyId, orderByComparator, true);
            array[1] = webhookExecutionLog;
            array[2] = getByCompanyId_PrevAndNext(session, webhookExecutionLog, companyId, orderByComparator, false);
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


    protected WebhookExecutionLog getByCompanyId_PrevAndNext(Session session, WebhookExecutionLog webhookExecutionLog, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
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
            sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookExecutionLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookExecutionLog> list = query.list();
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
     * Removes all the webhook execution logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (WebhookExecutionLog webhookExecutionLog : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookExecutionLog);
        }
    }


    /**
     * Returns the number of webhook execution logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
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
            sb.append(_SQL_COUNT_WEBHOOKEXECUTIONLOG_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "webhookExecutionLog.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByWebhookConfigId;
    private FinderPath _finderPathWithoutPaginationFindByWebhookConfigId;
    private FinderPath _finderPathCountByWebhookConfigId;


    /**
     * Returns all the webhook execution logs where webhookConfigId = &#63; and companyId
     * = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    @Override
    public List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId)
    {
        return findByWebhookConfigId(webhookConfigId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end)
    {
        return findByWebhookConfigId(webhookConfigId, companyId, start, end, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return findByWebhookConfigId(webhookConfigId, companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookExecutionLog> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByWebhookConfigId;
                finderArgs = new Object[]{webhookConfigId, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByWebhookConfigId;
            finderArgs = new Object[]{webhookConfigId, companyId, start, end, orderByComparator};
        }
        List<WebhookExecutionLog> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookExecutionLog>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookExecutionLog webhookExecutionLog : list)
                {
                    if ((webhookConfigId != webhookExecutionLog.getWebhookConfigId()) || (companyId != webhookExecutionLog.getCompanyId()))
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
            sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(webhookConfigId);
                queryPos.add(companyId);
                list = (List<WebhookExecutionLog>) QueryUtil.list(query, getDialect(), start, end);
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
    @Override
    public WebhookExecutionLog findByWebhookConfigId_First(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByWebhookConfigId_First(webhookConfigId, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchByWebhookConfigId_First(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        List<WebhookExecutionLog> list = findByWebhookConfigId(webhookConfigId, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog findByWebhookConfigId_Last(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByWebhookConfigId_Last(webhookConfigId, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchByWebhookConfigId_Last(long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        int count = countByWebhookConfigId(webhookConfigId, companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookExecutionLog> list = findByWebhookConfigId(webhookConfigId, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog[] findByWebhookConfigId_PrevAndNext(long executionLogId, long webhookConfigId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = findByPrimaryKey(executionLogId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookExecutionLog[] array = new WebhookExecutionLogImpl[3];
            array[0] = getByWebhookConfigId_PrevAndNext(session, webhookExecutionLog, webhookConfigId, companyId, orderByComparator, true);
            array[1] = webhookExecutionLog;
            array[2] = getByWebhookConfigId_PrevAndNext(session, webhookExecutionLog, webhookConfigId, companyId, orderByComparator, false);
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


    protected WebhookExecutionLog getByWebhookConfigId_PrevAndNext(Session session, WebhookExecutionLog webhookExecutionLog, long webhookConfigId,
            long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
        sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2);
        sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2);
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
            sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(webhookConfigId);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookExecutionLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookExecutionLog> list = query.list();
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
     * Removes all the webhook execution logs where webhookConfigId = &#63; and companyId
     * = &#63; from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     */
    @Override
    public void removeByWebhookConfigId(long webhookConfigId, long companyId)
    {
        for (WebhookExecutionLog webhookExecutionLog : findByWebhookConfigId(webhookConfigId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookExecutionLog);
        }
    }


    /**
     * Returns the number of webhook execution logs where webhookConfigId = &#63; and
     * companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    @Override
    public int countByWebhookConfigId(long webhookConfigId, long companyId)
    {
        FinderPath finderPath = _finderPathCountByWebhookConfigId;
        Object[] finderArgs = new Object[]{webhookConfigId, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBHOOKEXECUTIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(webhookConfigId);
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

    private static final String _FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2 = "webhookExecutionLog.webhookConfigId = ? AND ";
    private static final String _FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2 = "webhookExecutionLog.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByEventType;
    private FinderPath _finderPathWithoutPaginationFindByEventType;
    private FinderPath _finderPathCountByEventType;


    /**
     * Returns all the webhook execution logs where eventType = &#63; and companyId =
     * &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    @Override
    public List<WebhookExecutionLog> findByEventType(String eventType, long companyId)
    {
        return findByEventType(eventType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end)
    {
        return findByEventType(eventType, companyId, start, end, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return findByEventType(eventType, companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookExecutionLog> findByEventType(String eventType, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        eventType = Objects.toString(eventType, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByEventType;
                finderArgs = new Object[]{eventType, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByEventType;
            finderArgs = new Object[]{eventType, companyId, start, end, orderByComparator};
        }
        List<WebhookExecutionLog> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookExecutionLog>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookExecutionLog webhookExecutionLog : list)
                {
                    if (!eventType.equals(webhookExecutionLog.getEventType()) || (companyId != webhookExecutionLog.getCompanyId()))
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
            sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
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
            sb.append(_FINDER_COLUMN_EVENTTYPE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
                queryPos.add(companyId);
                list = (List<WebhookExecutionLog>) QueryUtil.list(query, getDialect(), start, end);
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
    @Override
    public WebhookExecutionLog findByEventType_First(String eventType, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByEventType_First(eventType, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("eventType=");
        sb.append(eventType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchByEventType_First(String eventType, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        List<WebhookExecutionLog> list = findByEventType(eventType, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog findByEventType_Last(String eventType, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByEventType_Last(eventType, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("eventType=");
        sb.append(eventType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchByEventType_Last(String eventType, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        int count = countByEventType(eventType, companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookExecutionLog> list = findByEventType(eventType, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog[] findByEventType_PrevAndNext(long executionLogId, String eventType, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        eventType = Objects.toString(eventType, "");
        WebhookExecutionLog webhookExecutionLog = findByPrimaryKey(executionLogId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookExecutionLog[] array = new WebhookExecutionLogImpl[3];
            array[0] = getByEventType_PrevAndNext(session, webhookExecutionLog, eventType, companyId, orderByComparator, true);
            array[1] = webhookExecutionLog;
            array[2] = getByEventType_PrevAndNext(session, webhookExecutionLog, eventType, companyId, orderByComparator, false);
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


    protected WebhookExecutionLog getByEventType_PrevAndNext(Session session, WebhookExecutionLog webhookExecutionLog, String eventType,
            long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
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
        sb.append(_FINDER_COLUMN_EVENTTYPE_COMPANYID_2);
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
            sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindEventType)
        {
            queryPos.add(eventType);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookExecutionLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookExecutionLog> list = query.list();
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
     * Removes all the webhook execution logs where eventType = &#63; and companyId =
     * &#63; from the database.
     *
     * @param eventType the event type
     * @param companyId the company ID
     */
    @Override
    public void removeByEventType(String eventType, long companyId)
    {
        for (WebhookExecutionLog webhookExecutionLog : findByEventType(eventType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookExecutionLog);
        }
    }


    /**
     * Returns the number of webhook execution logs where eventType = &#63; and companyId
     * = &#63;.
     *
     * @param eventType the event type
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    @Override
    public int countByEventType(String eventType, long companyId)
    {
        eventType = Objects.toString(eventType, "");
        FinderPath finderPath = _finderPathCountByEventType;
        Object[] finderArgs = new Object[]{eventType, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBHOOKEXECUTIONLOG_WHERE);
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
            sb.append(_FINDER_COLUMN_EVENTTYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEventType)
                {
                    queryPos.add(eventType);
                }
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

    private static final String _FINDER_COLUMN_EVENTTYPE_EVENTTYPE_2 = "webhookExecutionLog.eventType = ? AND ";
    private static final String _FINDER_COLUMN_EVENTTYPE_EVENTTYPE_3 = "(webhookExecutionLog.eventType IS NULL OR webhookExecutionLog.eventType = '') AND ";
    private static final String _FINDER_COLUMN_EVENTTYPE_COMPANYID_2 = "webhookExecutionLog.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySuccess;
    private FinderPath _finderPathWithoutPaginationFindBySuccess;
    private FinderPath _finderPathCountBySuccess;


    /**
     * Returns all the webhook execution logs where success = &#63; and companyId = &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    @Override
    public List<WebhookExecutionLog> findBySuccess(boolean success, long companyId)
    {
        return findBySuccess(success, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end)
    {
        return findBySuccess(success, companyId, start, end, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return findBySuccess(success, companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookExecutionLog> findBySuccess(boolean success, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySuccess;
                finderArgs = new Object[]{success, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySuccess;
            finderArgs = new Object[]{success, companyId, start, end, orderByComparator};
        }
        List<WebhookExecutionLog> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookExecutionLog>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookExecutionLog webhookExecutionLog : list)
                {
                    if ((success != webhookExecutionLog.isSuccess()) || (companyId != webhookExecutionLog.getCompanyId()))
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
            sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_SUCCESS_SUCCESS_2);
            sb.append(_FINDER_COLUMN_SUCCESS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(success);
                queryPos.add(companyId);
                list = (List<WebhookExecutionLog>) QueryUtil.list(query, getDialect(), start, end);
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
    @Override
    public WebhookExecutionLog findBySuccess_First(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchBySuccess_First(success, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("success=");
        sb.append(success);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchBySuccess_First(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        List<WebhookExecutionLog> list = findBySuccess(success, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog findBySuccess_Last(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
            throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchBySuccess_Last(success, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("success=");
        sb.append(success);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchBySuccess_Last(boolean success, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        int count = countBySuccess(success, companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookExecutionLog> list = findBySuccess(success, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog[] findBySuccess_PrevAndNext(long executionLogId, boolean success, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = findByPrimaryKey(executionLogId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookExecutionLog[] array = new WebhookExecutionLogImpl[3];
            array[0] = getBySuccess_PrevAndNext(session, webhookExecutionLog, success, companyId, orderByComparator, true);
            array[1] = webhookExecutionLog;
            array[2] = getBySuccess_PrevAndNext(session, webhookExecutionLog, success, companyId, orderByComparator, false);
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


    protected WebhookExecutionLog getBySuccess_PrevAndNext(Session session, WebhookExecutionLog webhookExecutionLog, boolean success, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
        sb.append(_FINDER_COLUMN_SUCCESS_SUCCESS_2);
        sb.append(_FINDER_COLUMN_SUCCESS_COMPANYID_2);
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
            sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(success);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookExecutionLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookExecutionLog> list = query.list();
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
     * Removes all the webhook execution logs where success = &#63; and companyId = &#63;
     * from the database.
     *
     * @param success the success
     * @param companyId the company ID
     */
    @Override
    public void removeBySuccess(boolean success, long companyId)
    {
        for (WebhookExecutionLog webhookExecutionLog : findBySuccess(success, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookExecutionLog);
        }
    }


    /**
     * Returns the number of webhook execution logs where success = &#63; and companyId =
     * &#63;.
     *
     * @param success the success
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    @Override
    public int countBySuccess(boolean success, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySuccess;
        Object[] finderArgs = new Object[]{success, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBHOOKEXECUTIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_SUCCESS_SUCCESS_2);
            sb.append(_FINDER_COLUMN_SUCCESS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(success);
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

    private static final String _FINDER_COLUMN_SUCCESS_SUCCESS_2 = "webhookExecutionLog.success = ? AND ";
    private static final String _FINDER_COLUMN_SUCCESS_COMPANYID_2 = "webhookExecutionLog.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByModelInfo;
    private FinderPath _finderPathWithoutPaginationFindByModelInfo;
    private FinderPath _finderPathCountByModelInfo;


    /**
     * Returns all the webhook execution logs where modelName = &#63; and modelId = &#63;
     * and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @return the matching webhook execution logs
     */
    @Override
    public List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId)
    {
        return findByModelInfo(modelName, modelId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end)
    {
        return findByModelInfo(modelName, modelId, companyId, start, end, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return findByModelInfo(modelName, modelId, companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookExecutionLog> findByModelInfo(String modelName, String modelId, long companyId, int start, int end,
            OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
    {
        modelName = Objects.toString(modelName, "");
        modelId = Objects.toString(modelId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByModelInfo;
                finderArgs = new Object[]{modelName, modelId, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByModelInfo;
            finderArgs = new Object[]{modelName, modelId, companyId, start, end, orderByComparator};
        }
        List<WebhookExecutionLog> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookExecutionLog>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookExecutionLog webhookExecutionLog : list)
                {
                    if (!modelName.equals(webhookExecutionLog.getModelName()) || !modelId.equals(webhookExecutionLog.getModelId())
                            || (companyId != webhookExecutionLog.getCompanyId()))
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
            sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
            boolean bindModelName = false;
            if (modelName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MODELINFO_MODELNAME_3);
            }
            else
            {
                bindModelName = true;
                sb.append(_FINDER_COLUMN_MODELINFO_MODELNAME_2);
            }
            boolean bindModelId = false;
            if (modelId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MODELINFO_MODELID_3);
            }
            else
            {
                bindModelId = true;
                sb.append(_FINDER_COLUMN_MODELINFO_MODELID_2);
            }
            sb.append(_FINDER_COLUMN_MODELINFO_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindModelName)
                {
                    queryPos.add(modelName);
                }
                if (bindModelId)
                {
                    queryPos.add(modelId);
                }
                queryPos.add(companyId);
                list = (List<WebhookExecutionLog>) QueryUtil.list(query, getDialect(), start, end);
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
    @Override
    public WebhookExecutionLog findByModelInfo_First(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByModelInfo_First(modelName, modelId, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("modelName=");
        sb.append(modelName);
        sb.append(", modelId=");
        sb.append(modelId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchByModelInfo_First(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        List<WebhookExecutionLog> list = findByModelInfo(modelName, modelId, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog findByModelInfo_Last(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByModelInfo_Last(modelName, modelId, companyId, orderByComparator);
        if (webhookExecutionLog != null)
        {
            return webhookExecutionLog;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("modelName=");
        sb.append(modelName);
        sb.append(", modelId=");
        sb.append(modelId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookExecutionLogException(sb.toString());
    }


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
    @Override
    public WebhookExecutionLog fetchByModelInfo_Last(String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        int count = countByModelInfo(modelName, modelId, companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookExecutionLog> list = findByModelInfo(modelName, modelId, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public WebhookExecutionLog[] findByModelInfo_PrevAndNext(long executionLogId, String modelName, String modelId, long companyId,
            OrderByComparator<WebhookExecutionLog> orderByComparator) throws NoSuchWebhookExecutionLogException
    {
        modelName = Objects.toString(modelName, "");
        modelId = Objects.toString(modelId, "");
        WebhookExecutionLog webhookExecutionLog = findByPrimaryKey(executionLogId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookExecutionLog[] array = new WebhookExecutionLogImpl[3];
            array[0] = getByModelInfo_PrevAndNext(session, webhookExecutionLog, modelName, modelId, companyId, orderByComparator, true);
            array[1] = webhookExecutionLog;
            array[2] = getByModelInfo_PrevAndNext(session, webhookExecutionLog, modelName, modelId, companyId, orderByComparator, false);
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


    protected WebhookExecutionLog getByModelInfo_PrevAndNext(Session session, WebhookExecutionLog webhookExecutionLog, String modelName,
            String modelId, long companyId, OrderByComparator<WebhookExecutionLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE);
        boolean bindModelName = false;
        if (modelName.isEmpty())
        {
            sb.append(_FINDER_COLUMN_MODELINFO_MODELNAME_3);
        }
        else
        {
            bindModelName = true;
            sb.append(_FINDER_COLUMN_MODELINFO_MODELNAME_2);
        }
        boolean bindModelId = false;
        if (modelId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_MODELINFO_MODELID_3);
        }
        else
        {
            bindModelId = true;
            sb.append(_FINDER_COLUMN_MODELINFO_MODELID_2);
        }
        sb.append(_FINDER_COLUMN_MODELINFO_COMPANYID_2);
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
            sb.append(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindModelName)
        {
            queryPos.add(modelName);
        }
        if (bindModelId)
        {
            queryPos.add(modelId);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookExecutionLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookExecutionLog> list = query.list();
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
     * Removes all the webhook execution logs where modelName = &#63; and modelId = &#63;
     * and companyId = &#63; from the database.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     */
    @Override
    public void removeByModelInfo(String modelName, String modelId, long companyId)
    {
        for (WebhookExecutionLog webhookExecutionLog : findByModelInfo(modelName, modelId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookExecutionLog);
        }
    }


    /**
     * Returns the number of webhook execution logs where modelName = &#63; and modelId =
     * &#63; and companyId = &#63;.
     *
     * @param modelName the model name
     * @param modelId the model ID
     * @param companyId the company ID
     * @return the number of matching webhook execution logs
     */
    @Override
    public int countByModelInfo(String modelName, String modelId, long companyId)
    {
        modelName = Objects.toString(modelName, "");
        modelId = Objects.toString(modelId, "");
        FinderPath finderPath = _finderPathCountByModelInfo;
        Object[] finderArgs = new Object[]{modelName, modelId, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_WEBHOOKEXECUTIONLOG_WHERE);
            boolean bindModelName = false;
            if (modelName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MODELINFO_MODELNAME_3);
            }
            else
            {
                bindModelName = true;
                sb.append(_FINDER_COLUMN_MODELINFO_MODELNAME_2);
            }
            boolean bindModelId = false;
            if (modelId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MODELINFO_MODELID_3);
            }
            else
            {
                bindModelId = true;
                sb.append(_FINDER_COLUMN_MODELINFO_MODELID_2);
            }
            sb.append(_FINDER_COLUMN_MODELINFO_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindModelName)
                {
                    queryPos.add(modelName);
                }
                if (bindModelId)
                {
                    queryPos.add(modelId);
                }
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

    private static final String _FINDER_COLUMN_MODELINFO_MODELNAME_2 = "webhookExecutionLog.modelName = ? AND ";
    private static final String _FINDER_COLUMN_MODELINFO_MODELNAME_3 = "(webhookExecutionLog.modelName IS NULL OR webhookExecutionLog.modelName = '') AND ";
    private static final String _FINDER_COLUMN_MODELINFO_MODELID_2 = "webhookExecutionLog.modelId = ? AND ";
    private static final String _FINDER_COLUMN_MODELINFO_MODELID_3 = "(webhookExecutionLog.modelId IS NULL OR webhookExecutionLog.modelId = '') AND ";
    private static final String _FINDER_COLUMN_MODELINFO_COMPANYID_2 = "webhookExecutionLog.companyId = ?";


    public WebhookExecutionLogPersistenceImpl()
    {
        setModelClass(WebhookExecutionLog.class);
        setModelImplClass(WebhookExecutionLogImpl.class);
        setModelPKClass(long.class);
        setTable(WebhookExecutionLogTable.INSTANCE);
    }


    /**
     * Caches the webhook execution log in the entity cache if it is enabled.
     *
     * @param webhookExecutionLog the webhook execution log
     */
    @Override
    public void cacheResult(WebhookExecutionLog webhookExecutionLog)
    {
        entityCache.putResult(WebhookExecutionLogImpl.class, webhookExecutionLog.getPrimaryKey(), webhookExecutionLog);
    }


    /**
     * Caches the webhook execution logs in the entity cache if it is enabled.
     *
     * @param webhookExecutionLogs the webhook execution logs
     */
    @Override
    public void cacheResult(List<WebhookExecutionLog> webhookExecutionLogs)
    {
        for (WebhookExecutionLog webhookExecutionLog : webhookExecutionLogs)
        {
            if (entityCache.getResult(WebhookExecutionLogImpl.class, webhookExecutionLog.getPrimaryKey()) == null)
            {
                cacheResult(webhookExecutionLog);
            }
        }
    }


    /**
     * Clears the cache for all webhook execution logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(WebhookExecutionLogImpl.class);
        finderCache.clearCache(WebhookExecutionLogImpl.class);
    }


    /**
     * Clears the cache for the webhook execution log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebhookExecutionLog webhookExecutionLog)
    {
        entityCache.removeResult(WebhookExecutionLogImpl.class, webhookExecutionLog);
    }


    @Override
    public void clearCache(List<WebhookExecutionLog> webhookExecutionLogs)
    {
        for (WebhookExecutionLog webhookExecutionLog : webhookExecutionLogs)
        {
            entityCache.removeResult(WebhookExecutionLogImpl.class, webhookExecutionLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(WebhookExecutionLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(WebhookExecutionLogImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new webhook execution log with the primary key. Does not add the webhook
     * execution log to the database.
     *
     * @param executionLogId the primary key for the new webhook execution log
     * @return the new webhook execution log
     */
    @Override
    public WebhookExecutionLog create(long executionLogId)
    {
        WebhookExecutionLog webhookExecutionLog = new WebhookExecutionLogImpl();
        webhookExecutionLog.setNew(true);
        webhookExecutionLog.setPrimaryKey(executionLogId);
        webhookExecutionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webhookExecutionLog;
    }


    /**
     * Removes the webhook execution log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log that was removed
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    @Override
    public WebhookExecutionLog remove(long executionLogId) throws NoSuchWebhookExecutionLogException
    {
        return remove((Serializable) executionLogId);
    }


    /**
     * Removes the webhook execution log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the webhook execution log
     * @return the webhook execution log that was removed
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    @Override
    public WebhookExecutionLog remove(Serializable primaryKey) throws NoSuchWebhookExecutionLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebhookExecutionLog webhookExecutionLog = (WebhookExecutionLog) session.get(WebhookExecutionLogImpl.class, primaryKey);
            if (webhookExecutionLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebhookExecutionLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webhookExecutionLog);
        }
        catch (NoSuchWebhookExecutionLogException noSuchEntityException)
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
    protected WebhookExecutionLog removeImpl(WebhookExecutionLog webhookExecutionLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webhookExecutionLog))
            {
                webhookExecutionLog = (WebhookExecutionLog) session.get(WebhookExecutionLogImpl.class, webhookExecutionLog.getPrimaryKeyObj());
            }
            if (webhookExecutionLog != null)
            {
                session.delete(webhookExecutionLog);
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
        if (webhookExecutionLog != null)
        {
            clearCache(webhookExecutionLog);
        }
        return webhookExecutionLog;
    }


    @Override
    public WebhookExecutionLog updateImpl(WebhookExecutionLog webhookExecutionLog)
    {
        boolean isNew = webhookExecutionLog.isNew();
        if (!(webhookExecutionLog instanceof WebhookExecutionLogModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(webhookExecutionLog.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(webhookExecutionLog);
                throw new IllegalArgumentException("Implement ModelWrapper in webhookExecutionLog proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom WebhookExecutionLog implementation " + webhookExecutionLog.getClass());
        }
        WebhookExecutionLogModelImpl webhookExecutionLogModelImpl = (WebhookExecutionLogModelImpl) webhookExecutionLog;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webhookExecutionLog);
            }
            else
            {
                webhookExecutionLog = (WebhookExecutionLog) session.merge(webhookExecutionLog);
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
        entityCache.putResult(WebhookExecutionLogImpl.class, webhookExecutionLogModelImpl, false, true);
        if (isNew)
        {
            webhookExecutionLog.setNew(false);
        }
        webhookExecutionLog.resetOriginalValues();
        return webhookExecutionLog;
    }


    /**
     * Returns the webhook execution log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the webhook execution log
     * @return the webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    @Override
    public WebhookExecutionLog findByPrimaryKey(Serializable primaryKey) throws NoSuchWebhookExecutionLogException
    {
        WebhookExecutionLog webhookExecutionLog = fetchByPrimaryKey(primaryKey);
        if (webhookExecutionLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebhookExecutionLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webhookExecutionLog;
    }


    /**
     * Returns the webhook execution log with the primary key or throws a
     * <code>NoSuchWebhookExecutionLogException</code> if it could not be found.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log
     * @throws NoSuchWebhookExecutionLogException if a webhook execution log with the
     *             primary key could not be found
     */
    @Override
    public WebhookExecutionLog findByPrimaryKey(long executionLogId) throws NoSuchWebhookExecutionLogException
    {
        return findByPrimaryKey((Serializable) executionLogId);
    }


    /**
     * Returns the webhook execution log with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param executionLogId the primary key of the webhook execution log
     * @return the webhook execution log, or <code>null</code> if a webhook execution log
     *         with the primary key could not be found
     */
    @Override
    public WebhookExecutionLog fetchByPrimaryKey(long executionLogId)
    {
        return fetchByPrimaryKey((Serializable) executionLogId);
    }


    /**
     * Returns all the webhook execution logs.
     *
     * @return the webhook execution logs
     */
    @Override
    public List<WebhookExecutionLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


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
    @Override
    public List<WebhookExecutionLog> findAll(int start, int end, OrderByComparator<WebhookExecutionLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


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
    @Override
    public List<WebhookExecutionLog> findAll(int start, int end, OrderByComparator<WebhookExecutionLog> orderByComparator, boolean useFinderCache)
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
        List<WebhookExecutionLog> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookExecutionLog>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBHOOKEXECUTIONLOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBHOOKEXECUTIONLOG;
                sql = sql.concat(WebhookExecutionLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebhookExecutionLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the webhook execution logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebhookExecutionLog webhookExecutionLog : findAll())
        {
            remove(webhookExecutionLog);
        }
    }


    /**
     * Returns the number of webhook execution logs.
     *
     * @return the number of webhook execution logs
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
                Query query = session.createQuery(_SQL_COUNT_WEBHOOKEXECUTIONLOG);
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
        return "executionLogId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_WEBHOOKEXECUTIONLOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebhookExecutionLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the webhook execution log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new WebhookExecutionLogModelArgumentsResolver(), new HashMapDictionary<>());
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
        _finderPathWithPaginationFindByWebhookConfigId = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByWebhookConfigId", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"webhookConfigId", "companyId"}, true);
        _finderPathWithoutPaginationFindByWebhookConfigId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByWebhookConfigId",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"webhookConfigId", "companyId"}, true);
        _finderPathCountByWebhookConfigId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByWebhookConfigId",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"webhookConfigId", "companyId"}, false);
        _finderPathWithPaginationFindByEventType = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByEventType", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"eventType", "companyId"}, true);
        _finderPathWithoutPaginationFindByEventType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByEventType",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"eventType", "companyId"}, true);
        _finderPathCountByEventType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEventType",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"eventType", "companyId"}, false);
        _finderPathWithPaginationFindBySuccess = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySuccess", new String[]{Boolean.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"success", "companyId"}, true);
        _finderPathWithoutPaginationFindBySuccess = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySuccess",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"success", "companyId"}, true);
        _finderPathCountBySuccess = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySuccess",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"success", "companyId"}, false);
        _finderPathWithPaginationFindByModelInfo = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByModelInfo", new String[]{String.class.getName(), String.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"modelName", "modelId", "companyId"}, true);
        _finderPathWithoutPaginationFindByModelInfo = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByModelInfo",
                new String[]{String.class.getName(), String.class.getName(), Long.class.getName()}, new String[]{"modelName", "modelId", "companyId"},
                true);
        _finderPathCountByModelInfo = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByModelInfo",
                new String[]{String.class.getName(), String.class.getName(), Long.class.getName()}, new String[]{"modelName", "modelId", "companyId"},
                false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(WebhookExecutionLogImpl.class.getName());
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
    private static final String _SQL_SELECT_WEBHOOKEXECUTIONLOG = "SELECT webhookExecutionLog FROM WebhookExecutionLog webhookExecutionLog";
    private static final String _SQL_SELECT_WEBHOOKEXECUTIONLOG_WHERE = "SELECT webhookExecutionLog FROM WebhookExecutionLog webhookExecutionLog WHERE ";
    private static final String _SQL_COUNT_WEBHOOKEXECUTIONLOG = "SELECT COUNT(webhookExecutionLog) FROM WebhookExecutionLog webhookExecutionLog";
    private static final String _SQL_COUNT_WEBHOOKEXECUTIONLOG_WHERE = "SELECT COUNT(webhookExecutionLog) FROM WebhookExecutionLog webhookExecutionLog WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webhookExecutionLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebhookExecutionLog exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No WebhookExecutionLog exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(WebhookExecutionLogPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebhookExecutionLogModelArgumentsResolver implements ArgumentsResolver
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
            WebhookExecutionLogModelImpl webhookExecutionLogModelImpl = (WebhookExecutionLogModelImpl) baseModel;
            long columnBitmask = webhookExecutionLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webhookExecutionLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webhookExecutionLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webhookExecutionLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebhookExecutionLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebhookExecutionLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebhookExecutionLogModelImpl webhookExecutionLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webhookExecutionLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webhookExecutionLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}