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
package com.alepo.se.crm.tt.service.persistence.impl;

import com.alepo.se.crm.tt.exception.NoSuchTTStandardReplyException;
import com.alepo.se.crm.tt.model.TTStandardReply;
import com.alepo.se.crm.tt.model.TTStandardReplyTable;
import com.alepo.se.crm.tt.model.impl.TTStandardReplyImpl;
import com.alepo.se.crm.tt.model.impl.TTStandardReplyModelImpl;
import com.alepo.se.crm.tt.service.persistence.TTStandardReplyPersistence;
import com.alepo.se.crm.tt.service.persistence.impl.constants.troubleticketsPersistenceConstants;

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
 * The persistence implementation for the tt standard reply service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TTStandardReplyPersistence.class, BasePersistence.class})
public class TTStandardReplyPersistenceImpl extends BasePersistenceImpl<TTStandardReply> implements TTStandardReplyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TTStandardReplyUtil</code> to access the tt standard reply persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TTStandardReplyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByTitle;
    private FinderPath _finderPathCountByTitle;


    /**
     * Returns the tt standard reply where title = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTTStandardReplyException</code> if it could not be found.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the matching tt standard reply
     * @throws NoSuchTTStandardReplyException if a matching tt standard reply could not be
     *             found
     */
    @Override
    public TTStandardReply findByTitle(String title, long companyId) throws NoSuchTTStandardReplyException
    {
        TTStandardReply ttStandardReply = fetchByTitle(title, companyId);
        if (ttStandardReply == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("title=");
            sb.append(title);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchTTStandardReplyException(sb.toString());
        }
        return ttStandardReply;
    }


    /**
     * Returns the tt standard reply where title = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    @Override
    public TTStandardReply fetchByTitle(String title, long companyId)
    {
        return fetchByTitle(title, companyId, true);
    }


    /**
     * Returns the tt standard reply where title = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param title the title
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    @Override
    public TTStandardReply fetchByTitle(String title, long companyId, boolean useFinderCache)
    {
        title = Objects.toString(title, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{title, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByTitle, finderArgs);
        }
        if (result instanceof TTStandardReply)
        {
            TTStandardReply ttStandardReply = (TTStandardReply) result;
            if (!Objects.equals(title, ttStandardReply.getTitle()) || (companyId != ttStandardReply.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_TTSTANDARDREPLY_WHERE);
            boolean bindTitle = false;
            if (title.isEmpty())
            {
                sb.append(_FINDER_COLUMN_TITLE_TITLE_3);
            }
            else
            {
                bindTitle = true;
                sb.append(_FINDER_COLUMN_TITLE_TITLE_2);
            }
            sb.append(_FINDER_COLUMN_TITLE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTitle)
                {
                    queryPos.add(title);
                }
                queryPos.add(companyId);
                List<TTStandardReply> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByTitle, finderArgs, list);
                    }
                }
                else
                {
                    TTStandardReply ttStandardReply = list.get(0);
                    result = ttStandardReply;
                    cacheResult(ttStandardReply);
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
            return (TTStandardReply) result;
        }
    }


    /**
     * Removes the tt standard reply where title = &#63; and companyId = &#63; from the
     * database.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the tt standard reply that was removed
     */
    @Override
    public TTStandardReply removeByTitle(String title, long companyId) throws NoSuchTTStandardReplyException
    {
        TTStandardReply ttStandardReply = findByTitle(title, companyId);
        return remove(ttStandardReply);
    }


    /**
     * Returns the number of tt standard replies where title = &#63; and companyId =
     * &#63;.
     *
     * @param title the title
     * @param companyId the company ID
     * @return the number of matching tt standard replies
     */
    @Override
    public int countByTitle(String title, long companyId)
    {
        title = Objects.toString(title, "");
        FinderPath finderPath = _finderPathCountByTitle;
        Object[] finderArgs = new Object[]{title, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TTSTANDARDREPLY_WHERE);
            boolean bindTitle = false;
            if (title.isEmpty())
            {
                sb.append(_FINDER_COLUMN_TITLE_TITLE_3);
            }
            else
            {
                bindTitle = true;
                sb.append(_FINDER_COLUMN_TITLE_TITLE_2);
            }
            sb.append(_FINDER_COLUMN_TITLE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTitle)
                {
                    queryPos.add(title);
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

    private static final String _FINDER_COLUMN_TITLE_TITLE_2 = "ttStandardReply.title = ? AND ";
    private static final String _FINDER_COLUMN_TITLE_TITLE_3 = "(ttStandardReply.title IS NULL OR ttStandardReply.title = '') AND ";
    private static final String _FINDER_COLUMN_TITLE_COMPANYID_2 = "ttStandardReply.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the tt standard replies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt standard replies
     */
    @Override
    public List<TTStandardReply> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt standard replies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @return the range of matching tt standard replies
     */
    @Override
    public List<TTStandardReply> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tt standard replies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt standard replies
     */
    @Override
    public List<TTStandardReply> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTStandardReply> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt standard replies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt standard replies
     */
    @Override
    public List<TTStandardReply> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTStandardReply> orderByComparator,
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
        List<TTStandardReply> list = null;
        if (useFinderCache)
        {
            list = (List<TTStandardReply>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TTStandardReply ttStandardReply : list)
                {
                    if (companyId != ttStandardReply.getCompanyId())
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
            sb.append(_SQL_SELECT_TTSTANDARDREPLY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TTStandardReplyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TTStandardReply>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt standard reply
     * @throws NoSuchTTStandardReplyException if a matching tt standard reply could not be
     *             found
     */
    @Override
    public TTStandardReply findByCompanyId_First(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
            throws NoSuchTTStandardReplyException
    {
        TTStandardReply ttStandardReply = fetchByCompanyId_First(companyId, orderByComparator);
        if (ttStandardReply != null)
        {
            return ttStandardReply;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTStandardReplyException(sb.toString());
    }


    /**
     * Returns the first tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    @Override
    public TTStandardReply fetchByCompanyId_First(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
    {
        List<TTStandardReply> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt standard reply
     * @throws NoSuchTTStandardReplyException if a matching tt standard reply could not be
     *             found
     */
    @Override
    public TTStandardReply findByCompanyId_Last(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
            throws NoSuchTTStandardReplyException
    {
        TTStandardReply ttStandardReply = fetchByCompanyId_Last(companyId, orderByComparator);
        if (ttStandardReply != null)
        {
            return ttStandardReply;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTStandardReplyException(sb.toString());
    }


    /**
     * Returns the last tt standard reply in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt standard reply, or <code>null</code> if a matching tt
     *         standard reply could not be found
     */
    @Override
    public TTStandardReply fetchByCompanyId_Last(long companyId, OrderByComparator<TTStandardReply> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TTStandardReply> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tt standard replies before and after the current tt standard reply in
     * the ordered set where companyId = &#63;.
     *
     * @param ttStandardReplyIndex the primary key of the current tt standard reply
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt standard reply
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    @Override
    public TTStandardReply[] findByCompanyId_PrevAndNext(long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTStandardReply> orderByComparator) throws NoSuchTTStandardReplyException
    {
        TTStandardReply ttStandardReply = findByPrimaryKey(ttStandardReplyIndex);
        Session session = null;
        try
        {
            session = openSession();
            TTStandardReply[] array = new TTStandardReplyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, ttStandardReply, companyId, orderByComparator, true);
            array[1] = ttStandardReply;
            array[2] = getByCompanyId_PrevAndNext(session, ttStandardReply, companyId, orderByComparator, false);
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


    protected TTStandardReply getByCompanyId_PrevAndNext(Session session, TTStandardReply ttStandardReply, long companyId,
            OrderByComparator<TTStandardReply> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TTSTANDARDREPLY_WHERE);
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
            sb.append(TTStandardReplyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ttStandardReply))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TTStandardReply> list = query.list();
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
     * Removes all the tt standard replies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TTStandardReply ttStandardReply : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ttStandardReply);
        }
    }


    /**
     * Returns the number of tt standard replies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt standard replies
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
            sb.append(_SQL_COUNT_TTSTANDARDREPLY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "ttStandardReply.companyId = ?";


    public TTStandardReplyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("forAffiliates", "ForAffiliates");
        setDBColumnNames(dbColumnNames);
        setModelClass(TTStandardReply.class);
        setModelImplClass(TTStandardReplyImpl.class);
        setModelPKClass(long.class);
        setTable(TTStandardReplyTable.INSTANCE);
    }


    /**
     * Caches the tt standard reply in the entity cache if it is enabled.
     *
     * @param ttStandardReply the tt standard reply
     */
    @Override
    public void cacheResult(TTStandardReply ttStandardReply)
    {
        dummyEntityCache.putResult(TTStandardReplyImpl.class, ttStandardReply.getPrimaryKey(), ttStandardReply);
        dummyFinderCache.putResult(_finderPathFetchByTitle, new Object[]{ttStandardReply.getTitle(), ttStandardReply.getCompanyId()},
                ttStandardReply);
    }


    /**
     * Caches the tt standard replies in the entity cache if it is enabled.
     *
     * @param ttStandardReplies the tt standard replies
     */
    @Override
    public void cacheResult(List<TTStandardReply> ttStandardReplies)
    {
        for (TTStandardReply ttStandardReply : ttStandardReplies)
        {
            if (dummyEntityCache.getResult(TTStandardReplyImpl.class, ttStandardReply.getPrimaryKey()) == null)
            {
                cacheResult(ttStandardReply);
            }
        }
    }


    /**
     * Clears the cache for all tt standard replies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TTStandardReplyImpl.class);
        dummyFinderCache.clearCache(TTStandardReplyImpl.class);
    }


    /**
     * Clears the cache for the tt standard reply.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TTStandardReply ttStandardReply)
    {
        dummyEntityCache.removeResult(TTStandardReplyImpl.class, ttStandardReply);
    }


    @Override
    public void clearCache(List<TTStandardReply> ttStandardReplies)
    {
        for (TTStandardReply ttStandardReply : ttStandardReplies)
        {
            dummyEntityCache.removeResult(TTStandardReplyImpl.class, ttStandardReply);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TTStandardReplyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TTStandardReplyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(TTStandardReplyModelImpl ttStandardReplyModelImpl)
    {
        Object[] args = new Object[]{ttStandardReplyModelImpl.getTitle(), ttStandardReplyModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByTitle, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByTitle, args, ttStandardReplyModelImpl);
    }


    /**
     * Creates a new tt standard reply with the primary key. Does not add the tt standard
     * reply to the database.
     *
     * @param ttStandardReplyIndex the primary key for the new tt standard reply
     * @return the new tt standard reply
     */
    @Override
    public TTStandardReply create(long ttStandardReplyIndex)
    {
        TTStandardReply ttStandardReply = new TTStandardReplyImpl();
        ttStandardReply.setNew(true);
        ttStandardReply.setPrimaryKey(ttStandardReplyIndex);
        ttStandardReply.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ttStandardReply;
    }


    /**
     * Removes the tt standard reply with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply that was removed
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    @Override
    public TTStandardReply remove(long ttStandardReplyIndex) throws NoSuchTTStandardReplyException
    {
        return remove((Serializable) ttStandardReplyIndex);
    }


    /**
     * Removes the tt standard reply with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the tt standard reply
     * @return the tt standard reply that was removed
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    @Override
    public TTStandardReply remove(Serializable primaryKey) throws NoSuchTTStandardReplyException
    {
        Session session = null;
        try
        {
            session = openSession();
            TTStandardReply ttStandardReply = (TTStandardReply) session.get(TTStandardReplyImpl.class, primaryKey);
            if (ttStandardReply == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTTStandardReplyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(ttStandardReply);
        }
        catch (NoSuchTTStandardReplyException noSuchEntityException)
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
    protected TTStandardReply removeImpl(TTStandardReply ttStandardReply)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(ttStandardReply))
            {
                ttStandardReply = (TTStandardReply) session.get(TTStandardReplyImpl.class, ttStandardReply.getPrimaryKeyObj());
            }
            if (ttStandardReply != null)
            {
                session.delete(ttStandardReply);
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
        if (ttStandardReply != null)
        {
            clearCache(ttStandardReply);
        }
        return ttStandardReply;
    }


    @Override
    public TTStandardReply updateImpl(TTStandardReply ttStandardReply)
    {
        boolean isNew = ttStandardReply.isNew();
        if (!(ttStandardReply instanceof TTStandardReplyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(ttStandardReply.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(ttStandardReply);
                throw new IllegalArgumentException("Implement ModelWrapper in ttStandardReply proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TTStandardReply implementation " + ttStandardReply.getClass());
        }
        TTStandardReplyModelImpl ttStandardReplyModelImpl = (TTStandardReplyModelImpl) ttStandardReply;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(ttStandardReply);
            }
            else
            {
                ttStandardReply = (TTStandardReply) session.merge(ttStandardReply);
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
        dummyEntityCache.putResult(TTStandardReplyImpl.class, ttStandardReplyModelImpl, false, true);
        cacheUniqueFindersCache(ttStandardReplyModelImpl);
        if (isNew)
        {
            ttStandardReply.setNew(false);
        }
        ttStandardReply.resetOriginalValues();
        return ttStandardReply;
    }


    /**
     * Returns the tt standard reply with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tt standard reply
     * @return the tt standard reply
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    @Override
    public TTStandardReply findByPrimaryKey(Serializable primaryKey) throws NoSuchTTStandardReplyException
    {
        TTStandardReply ttStandardReply = fetchByPrimaryKey(primaryKey);
        if (ttStandardReply == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTTStandardReplyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return ttStandardReply;
    }


    /**
     * Returns the tt standard reply with the primary key or throws a
     * <code>NoSuchTTStandardReplyException</code> if it could not be found.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply
     * @throws NoSuchTTStandardReplyException if a tt standard reply with the primary key
     *             could not be found
     */
    @Override
    public TTStandardReply findByPrimaryKey(long ttStandardReplyIndex) throws NoSuchTTStandardReplyException
    {
        return findByPrimaryKey((Serializable) ttStandardReplyIndex);
    }


    /**
     * Returns the tt standard reply with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ttStandardReplyIndex the primary key of the tt standard reply
     * @return the tt standard reply, or <code>null</code> if a tt standard reply with the
     *         primary key could not be found
     */
    @Override
    public TTStandardReply fetchByPrimaryKey(long ttStandardReplyIndex)
    {
        return fetchByPrimaryKey((Serializable) ttStandardReplyIndex);
    }


    /**
     * Returns all the tt standard replies.
     *
     * @return the tt standard replies
     */
    @Override
    public List<TTStandardReply> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt standard replies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @return the range of tt standard replies
     */
    @Override
    public List<TTStandardReply> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tt standard replies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tt standard replies
     */
    @Override
    public List<TTStandardReply> findAll(int start, int end, OrderByComparator<TTStandardReply> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt standard replies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTStandardReplyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt standard replies
     * @param end the upper bound of the range of tt standard replies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tt standard replies
     */
    @Override
    public List<TTStandardReply> findAll(int start, int end, OrderByComparator<TTStandardReply> orderByComparator, boolean useFinderCache)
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
        List<TTStandardReply> list = null;
        if (useFinderCache)
        {
            list = (List<TTStandardReply>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TTSTANDARDREPLY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TTSTANDARDREPLY;
                sql = sql.concat(TTStandardReplyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TTStandardReply>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tt standard replies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TTStandardReply ttStandardReply : findAll())
        {
            remove(ttStandardReply);
        }
    }


    /**
     * Returns the number of tt standard replies.
     *
     * @return the number of tt standard replies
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
                Query query = session.createQuery(_SQL_COUNT_TTSTANDARDREPLY);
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
        return "ttStandardReplyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TTSTANDARDREPLY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TTStandardReplyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tt standard reply persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TTStandardReplyModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByTitle = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByTitle", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"title", "companyId"}, true);
        _finderPathCountByTitle = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByTitle",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"title", "companyId"}, false);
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
        dummyEntityCache.removeCache(TTStandardReplyImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_TTSTANDARDREPLY = "SELECT ttStandardReply FROM TTStandardReply ttStandardReply";
    private static final String _SQL_SELECT_TTSTANDARDREPLY_WHERE = "SELECT ttStandardReply FROM TTStandardReply ttStandardReply WHERE ";
    private static final String _SQL_COUNT_TTSTANDARDREPLY = "SELECT COUNT(ttStandardReply) FROM TTStandardReply ttStandardReply";
    private static final String _SQL_COUNT_TTSTANDARDREPLY_WHERE = "SELECT COUNT(ttStandardReply) FROM TTStandardReply ttStandardReply WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "ttStandardReply.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TTStandardReply exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TTStandardReply exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TTStandardReplyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"forAffiliates"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TTStandardReplyModelArgumentsResolver implements ArgumentsResolver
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
            TTStandardReplyModelImpl ttStandardReplyModelImpl = (TTStandardReplyModelImpl) baseModel;
            long columnBitmask = ttStandardReplyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(ttStandardReplyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= ttStandardReplyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(ttStandardReplyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TTStandardReplyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TTStandardReplyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TTStandardReplyModelImpl ttStandardReplyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = ttStandardReplyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = ttStandardReplyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}