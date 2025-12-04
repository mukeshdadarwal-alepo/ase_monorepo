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

import com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException;
import com.alepo.se.crm.tt.model.TTReplyDept;
import com.alepo.se.crm.tt.model.TTReplyDeptTable;
import com.alepo.se.crm.tt.model.impl.TTReplyDeptImpl;
import com.alepo.se.crm.tt.model.impl.TTReplyDeptModelImpl;
import com.alepo.se.crm.tt.service.persistence.TTReplyDeptPersistence;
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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.List;
import java.util.Map;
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
 * The persistence implementation for the tt reply dept service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TTReplyDeptPersistence.class, BasePersistence.class})
public class TTReplyDeptPersistenceImpl extends BasePersistenceImpl<TTReplyDept> implements TTReplyDeptPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TTReplyDeptUtil</code> to access the tt reply dept persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TTReplyDeptImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByttStandardReplyIndex;
    private FinderPath _finderPathWithoutPaginationFindByttStandardReplyIndex;
    private FinderPath _finderPathCountByttStandardReplyIndex;


    /**
     * Returns all the tt reply depts where ttStandardReplyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @return the matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId)
    {
        return findByttStandardReplyIndex(ttStandardReplyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt reply depts where ttStandardReplyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end)
    {
        return findByttStandardReplyIndex(ttStandardReplyIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tt reply depts where ttStandardReplyIndex =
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end,
            OrderByComparator<TTReplyDept> orderByComparator)
    {
        return findByttStandardReplyIndex(ttStandardReplyIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt reply depts where ttStandardReplyIndex =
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end,
            OrderByComparator<TTReplyDept> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByttStandardReplyIndex;
                finderArgs = new Object[]{ttStandardReplyIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByttStandardReplyIndex;
            finderArgs = new Object[]{ttStandardReplyIndex, companyId, start, end, orderByComparator};
        }
        List<TTReplyDept> list = null;
        if (useFinderCache)
        {
            list = (List<TTReplyDept>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TTReplyDept ttReplyDept : list)
                {
                    if ((ttStandardReplyIndex != ttReplyDept.getTtStandardReplyIndex()) || (companyId != ttReplyDept.getCompanyId()))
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
            sb.append(_SQL_SELECT_TTREPLYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_TTSTANDARDREPLYINDEX_TTSTANDARDREPLYINDEX_2);
            sb.append(_FINDER_COLUMN_TTSTANDARDREPLYINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TTReplyDeptModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ttStandardReplyIndex);
                queryPos.add(companyId);
                list = (List<TTReplyDept>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    @Override
    public TTReplyDept findByttStandardReplyIndex_First(long ttStandardReplyIndex, long companyId, OrderByComparator<TTReplyDept> orderByComparator)
            throws NoSuchTTReplyDeptException
    {
        TTReplyDept ttReplyDept = fetchByttStandardReplyIndex_First(ttStandardReplyIndex, companyId, orderByComparator);
        if (ttReplyDept != null)
        {
            return ttReplyDept;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttStandardReplyIndex=");
        sb.append(ttStandardReplyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTReplyDeptException(sb.toString());
    }


    /**
     * Returns the first tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    @Override
    public TTReplyDept fetchByttStandardReplyIndex_First(long ttStandardReplyIndex, long companyId, OrderByComparator<TTReplyDept> orderByComparator)
    {
        List<TTReplyDept> list = findByttStandardReplyIndex(ttStandardReplyIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    @Override
    public TTReplyDept findByttStandardReplyIndex_Last(long ttStandardReplyIndex, long companyId, OrderByComparator<TTReplyDept> orderByComparator)
            throws NoSuchTTReplyDeptException
    {
        TTReplyDept ttReplyDept = fetchByttStandardReplyIndex_Last(ttStandardReplyIndex, companyId, orderByComparator);
        if (ttReplyDept != null)
        {
            return ttReplyDept;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttStandardReplyIndex=");
        sb.append(ttStandardReplyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTReplyDeptException(sb.toString());
    }


    /**
     * Returns the last tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    @Override
    public TTReplyDept fetchByttStandardReplyIndex_Last(long ttStandardReplyIndex, long companyId, OrderByComparator<TTReplyDept> orderByComparator)
    {
        int count = countByttStandardReplyIndex(ttStandardReplyIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TTReplyDept> list = findByttStandardReplyIndex(ttStandardReplyIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tt reply depts before and after the current tt reply dept in the
     * ordered set where ttStandardReplyIndex = &#63; and companyId = &#63;.
     *
     * @param ttReplyDeptIndex the primary key of the current tt reply dept
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    @Override
    public TTReplyDept[] findByttStandardReplyIndex_PrevAndNext(long ttReplyDeptIndex, long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator) throws NoSuchTTReplyDeptException
    {
        TTReplyDept ttReplyDept = findByPrimaryKey(ttReplyDeptIndex);
        Session session = null;
        try
        {
            session = openSession();
            TTReplyDept[] array = new TTReplyDeptImpl[3];
            array[0] = getByttStandardReplyIndex_PrevAndNext(session, ttReplyDept, ttStandardReplyIndex, companyId, orderByComparator, true);
            array[1] = ttReplyDept;
            array[2] = getByttStandardReplyIndex_PrevAndNext(session, ttReplyDept, ttStandardReplyIndex, companyId, orderByComparator, false);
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


    protected TTReplyDept getByttStandardReplyIndex_PrevAndNext(Session session, TTReplyDept ttReplyDept, long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TTREPLYDEPT_WHERE);
        sb.append(_FINDER_COLUMN_TTSTANDARDREPLYINDEX_TTSTANDARDREPLYINDEX_2);
        sb.append(_FINDER_COLUMN_TTSTANDARDREPLYINDEX_COMPANYID_2);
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
            sb.append(TTReplyDeptModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(ttStandardReplyIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ttReplyDept))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TTReplyDept> list = query.list();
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
     * Removes all the tt reply depts where ttStandardReplyIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     */
    @Override
    public void removeByttStandardReplyIndex(long ttStandardReplyIndex, long companyId)
    {
        for (TTReplyDept ttReplyDept : findByttStandardReplyIndex(ttStandardReplyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ttReplyDept);
        }
    }


    /**
     * Returns the number of tt reply depts where ttStandardReplyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @return the number of matching tt reply depts
     */
    @Override
    public int countByttStandardReplyIndex(long ttStandardReplyIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByttStandardReplyIndex;
        Object[] finderArgs = new Object[]{ttStandardReplyIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TTREPLYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_TTSTANDARDREPLYINDEX_TTSTANDARDREPLYINDEX_2);
            sb.append(_FINDER_COLUMN_TTSTANDARDREPLYINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ttStandardReplyIndex);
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

    private static final String _FINDER_COLUMN_TTSTANDARDREPLYINDEX_TTSTANDARDREPLYINDEX_2 = "ttReplyDept.ttStandardReplyIndex = ? AND ";
    private static final String _FINDER_COLUMN_TTSTANDARDREPLYINDEX_COMPANYID_2 = "ttReplyDept.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the tt reply depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTReplyDept> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt reply depts
     */
    @Override
    public List<TTReplyDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTReplyDept> orderByComparator,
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
        List<TTReplyDept> list = null;
        if (useFinderCache)
        {
            list = (List<TTReplyDept>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TTReplyDept ttReplyDept : list)
                {
                    if (companyId != ttReplyDept.getCompanyId())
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
            sb.append(_SQL_SELECT_TTREPLYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TTReplyDeptModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TTReplyDept>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    @Override
    public TTReplyDept findByCompanyId_First(long companyId, OrderByComparator<TTReplyDept> orderByComparator) throws NoSuchTTReplyDeptException
    {
        TTReplyDept ttReplyDept = fetchByCompanyId_First(companyId, orderByComparator);
        if (ttReplyDept != null)
        {
            return ttReplyDept;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTReplyDeptException(sb.toString());
    }


    /**
     * Returns the first tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    @Override
    public TTReplyDept fetchByCompanyId_First(long companyId, OrderByComparator<TTReplyDept> orderByComparator)
    {
        List<TTReplyDept> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    @Override
    public TTReplyDept findByCompanyId_Last(long companyId, OrderByComparator<TTReplyDept> orderByComparator) throws NoSuchTTReplyDeptException
    {
        TTReplyDept ttReplyDept = fetchByCompanyId_Last(companyId, orderByComparator);
        if (ttReplyDept != null)
        {
            return ttReplyDept;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTReplyDeptException(sb.toString());
    }


    /**
     * Returns the last tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    @Override
    public TTReplyDept fetchByCompanyId_Last(long companyId, OrderByComparator<TTReplyDept> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TTReplyDept> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tt reply depts before and after the current tt reply dept in the
     * ordered set where companyId = &#63;.
     *
     * @param ttReplyDeptIndex the primary key of the current tt reply dept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    @Override
    public TTReplyDept[] findByCompanyId_PrevAndNext(long ttReplyDeptIndex, long companyId, OrderByComparator<TTReplyDept> orderByComparator)
            throws NoSuchTTReplyDeptException
    {
        TTReplyDept ttReplyDept = findByPrimaryKey(ttReplyDeptIndex);
        Session session = null;
        try
        {
            session = openSession();
            TTReplyDept[] array = new TTReplyDeptImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, ttReplyDept, companyId, orderByComparator, true);
            array[1] = ttReplyDept;
            array[2] = getByCompanyId_PrevAndNext(session, ttReplyDept, companyId, orderByComparator, false);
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


    protected TTReplyDept getByCompanyId_PrevAndNext(Session session, TTReplyDept ttReplyDept, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TTREPLYDEPT_WHERE);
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
            sb.append(TTReplyDeptModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ttReplyDept))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TTReplyDept> list = query.list();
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
     * Removes all the tt reply depts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TTReplyDept ttReplyDept : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ttReplyDept);
        }
    }


    /**
     * Returns the number of tt reply depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt reply depts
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
            sb.append(_SQL_COUNT_TTREPLYDEPT_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "ttReplyDept.companyId = ?";


    public TTReplyDeptPersistenceImpl()
    {
        setModelClass(TTReplyDept.class);
        setModelImplClass(TTReplyDeptImpl.class);
        setModelPKClass(long.class);
        setTable(TTReplyDeptTable.INSTANCE);
    }


    /**
     * Caches the tt reply dept in the entity cache if it is enabled.
     *
     * @param ttReplyDept the tt reply dept
     */
    @Override
    public void cacheResult(TTReplyDept ttReplyDept)
    {
        dummyEntityCache.putResult(TTReplyDeptImpl.class, ttReplyDept.getPrimaryKey(), ttReplyDept);
    }


    /**
     * Caches the tt reply depts in the entity cache if it is enabled.
     *
     * @param ttReplyDepts the tt reply depts
     */
    @Override
    public void cacheResult(List<TTReplyDept> ttReplyDepts)
    {
        for (TTReplyDept ttReplyDept : ttReplyDepts)
        {
            if (dummyEntityCache.getResult(TTReplyDeptImpl.class, ttReplyDept.getPrimaryKey()) == null)
            {
                cacheResult(ttReplyDept);
            }
        }
    }


    /**
     * Clears the cache for all tt reply depts.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TTReplyDeptImpl.class);
        dummyFinderCache.clearCache(TTReplyDeptImpl.class);
    }


    /**
     * Clears the cache for the tt reply dept.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TTReplyDept ttReplyDept)
    {
        dummyEntityCache.removeResult(TTReplyDeptImpl.class, ttReplyDept);
    }


    @Override
    public void clearCache(List<TTReplyDept> ttReplyDepts)
    {
        for (TTReplyDept ttReplyDept : ttReplyDepts)
        {
            dummyEntityCache.removeResult(TTReplyDeptImpl.class, ttReplyDept);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TTReplyDeptImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TTReplyDeptImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new tt reply dept with the primary key. Does not add the tt reply dept to
     * the database.
     *
     * @param ttReplyDeptIndex the primary key for the new tt reply dept
     * @return the new tt reply dept
     */
    @Override
    public TTReplyDept create(long ttReplyDeptIndex)
    {
        TTReplyDept ttReplyDept = new TTReplyDeptImpl();
        ttReplyDept.setNew(true);
        ttReplyDept.setPrimaryKey(ttReplyDeptIndex);
        ttReplyDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ttReplyDept;
    }


    /**
     * Removes the tt reply dept with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept that was removed
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    @Override
    public TTReplyDept remove(long ttReplyDeptIndex) throws NoSuchTTReplyDeptException
    {
        return remove((Serializable) ttReplyDeptIndex);
    }


    /**
     * Removes the tt reply dept with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the tt reply dept
     * @return the tt reply dept that was removed
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    @Override
    public TTReplyDept remove(Serializable primaryKey) throws NoSuchTTReplyDeptException
    {
        Session session = null;
        try
        {
            session = openSession();
            TTReplyDept ttReplyDept = (TTReplyDept) session.get(TTReplyDeptImpl.class, primaryKey);
            if (ttReplyDept == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTTReplyDeptException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(ttReplyDept);
        }
        catch (NoSuchTTReplyDeptException noSuchEntityException)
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
    protected TTReplyDept removeImpl(TTReplyDept ttReplyDept)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(ttReplyDept))
            {
                ttReplyDept = (TTReplyDept) session.get(TTReplyDeptImpl.class, ttReplyDept.getPrimaryKeyObj());
            }
            if (ttReplyDept != null)
            {
                session.delete(ttReplyDept);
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
        if (ttReplyDept != null)
        {
            clearCache(ttReplyDept);
        }
        return ttReplyDept;
    }


    @Override
    public TTReplyDept updateImpl(TTReplyDept ttReplyDept)
    {
        boolean isNew = ttReplyDept.isNew();
        if (!(ttReplyDept instanceof TTReplyDeptModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(ttReplyDept.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(ttReplyDept);
                throw new IllegalArgumentException("Implement ModelWrapper in ttReplyDept proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TTReplyDept implementation " + ttReplyDept.getClass());
        }
        TTReplyDeptModelImpl ttReplyDeptModelImpl = (TTReplyDeptModelImpl) ttReplyDept;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(ttReplyDept);
            }
            else
            {
                ttReplyDept = (TTReplyDept) session.merge(ttReplyDept);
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
        dummyEntityCache.putResult(TTReplyDeptImpl.class, ttReplyDeptModelImpl, false, true);
        if (isNew)
        {
            ttReplyDept.setNew(false);
        }
        ttReplyDept.resetOriginalValues();
        return ttReplyDept;
    }


    /**
     * Returns the tt reply dept with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tt reply dept
     * @return the tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    @Override
    public TTReplyDept findByPrimaryKey(Serializable primaryKey) throws NoSuchTTReplyDeptException
    {
        TTReplyDept ttReplyDept = fetchByPrimaryKey(primaryKey);
        if (ttReplyDept == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTTReplyDeptException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return ttReplyDept;
    }


    /**
     * Returns the tt reply dept with the primary key or throws a
     * <code>NoSuchTTReplyDeptException</code> if it could not be found.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    @Override
    public TTReplyDept findByPrimaryKey(long ttReplyDeptIndex) throws NoSuchTTReplyDeptException
    {
        return findByPrimaryKey((Serializable) ttReplyDeptIndex);
    }


    /**
     * Returns the tt reply dept with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept, or <code>null</code> if a tt reply dept with the primary
     *         key could not be found
     */
    @Override
    public TTReplyDept fetchByPrimaryKey(long ttReplyDeptIndex)
    {
        return fetchByPrimaryKey((Serializable) ttReplyDeptIndex);
    }


    /**
     * Returns all the tt reply depts.
     *
     * @return the tt reply depts
     */
    @Override
    public List<TTReplyDept> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of tt reply depts
     */
    @Override
    public List<TTReplyDept> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tt reply depts
     */
    @Override
    public List<TTReplyDept> findAll(int start, int end, OrderByComparator<TTReplyDept> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tt reply depts
     */
    @Override
    public List<TTReplyDept> findAll(int start, int end, OrderByComparator<TTReplyDept> orderByComparator, boolean useFinderCache)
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
        List<TTReplyDept> list = null;
        if (useFinderCache)
        {
            list = (List<TTReplyDept>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TTREPLYDEPT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TTREPLYDEPT;
                sql = sql.concat(TTReplyDeptModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TTReplyDept>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tt reply depts from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TTReplyDept ttReplyDept : findAll())
        {
            remove(ttReplyDept);
        }
    }


    /**
     * Returns the number of tt reply depts.
     *
     * @return the number of tt reply depts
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
                Query query = session.createQuery(_SQL_COUNT_TTREPLYDEPT);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "ttReplyDeptIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TTREPLYDEPT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TTReplyDeptModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tt reply dept persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TTReplyDeptModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByttStandardReplyIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByttStandardReplyIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ttStandardReplyIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByttStandardReplyIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByttStandardReplyIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"ttStandardReplyIndex", "companyId"}, true);
        _finderPathCountByttStandardReplyIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByttStandardReplyIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ttStandardReplyIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(TTReplyDeptImpl.class.getName());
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
    private static final String _SQL_SELECT_TTREPLYDEPT = "SELECT ttReplyDept FROM TTReplyDept ttReplyDept";
    private static final String _SQL_SELECT_TTREPLYDEPT_WHERE = "SELECT ttReplyDept FROM TTReplyDept ttReplyDept WHERE ";
    private static final String _SQL_COUNT_TTREPLYDEPT = "SELECT COUNT(ttReplyDept) FROM TTReplyDept ttReplyDept";
    private static final String _SQL_COUNT_TTREPLYDEPT_WHERE = "SELECT COUNT(ttReplyDept) FROM TTReplyDept ttReplyDept WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "ttReplyDept.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TTReplyDept exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TTReplyDept exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TTReplyDeptPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TTReplyDeptModelArgumentsResolver implements ArgumentsResolver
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
            TTReplyDeptModelImpl ttReplyDeptModelImpl = (TTReplyDeptModelImpl) baseModel;
            long columnBitmask = ttReplyDeptModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(ttReplyDeptModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= ttReplyDeptModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(ttReplyDeptModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TTReplyDeptImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TTReplyDeptTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TTReplyDeptModelImpl ttReplyDeptModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = ttReplyDeptModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = ttReplyDeptModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}