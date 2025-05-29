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
package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException;
import com.alepo.se.administrator.model.LogedInTableauClientIp;
import com.alepo.se.administrator.model.LogedInTableauClientIpTable;
import com.alepo.se.administrator.model.impl.LogedInTableauClientIpImpl;
import com.alepo.se.administrator.model.impl.LogedInTableauClientIpModelImpl;
import com.alepo.se.administrator.service.persistence.LogedInTableauClientIpPersistence;
import com.alepo.se.administrator.service.persistence.impl.constants.administratorPersistenceConstants;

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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the loged in tableau client ip service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {LogedInTableauClientIpPersistence.class, BasePersistence.class})
public class LogedInTableauClientIpPersistenceImpl extends BasePersistenceImpl<LogedInTableauClientIp> implements LogedInTableauClientIpPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>LogedInTableauClientIpUtil</code> to access the loged in tableau client ip
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = LogedInTableauClientIpImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByClientIp;
    private FinderPath _finderPathCountByClientIp;


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or throws a <code>NoSuchLogedInTableauClientIpException</code> if it could not be
     * found.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    @Override
    public LogedInTableauClientIp findByClientIp(String clientIp, long companyId) throws NoSuchLogedInTableauClientIpException
    {
        LogedInTableauClientIp logedInTableauClientIp = fetchByClientIp(clientIp, companyId);
        if (logedInTableauClientIp == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("clientIp=");
            sb.append(clientIp);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchLogedInTableauClientIpException(sb.toString());
        }
        return logedInTableauClientIp;
    }


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the matching loged in tableau client ip, or <code>null</code> if a matching
     *         loged in tableau client ip could not be found
     */
    @Override
    public LogedInTableauClientIp fetchByClientIp(String clientIp, long companyId)
    {
        return fetchByClientIp(clientIp, companyId, true);
    }


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching loged in tableau client ip, or <code>null</code> if a matching
     *         loged in tableau client ip could not be found
     */
    @Override
    public LogedInTableauClientIp fetchByClientIp(String clientIp, long companyId, boolean useFinderCache)
    {
        clientIp = Objects.toString(clientIp, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{clientIp, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByClientIp, finderArgs);
        }
        if (result instanceof LogedInTableauClientIp)
        {
            LogedInTableauClientIp logedInTableauClientIp = (LogedInTableauClientIp) result;
            if (!Objects.equals(clientIp, logedInTableauClientIp.getClientIp()) || (companyId != logedInTableauClientIp.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_LOGEDINTABLEAUCLIENTIP_WHERE);
            boolean bindClientIp = false;
            if (clientIp.isEmpty())
            {
                sb.append(_FINDER_COLUMN_CLIENTIP_CLIENTIP_3);
            }
            else
            {
                bindClientIp = true;
                sb.append(_FINDER_COLUMN_CLIENTIP_CLIENTIP_2);
            }
            sb.append(_FINDER_COLUMN_CLIENTIP_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindClientIp)
                {
                    queryPos.add(clientIp);
                }
                queryPos.add(companyId);
                List<LogedInTableauClientIp> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByClientIp, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{clientIp, companyId};
                            }
                            _log.warn("LogedInTableauClientIpPersistenceImpl.fetchByClientIp(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    LogedInTableauClientIp logedInTableauClientIp = list.get(0);
                    result = logedInTableauClientIp;
                    cacheResult(logedInTableauClientIp);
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
            return (LogedInTableauClientIp) result;
        }
    }


    /**
     * Removes the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * from the database.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the loged in tableau client ip that was removed
     */
    @Override
    public LogedInTableauClientIp removeByClientIp(String clientIp, long companyId) throws NoSuchLogedInTableauClientIpException
    {
        LogedInTableauClientIp logedInTableauClientIp = findByClientIp(clientIp, companyId);
        return remove(logedInTableauClientIp);
    }


    /**
     * Returns the number of loged in tableau client ips where clientIp = &#63; and
     * companyId = &#63;.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the number of matching loged in tableau client ips
     */
    @Override
    public int countByClientIp(String clientIp, long companyId)
    {
        clientIp = Objects.toString(clientIp, "");
        FinderPath finderPath = _finderPathCountByClientIp;
        Object[] finderArgs = new Object[]{clientIp, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_LOGEDINTABLEAUCLIENTIP_WHERE);
            boolean bindClientIp = false;
            if (clientIp.isEmpty())
            {
                sb.append(_FINDER_COLUMN_CLIENTIP_CLIENTIP_3);
            }
            else
            {
                bindClientIp = true;
                sb.append(_FINDER_COLUMN_CLIENTIP_CLIENTIP_2);
            }
            sb.append(_FINDER_COLUMN_CLIENTIP_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindClientIp)
                {
                    queryPos.add(clientIp);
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

    private static final String _FINDER_COLUMN_CLIENTIP_CLIENTIP_2 = "logedInTableauClientIp.clientIp = ? AND ";
    private static final String _FINDER_COLUMN_CLIENTIP_CLIENTIP_3 = "(logedInTableauClientIp.clientIp IS NULL OR logedInTableauClientIp.clientIp = '') AND ";
    private static final String _FINDER_COLUMN_CLIENTIP_COMPANYID_2 = "logedInTableauClientIp.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the loged in tableau client ips where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the loged in tableau client ips where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @return the range of matching loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips where companyId =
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
     * include the default ORDER BY logic from
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips where companyId =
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
     * include the default ORDER BY logic from
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<LogedInTableauClientIp> orderByComparator, boolean useFinderCache)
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
        List<LogedInTableauClientIp> list = null;
        if (useFinderCache)
        {
            list = (List<LogedInTableauClientIp>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (LogedInTableauClientIp logedInTableauClientIp : list)
                {
                    if (companyId != logedInTableauClientIp.getCompanyId())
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
            sb.append(_SQL_SELECT_LOGEDINTABLEAUCLIENTIP_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(LogedInTableauClientIpModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<LogedInTableauClientIp>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    @Override
    public LogedInTableauClientIp findByCompanyId_First(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
            throws NoSuchLogedInTableauClientIpException
    {
        LogedInTableauClientIp logedInTableauClientIp = fetchByCompanyId_First(companyId, orderByComparator);
        if (logedInTableauClientIp != null)
        {
            return logedInTableauClientIp;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLogedInTableauClientIpException(sb.toString());
    }


    /**
     * Returns the first loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching loged in tableau client ip, or <code>null</code> if a
     *         matching loged in tableau client ip could not be found
     */
    @Override
    public LogedInTableauClientIp fetchByCompanyId_First(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        List<LogedInTableauClientIp> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    @Override
    public LogedInTableauClientIp findByCompanyId_Last(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
            throws NoSuchLogedInTableauClientIpException
    {
        LogedInTableauClientIp logedInTableauClientIp = fetchByCompanyId_Last(companyId, orderByComparator);
        if (logedInTableauClientIp != null)
        {
            return logedInTableauClientIp;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLogedInTableauClientIpException(sb.toString());
    }


    /**
     * Returns the last loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching loged in tableau client ip, or <code>null</code> if a
     *         matching loged in tableau client ip could not be found
     */
    @Override
    public LogedInTableauClientIp fetchByCompanyId_Last(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<LogedInTableauClientIp> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the loged in tableau client ips before and after the current loged in
     * tableau client ip in the ordered set where companyId = &#63;.
     *
     * @param clientIp the primary key of the current loged in tableau client ip
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    @Override
    public LogedInTableauClientIp[] findByCompanyId_PrevAndNext(String clientIp, long companyId,
            OrderByComparator<LogedInTableauClientIp> orderByComparator) throws NoSuchLogedInTableauClientIpException
    {
        LogedInTableauClientIp logedInTableauClientIp = findByPrimaryKey(clientIp);
        Session session = null;
        try
        {
            session = openSession();
            LogedInTableauClientIp[] array = new LogedInTableauClientIpImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, logedInTableauClientIp, companyId, orderByComparator, true);
            array[1] = logedInTableauClientIp;
            array[2] = getByCompanyId_PrevAndNext(session, logedInTableauClientIp, companyId, orderByComparator, false);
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


    protected LogedInTableauClientIp getByCompanyId_PrevAndNext(Session session, LogedInTableauClientIp logedInTableauClientIp, long companyId,
            OrderByComparator<LogedInTableauClientIp> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_LOGEDINTABLEAUCLIENTIP_WHERE);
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
            sb.append(LogedInTableauClientIpModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(logedInTableauClientIp))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<LogedInTableauClientIp> list = query.list();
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
     * Removes all the loged in tableau client ips where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (LogedInTableauClientIp logedInTableauClientIp : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(logedInTableauClientIp);
        }
    }


    /**
     * Returns the number of loged in tableau client ips where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching loged in tableau client ips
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
            sb.append(_SQL_COUNT_LOGEDINTABLEAUCLIENTIP_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "logedInTableauClientIp.companyId = ?";


    public LogedInTableauClientIpPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("clientIp", "ClientIp");
        dbColumnNames.put("tableauTicket", "TableauTicket");
        dbColumnNames.put("accessCount", "AccessCount");
        setDBColumnNames(dbColumnNames);
        setModelClass(LogedInTableauClientIp.class);
        setModelImplClass(LogedInTableauClientIpImpl.class);
        setModelPKClass(String.class);
        setTable(LogedInTableauClientIpTable.INSTANCE);
    }


    /**
     * Caches the loged in tableau client ip in the entity cache if it is enabled.
     *
     * @param logedInTableauClientIp the loged in tableau client ip
     */
    @Override
    public void cacheResult(LogedInTableauClientIp logedInTableauClientIp)
    {
        dummyEntityCache.putResult(LogedInTableauClientIpImpl.class, logedInTableauClientIp.getPrimaryKey(), logedInTableauClientIp);
        dummyFinderCache.putResult(_finderPathFetchByClientIp,
                new Object[]{logedInTableauClientIp.getClientIp(), logedInTableauClientIp.getCompanyId()}, logedInTableauClientIp);
    }


    /**
     * Caches the loged in tableau client ips in the entity cache if it is enabled.
     *
     * @param logedInTableauClientIps the loged in tableau client ips
     */
    @Override
    public void cacheResult(List<LogedInTableauClientIp> logedInTableauClientIps)
    {
        for (LogedInTableauClientIp logedInTableauClientIp : logedInTableauClientIps)
        {
            if (dummyEntityCache.getResult(LogedInTableauClientIpImpl.class, logedInTableauClientIp.getPrimaryKey()) == null)
            {
                cacheResult(logedInTableauClientIp);
            }
        }
    }


    /**
     * Clears the cache for all loged in tableau client ips.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(LogedInTableauClientIpImpl.class);
        dummyFinderCache.clearCache(LogedInTableauClientIpImpl.class);
    }


    /**
     * Clears the cache for the loged in tableau client ip.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(LogedInTableauClientIp logedInTableauClientIp)
    {
        dummyEntityCache.removeResult(LogedInTableauClientIpImpl.class, logedInTableauClientIp);
    }


    @Override
    public void clearCache(List<LogedInTableauClientIp> logedInTableauClientIps)
    {
        for (LogedInTableauClientIp logedInTableauClientIp : logedInTableauClientIps)
        {
            dummyEntityCache.removeResult(LogedInTableauClientIpImpl.class, logedInTableauClientIp);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(LogedInTableauClientIpImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(LogedInTableauClientIpImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(LogedInTableauClientIpModelImpl logedInTableauClientIpModelImpl)
    {
        Object[] args = new Object[]{logedInTableauClientIpModelImpl.getClientIp(), logedInTableauClientIpModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByClientIp, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByClientIp, args, logedInTableauClientIpModelImpl);
    }


    /**
     * Creates a new loged in tableau client ip with the primary key. Does not add the
     * loged in tableau client ip to the database.
     *
     * @param clientIp the primary key for the new loged in tableau client ip
     * @return the new loged in tableau client ip
     */
    @Override
    public LogedInTableauClientIp create(String clientIp)
    {
        LogedInTableauClientIp logedInTableauClientIp = new LogedInTableauClientIpImpl();
        logedInTableauClientIp.setNew(true);
        logedInTableauClientIp.setPrimaryKey(clientIp);
        logedInTableauClientIp.setCompanyId(CompanyThreadLocal.getCompanyId());
        return logedInTableauClientIp;
    }


    /**
     * Removes the loged in tableau client ip with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip that was removed
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    @Override
    public LogedInTableauClientIp remove(String clientIp) throws NoSuchLogedInTableauClientIpException
    {
        return remove((Serializable) clientIp);
    }


    /**
     * Removes the loged in tableau client ip with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip that was removed
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    @Override
    public LogedInTableauClientIp remove(Serializable primaryKey) throws NoSuchLogedInTableauClientIpException
    {
        Session session = null;
        try
        {
            session = openSession();
            LogedInTableauClientIp logedInTableauClientIp = (LogedInTableauClientIp) session.get(LogedInTableauClientIpImpl.class, primaryKey);
            if (logedInTableauClientIp == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchLogedInTableauClientIpException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(logedInTableauClientIp);
        }
        catch (NoSuchLogedInTableauClientIpException noSuchEntityException)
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
    protected LogedInTableauClientIp removeImpl(LogedInTableauClientIp logedInTableauClientIp)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(logedInTableauClientIp))
            {
                logedInTableauClientIp = (LogedInTableauClientIp) session.get(LogedInTableauClientIpImpl.class,
                        logedInTableauClientIp.getPrimaryKeyObj());
            }
            if (logedInTableauClientIp != null)
            {
                session.delete(logedInTableauClientIp);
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
        if (logedInTableauClientIp != null)
        {
            clearCache(logedInTableauClientIp);
        }
        return logedInTableauClientIp;
    }


    @Override
    public LogedInTableauClientIp updateImpl(LogedInTableauClientIp logedInTableauClientIp)
    {
        boolean isNew = logedInTableauClientIp.isNew();
        if (!(logedInTableauClientIp instanceof LogedInTableauClientIpModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(logedInTableauClientIp.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(logedInTableauClientIp);
                throw new IllegalArgumentException("Implement ModelWrapper in logedInTableauClientIp proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom LogedInTableauClientIp implementation " + logedInTableauClientIp.getClass());
        }
        LogedInTableauClientIpModelImpl logedInTableauClientIpModelImpl = (LogedInTableauClientIpModelImpl) logedInTableauClientIp;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(logedInTableauClientIp);
            }
            else
            {
                logedInTableauClientIp = (LogedInTableauClientIp) session.merge(logedInTableauClientIp);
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
        dummyEntityCache.putResult(LogedInTableauClientIpImpl.class, logedInTableauClientIpModelImpl, false, true);
        cacheUniqueFindersCache(logedInTableauClientIpModelImpl);
        if (isNew)
        {
            logedInTableauClientIp.setNew(false);
        }
        logedInTableauClientIp.resetOriginalValues();
        return logedInTableauClientIp;
    }


    /**
     * Returns the loged in tableau client ip with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    @Override
    public LogedInTableauClientIp findByPrimaryKey(Serializable primaryKey) throws NoSuchLogedInTableauClientIpException
    {
        LogedInTableauClientIp logedInTableauClientIp = fetchByPrimaryKey(primaryKey);
        if (logedInTableauClientIp == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchLogedInTableauClientIpException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return logedInTableauClientIp;
    }


    /**
     * Returns the loged in tableau client ip with the primary key or throws a
     * <code>NoSuchLogedInTableauClientIpException</code> if it could not be found.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    @Override
    public LogedInTableauClientIp findByPrimaryKey(String clientIp) throws NoSuchLogedInTableauClientIpException
    {
        return findByPrimaryKey((Serializable) clientIp);
    }


    /**
     * Returns the loged in tableau client ip with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip, or <code>null</code> if a loged in tableau
     *         client ip with the primary key could not be found
     */
    @Override
    public LogedInTableauClientIp fetchByPrimaryKey(String clientIp)
    {
        return fetchByPrimaryKey((Serializable) clientIp);
    }


    /**
     * Returns all the loged in tableau client ips.
     *
     * @return the loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the loged in tableau client ips.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @return the range of loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findAll(int start, int end, OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of loged in tableau client ips
     */
    @Override
    public List<LogedInTableauClientIp> findAll(int start, int end, OrderByComparator<LogedInTableauClientIp> orderByComparator,
            boolean useFinderCache)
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
        List<LogedInTableauClientIp> list = null;
        if (useFinderCache)
        {
            list = (List<LogedInTableauClientIp>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_LOGEDINTABLEAUCLIENTIP);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_LOGEDINTABLEAUCLIENTIP;
                sql = sql.concat(LogedInTableauClientIpModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<LogedInTableauClientIp>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the loged in tableau client ips from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (LogedInTableauClientIp logedInTableauClientIp : findAll())
        {
            remove(logedInTableauClientIp);
        }
    }


    /**
     * Returns the number of loged in tableau client ips.
     *
     * @return the number of loged in tableau client ips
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
                Query query = session.createQuery(_SQL_COUNT_LOGEDINTABLEAUCLIENTIP);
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
        return "ClientIp";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_LOGEDINTABLEAUCLIENTIP;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return LogedInTableauClientIpModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the loged in tableau client ip persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new LogedInTableauClientIpModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByClientIp = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByClientIp",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"ClientIp", "companyId"}, true);
        _finderPathCountByClientIp = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByClientIp",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"ClientIp", "companyId"}, false);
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
        dummyEntityCache.removeCache(LogedInTableauClientIpImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = administratorPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_LOGEDINTABLEAUCLIENTIP = "SELECT logedInTableauClientIp FROM LogedInTableauClientIp logedInTableauClientIp";
    private static final String _SQL_SELECT_LOGEDINTABLEAUCLIENTIP_WHERE = "SELECT logedInTableauClientIp FROM LogedInTableauClientIp logedInTableauClientIp WHERE ";
    private static final String _SQL_COUNT_LOGEDINTABLEAUCLIENTIP = "SELECT COUNT(logedInTableauClientIp) FROM LogedInTableauClientIp logedInTableauClientIp";
    private static final String _SQL_COUNT_LOGEDINTABLEAUCLIENTIP_WHERE = "SELECT COUNT(logedInTableauClientIp) FROM LogedInTableauClientIp logedInTableauClientIp WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "logedInTableauClientIp.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No LogedInTableauClientIp exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No LogedInTableauClientIp exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(LogedInTableauClientIpPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"clientIp", "tableauTicket", "accessCount"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class LogedInTableauClientIpModelArgumentsResolver implements ArgumentsResolver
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
            LogedInTableauClientIpModelImpl logedInTableauClientIpModelImpl = (LogedInTableauClientIpModelImpl) baseModel;
            long columnBitmask = logedInTableauClientIpModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(logedInTableauClientIpModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= logedInTableauClientIpModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(logedInTableauClientIpModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return LogedInTableauClientIpImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return LogedInTableauClientIpTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(LogedInTableauClientIpModelImpl logedInTableauClientIpModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = logedInTableauClientIpModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = logedInTableauClientIpModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}