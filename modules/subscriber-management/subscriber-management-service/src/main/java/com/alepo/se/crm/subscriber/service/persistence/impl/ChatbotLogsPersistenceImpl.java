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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchChatbotLogsException;
import com.alepo.se.crm.subscriber.model.ChatbotLogs;
import com.alepo.se.crm.subscriber.model.ChatbotLogsTable;
import com.alepo.se.crm.subscriber.model.impl.ChatbotLogsImpl;
import com.alepo.se.crm.subscriber.model.impl.ChatbotLogsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.ChatbotLogsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.HashMap;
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
 * The persistence implementation for the chatbot logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ChatbotLogsPersistence.class, BasePersistence.class})
public class ChatbotLogsPersistenceImpl extends BasePersistenceImpl<ChatbotLogs> implements ChatbotLogsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ChatbotLogsUtil</code> to access the chatbot logs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ChatbotLogsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySubscriberId;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberId;
    private FinderPath _finderPathCountBySubscriberId;


    /**
     * Returns all the chatbot logses where subscriberId = &#63; and companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching chatbot logses
     */
    @Override
    public List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId)
    {
        return findBySubscriberId(subscriberId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end)
    {
        return findBySubscriberId(subscriberId, companyId, start, end, null);
    }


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
    @Override
    public List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end,
            OrderByComparator<ChatbotLogs> orderByComparator)
    {
        return findBySubscriberId(subscriberId, companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<ChatbotLogs> findBySubscriberId(String subscriberId, long companyId, int start, int end,
            OrderByComparator<ChatbotLogs> orderByComparator, boolean useFinderCache)
    {
        subscriberId = Objects.toString(subscriberId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberId;
                finderArgs = new Object[]{subscriberId, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberId;
            finderArgs = new Object[]{subscriberId, companyId, start, end, orderByComparator};
        }
        List<ChatbotLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ChatbotLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ChatbotLogs chatbotLogs : list)
                {
                    if (!subscriberId.equals(chatbotLogs.getSubscriberId()) || (companyId != chatbotLogs.getCompanyId()))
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
            sb.append(_SQL_SELECT_CHATBOTLOGS_WHERE);
            boolean bindSubscriberId = false;
            if (subscriberId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3);
            }
            else
            {
                bindSubscriberId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ChatbotLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriberId)
                {
                    queryPos.add(subscriberId);
                }
                queryPos.add(companyId);
                list = (List<ChatbotLogs>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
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
    @Override
    public ChatbotLogs findBySubscriberId_First(String subscriberId, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
            throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = fetchBySubscriberId_First(subscriberId, companyId, orderByComparator);
        if (chatbotLogs != null)
        {
            return chatbotLogs;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberId=");
        sb.append(subscriberId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChatbotLogsException(sb.toString());
    }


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
    @Override
    public ChatbotLogs fetchBySubscriberId_First(String subscriberId, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        List<ChatbotLogs> list = findBySubscriberId(subscriberId, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public ChatbotLogs findBySubscriberId_Last(String subscriberId, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
            throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = fetchBySubscriberId_Last(subscriberId, companyId, orderByComparator);
        if (chatbotLogs != null)
        {
            return chatbotLogs;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberId=");
        sb.append(subscriberId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChatbotLogsException(sb.toString());
    }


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
    @Override
    public ChatbotLogs fetchBySubscriberId_Last(String subscriberId, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        int count = countBySubscriberId(subscriberId, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ChatbotLogs> list = findBySubscriberId(subscriberId, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public ChatbotLogs[] findBySubscriberId_PrevAndNext(long chatbotLogIndex, String subscriberId, long companyId,
            OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException
    {
        subscriberId = Objects.toString(subscriberId, "");
        ChatbotLogs chatbotLogs = findByPrimaryKey(chatbotLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            ChatbotLogs[] array = new ChatbotLogsImpl[3];
            array[0] = getBySubscriberId_PrevAndNext(session, chatbotLogs, subscriberId, companyId, orderByComparator, true);
            array[1] = chatbotLogs;
            array[2] = getBySubscriberId_PrevAndNext(session, chatbotLogs, subscriberId, companyId, orderByComparator, false);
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


    protected ChatbotLogs getBySubscriberId_PrevAndNext(Session session, ChatbotLogs chatbotLogs, String subscriberId, long companyId,
            OrderByComparator<ChatbotLogs> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CHATBOTLOGS_WHERE);
        boolean bindSubscriberId = false;
        if (subscriberId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3);
        }
        else
        {
            bindSubscriberId = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2);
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
            sb.append(ChatbotLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindSubscriberId)
        {
            queryPos.add(subscriberId);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(chatbotLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ChatbotLogs> list = query.list();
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
     * Removes all the chatbot logses where subscriberId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberId(String subscriberId, long companyId)
    {
        for (ChatbotLogs chatbotLogs : findBySubscriberId(subscriberId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(chatbotLogs);
        }
    }


    /**
     * Returns the number of chatbot logses where subscriberId = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching chatbot logses
     */
    @Override
    public int countBySubscriberId(String subscriberId, long companyId)
    {
        subscriberId = Objects.toString(subscriberId, "");
        FinderPath finderPath = _finderPathCountBySubscriberId;
        Object[] finderArgs = new Object[]{subscriberId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_CHATBOTLOGS_WHERE);
            boolean bindSubscriberId = false;
            if (subscriberId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3);
            }
            else
            {
                bindSubscriberId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriberId)
                {
                    queryPos.add(subscriberId);
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2 = "chatbotLogs.subscriberId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3 = "(chatbotLogs.subscriberId IS NULL OR chatbotLogs.subscriberId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2 = "chatbotLogs.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns all the chatbot logses where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching chatbot logses
     */
    @Override
    public List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, null);
    }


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
    @Override
    public List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<ChatbotLogs> orderByComparator)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<ChatbotLogs> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberIndex;
                finderArgs = new Object[]{subscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberIndex;
            finderArgs = new Object[]{subscriberIndex, companyId, start, end, orderByComparator};
        }
        List<ChatbotLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ChatbotLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ChatbotLogs chatbotLogs : list)
                {
                    if ((subscriberIndex != chatbotLogs.getSubscriberIndex()) || (companyId != chatbotLogs.getCompanyId()))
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
            sb.append(_SQL_SELECT_CHATBOTLOGS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ChatbotLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                list = (List<ChatbotLogs>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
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
    @Override
    public ChatbotLogs findBySubscriberIndex_First(long subscriberIndex, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
            throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = fetchBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
        if (chatbotLogs != null)
        {
            return chatbotLogs;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChatbotLogsException(sb.toString());
    }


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
    @Override
    public ChatbotLogs fetchBySubscriberIndex_First(long subscriberIndex, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        List<ChatbotLogs> list = findBySubscriberIndex(subscriberIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public ChatbotLogs findBySubscriberIndex_Last(long subscriberIndex, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
            throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = fetchBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
        if (chatbotLogs != null)
        {
            return chatbotLogs;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChatbotLogsException(sb.toString());
    }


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
    @Override
    public ChatbotLogs fetchBySubscriberIndex_Last(long subscriberIndex, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        int count = countBySubscriberIndex(subscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ChatbotLogs> list = findBySubscriberIndex(subscriberIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public ChatbotLogs[] findBySubscriberIndex_PrevAndNext(long chatbotLogIndex, long subscriberIndex, long companyId,
            OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = findByPrimaryKey(chatbotLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            ChatbotLogs[] array = new ChatbotLogsImpl[3];
            array[0] = getBySubscriberIndex_PrevAndNext(session, chatbotLogs, subscriberIndex, companyId, orderByComparator, true);
            array[1] = chatbotLogs;
            array[2] = getBySubscriberIndex_PrevAndNext(session, chatbotLogs, subscriberIndex, companyId, orderByComparator, false);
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


    protected ChatbotLogs getBySubscriberIndex_PrevAndNext(Session session, ChatbotLogs chatbotLogs, long subscriberIndex, long companyId,
            OrderByComparator<ChatbotLogs> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CHATBOTLOGS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(ChatbotLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(chatbotLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ChatbotLogs> list = query.list();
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
     * Removes all the chatbot logses where subscriberIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberIndex(long subscriberIndex, long companyId)
    {
        for (ChatbotLogs chatbotLogs : findBySubscriberIndex(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(chatbotLogs);
        }
    }


    /**
     * Returns the number of chatbot logses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching chatbot logses
     */
    @Override
    public int countBySubscriberIndex(long subscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndex;
        Object[] finderArgs = new Object[]{subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_CHATBOTLOGS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "chatbotLogs.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2 = "chatbotLogs.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the chatbot logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching chatbot logses
     */
    @Override
    public List<ChatbotLogs> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<ChatbotLogs> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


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
    @Override
    public List<ChatbotLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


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
    @Override
    public List<ChatbotLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChatbotLogs> orderByComparator,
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
        List<ChatbotLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ChatbotLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ChatbotLogs chatbotLogs : list)
                {
                    if (companyId != chatbotLogs.getCompanyId())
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
            sb.append(_SQL_SELECT_CHATBOTLOGS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ChatbotLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ChatbotLogs>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    @Override
    public ChatbotLogs findByCompanyId_First(long companyId, OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = fetchByCompanyId_First(companyId, orderByComparator);
        if (chatbotLogs != null)
        {
            return chatbotLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChatbotLogsException(sb.toString());
    }


    /**
     * Returns the first chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    @Override
    public ChatbotLogs fetchByCompanyId_First(long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        List<ChatbotLogs> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs
     * @throws NoSuchChatbotLogsException if a matching chatbot logs could not be found
     */
    @Override
    public ChatbotLogs findByCompanyId_Last(long companyId, OrderByComparator<ChatbotLogs> orderByComparator) throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = fetchByCompanyId_Last(companyId, orderByComparator);
        if (chatbotLogs != null)
        {
            return chatbotLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChatbotLogsException(sb.toString());
    }


    /**
     * Returns the last chatbot logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chatbot logs, or <code>null</code> if a matching chatbot
     *         logs could not be found
     */
    @Override
    public ChatbotLogs fetchByCompanyId_Last(long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ChatbotLogs> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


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
    @Override
    public ChatbotLogs[] findByCompanyId_PrevAndNext(long chatbotLogIndex, long companyId, OrderByComparator<ChatbotLogs> orderByComparator)
            throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = findByPrimaryKey(chatbotLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            ChatbotLogs[] array = new ChatbotLogsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, chatbotLogs, companyId, orderByComparator, true);
            array[1] = chatbotLogs;
            array[2] = getByCompanyId_PrevAndNext(session, chatbotLogs, companyId, orderByComparator, false);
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


    protected ChatbotLogs getByCompanyId_PrevAndNext(Session session, ChatbotLogs chatbotLogs, long companyId,
            OrderByComparator<ChatbotLogs> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CHATBOTLOGS_WHERE);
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
            sb.append(ChatbotLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(chatbotLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ChatbotLogs> list = query.list();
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
     * Removes all the chatbot logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ChatbotLogs chatbotLogs : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(chatbotLogs);
        }
    }


    /**
     * Returns the number of chatbot logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching chatbot logses
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_CHATBOTLOGS_WHERE);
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
                dummyFinderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "chatbotLogs.companyId = ?";


    public ChatbotLogsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("chatbotLogIndex", "chatbotlogindex");
        dbColumnNames.put("subscriberId", "subscriberid");
        dbColumnNames.put("subscriberIndex", "subscriberindex");
        dbColumnNames.put("operationName", "operationname");
        dbColumnNames.put("transactionId", "transactionid");
        setDBColumnNames(dbColumnNames);
        setModelClass(ChatbotLogs.class);
        setModelImplClass(ChatbotLogsImpl.class);
        setModelPKClass(long.class);
        setTable(ChatbotLogsTable.INSTANCE);
    }


    /**
     * Caches the chatbot logs in the entity cache if it is enabled.
     *
     * @param chatbotLogs the chatbot logs
     */
    @Override
    public void cacheResult(ChatbotLogs chatbotLogs)
    {
        dummyEntityCache.putResult(ChatbotLogsImpl.class, chatbotLogs.getPrimaryKey(), chatbotLogs);
    }


    /**
     * Caches the chatbot logses in the entity cache if it is enabled.
     *
     * @param chatbotLogses the chatbot logses
     */
    @Override
    public void cacheResult(List<ChatbotLogs> chatbotLogses)
    {
        for (ChatbotLogs chatbotLogs : chatbotLogses)
        {
            if (dummyEntityCache.getResult(ChatbotLogsImpl.class, chatbotLogs.getPrimaryKey()) == null)
            {
                cacheResult(chatbotLogs);
            }
        }
    }


    /**
     * Clears the cache for all chatbot logses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ChatbotLogsImpl.class);
        dummyFinderCache.clearCache(ChatbotLogsImpl.class);
    }


    /**
     * Clears the cache for the chatbot logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ChatbotLogs chatbotLogs)
    {
        dummyEntityCache.removeResult(ChatbotLogsImpl.class, chatbotLogs);
    }


    @Override
    public void clearCache(List<ChatbotLogs> chatbotLogses)
    {
        for (ChatbotLogs chatbotLogs : chatbotLogses)
        {
            dummyEntityCache.removeResult(ChatbotLogsImpl.class, chatbotLogs);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ChatbotLogsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ChatbotLogsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new chatbot logs with the primary key. Does not add the chatbot logs to
     * the database.
     *
     * @param chatbotLogIndex the primary key for the new chatbot logs
     * @return the new chatbot logs
     */
    @Override
    public ChatbotLogs create(long chatbotLogIndex)
    {
        ChatbotLogs chatbotLogs = new ChatbotLogsImpl();
        chatbotLogs.setNew(true);
        chatbotLogs.setPrimaryKey(chatbotLogIndex);
        chatbotLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return chatbotLogs;
    }


    /**
     * Removes the chatbot logs with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs that was removed
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    @Override
    public ChatbotLogs remove(long chatbotLogIndex) throws NoSuchChatbotLogsException
    {
        return remove((Serializable) chatbotLogIndex);
    }


    /**
     * Removes the chatbot logs with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the chatbot logs
     * @return the chatbot logs that was removed
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    @Override
    public ChatbotLogs remove(Serializable primaryKey) throws NoSuchChatbotLogsException
    {
        Session session = null;
        try
        {
            session = openSession();
            ChatbotLogs chatbotLogs = (ChatbotLogs) session.get(ChatbotLogsImpl.class, primaryKey);
            if (chatbotLogs == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchChatbotLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(chatbotLogs);
        }
        catch (NoSuchChatbotLogsException noSuchEntityException)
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
    protected ChatbotLogs removeImpl(ChatbotLogs chatbotLogs)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(chatbotLogs))
            {
                chatbotLogs = (ChatbotLogs) session.get(ChatbotLogsImpl.class, chatbotLogs.getPrimaryKeyObj());
            }
            if (chatbotLogs != null)
            {
                session.delete(chatbotLogs);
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
        if (chatbotLogs != null)
        {
            clearCache(chatbotLogs);
        }
        return chatbotLogs;
    }


    @Override
    public ChatbotLogs updateImpl(ChatbotLogs chatbotLogs)
    {
        boolean isNew = chatbotLogs.isNew();
        if (!(chatbotLogs instanceof ChatbotLogsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(chatbotLogs.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(chatbotLogs);
                throw new IllegalArgumentException("Implement ModelWrapper in chatbotLogs proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ChatbotLogs implementation " + chatbotLogs.getClass());
        }
        ChatbotLogsModelImpl chatbotLogsModelImpl = (ChatbotLogsModelImpl) chatbotLogs;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(chatbotLogs);
            }
            else
            {
                chatbotLogs = (ChatbotLogs) session.merge(chatbotLogs);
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
        dummyEntityCache.putResult(ChatbotLogsImpl.class, chatbotLogsModelImpl, false, true);
        if (isNew)
        {
            chatbotLogs.setNew(false);
        }
        chatbotLogs.resetOriginalValues();
        return chatbotLogs;
    }


    /**
     * Returns the chatbot logs with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the chatbot logs
     * @return the chatbot logs
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    @Override
    public ChatbotLogs findByPrimaryKey(Serializable primaryKey) throws NoSuchChatbotLogsException
    {
        ChatbotLogs chatbotLogs = fetchByPrimaryKey(primaryKey);
        if (chatbotLogs == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchChatbotLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return chatbotLogs;
    }


    /**
     * Returns the chatbot logs with the primary key or throws a
     * <code>NoSuchChatbotLogsException</code> if it could not be found.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs
     * @throws NoSuchChatbotLogsException if a chatbot logs with the primary key could not
     *             be found
     */
    @Override
    public ChatbotLogs findByPrimaryKey(long chatbotLogIndex) throws NoSuchChatbotLogsException
    {
        return findByPrimaryKey((Serializable) chatbotLogIndex);
    }


    /**
     * Returns the chatbot logs with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param chatbotLogIndex the primary key of the chatbot logs
     * @return the chatbot logs, or <code>null</code> if a chatbot logs with the primary
     *         key could not be found
     */
    @Override
    public ChatbotLogs fetchByPrimaryKey(long chatbotLogIndex)
    {
        return fetchByPrimaryKey((Serializable) chatbotLogIndex);
    }


    /**
     * Returns all the chatbot logses.
     *
     * @return the chatbot logses
     */
    @Override
    public List<ChatbotLogs> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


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
    @Override
    public List<ChatbotLogs> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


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
    @Override
    public List<ChatbotLogs> findAll(int start, int end, OrderByComparator<ChatbotLogs> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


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
    @Override
    public List<ChatbotLogs> findAll(int start, int end, OrderByComparator<ChatbotLogs> orderByComparator, boolean useFinderCache)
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
        List<ChatbotLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ChatbotLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CHATBOTLOGS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CHATBOTLOGS;
                sql = sql.concat(ChatbotLogsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ChatbotLogs>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the chatbot logses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ChatbotLogs chatbotLogs : findAll())
        {
            remove(chatbotLogs);
        }
    }


    /**
     * Returns the number of chatbot logses.
     *
     * @return the number of chatbot logses
     */
    @Override
    public int countAll()
    {
        Long count = (Long) dummyFinderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_CHATBOTLOGS);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
    public Set<String> getBadColumnNames()
    {
        return _badColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "chatbotlogindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CHATBOTLOGS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ChatbotLogsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the chatbot logs persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ChatbotLogsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySubscriberId = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberId", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriberid", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"subscriberid", "companyId"}, true);
        _finderPathCountBySubscriberId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"subscriberid", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriberindex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"subscriberindex", "companyId"}, true);
        _finderPathCountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"subscriberindex", "companyId"}, false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(ChatbotLogsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_CHATBOTLOGS = "SELECT chatbotLogs FROM ChatbotLogs chatbotLogs";
    private static final String _SQL_SELECT_CHATBOTLOGS_WHERE = "SELECT chatbotLogs FROM ChatbotLogs chatbotLogs WHERE ";
    private static final String _SQL_COUNT_CHATBOTLOGS = "SELECT COUNT(chatbotLogs) FROM ChatbotLogs chatbotLogs";
    private static final String _SQL_COUNT_CHATBOTLOGS_WHERE = "SELECT COUNT(chatbotLogs) FROM ChatbotLogs chatbotLogs WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "chatbotLogs.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ChatbotLogs exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ChatbotLogs exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ChatbotLogsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"chatbotLogIndex", "subscriberId", "subscriberIndex", "operationName", "transactionId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ChatbotLogsModelArgumentsResolver implements ArgumentsResolver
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
            ChatbotLogsModelImpl chatbotLogsModelImpl = (ChatbotLogsModelImpl) baseModel;
            long columnBitmask = chatbotLogsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(chatbotLogsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= chatbotLogsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(chatbotLogsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ChatbotLogsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ChatbotLogsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ChatbotLogsModelImpl chatbotLogsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = chatbotLogsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = chatbotLogsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}