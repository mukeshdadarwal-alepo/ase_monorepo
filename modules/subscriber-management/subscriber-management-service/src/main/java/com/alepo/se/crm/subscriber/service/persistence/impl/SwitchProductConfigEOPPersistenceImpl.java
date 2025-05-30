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

import com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPTable;
import com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPImpl;
import com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SwitchProductConfigEOPPersistence;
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

import java.sql.Timestamp;

import java.util.Date;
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
 * The persistence implementation for the switch product config eop service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SwitchProductConfigEOPPersistence.class, BasePersistence.class})
public class SwitchProductConfigEOPPersistenceImpl extends BasePersistenceImpl<SwitchProductConfigEOP> implements SwitchProductConfigEOPPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SwitchProductConfigEOPUtil</code> to access the switch product config eop
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SwitchProductConfigEOPImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByUserIndex;
    private FinderPath _finderPathWithoutPaginationFindByUserIndex;
    private FinderPath _finderPathCountByUserIndex;


    /**
     * Returns all the switch product config eops where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId)
    {
        return findByUserIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eops where userIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end)
    {
        return findByUserIndex(userIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return findByUserIndex(userIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserIndex;
                finderArgs = new Object[]{userIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserIndex;
            finderArgs = new Object[]{userIndex, companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOP> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOP>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOP switchProductConfigEOP : list)
                {
                    if ((userIndex != switchProductConfigEOP.getUserIndex()) || (companyId != switchProductConfigEOP.getCompanyId()))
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOP>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByUserIndex_First(long userIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByUserIndex_First(userIndex, companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByUserIndex_First(long userIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        List<SwitchProductConfigEOP> list = findByUserIndex(userIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByUserIndex_Last(long userIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByUserIndex_Last(userIndex, companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByUserIndex_Last(long userIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        int count = countByUserIndex(userIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOP> list = findByUserIndex(userIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where userIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP[] findByUserIndex_PrevAndNext(long planChangeRequestIndex, long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = findByPrimaryKey(planChangeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOP[] array = new SwitchProductConfigEOPImpl[3];
            array[0] = getByUserIndex_PrevAndNext(session, switchProductConfigEOP, userIndex, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOP;
            array[2] = getByUserIndex_PrevAndNext(session, switchProductConfigEOP, userIndex, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOP getByUserIndex_PrevAndNext(Session session, SwitchProductConfigEOP switchProductConfigEOP, long userIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
        sb.append(_FINDER_COLUMN_USERINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_USERINDEX_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOP))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOP> list = query.list();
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
     * Removes all the switch product config eops where userIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    @Override
    public void removeByUserIndex(long userIndex, long companyId)
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : findByUserIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOP);
        }
    }


    /**
     * Returns the number of switch product config eops where userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    @Override
    public int countByUserIndex(long userIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByUserIndex;
        Object[] finderArgs = new Object[]{userIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOP_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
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

    private static final String _FINDER_COLUMN_USERINDEX_USERINDEX_2 = "switchProductConfigEOP.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEX_COMPANYID_2 = "switchProductConfigEOP.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByEffectiveDate;
    private FinderPath _finderPathWithoutPaginationFindByEffectiveDate;
    private FinderPath _finderPathCountByEffectiveDate;


    /**
     * Returns all the switch product config eops where effectiveDate = &#63; and
     * companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId)
    {
        return findByEffectiveDate(effectiveDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eops where effectiveDate = &#63;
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end)
    {
        return findByEffectiveDate(effectiveDate, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eops where effectiveDate
     * = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return findByEffectiveDate(effectiveDate, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eops where effectiveDate
     * = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByEffectiveDate;
                finderArgs = new Object[]{_getTime(effectiveDate), companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByEffectiveDate;
            finderArgs = new Object[]{_getTime(effectiveDate), companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOP> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOP>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOP switchProductConfigEOP : list)
                {
                    if (!Objects.equals(effectiveDate, switchProductConfigEOP.getEffectiveDate())
                            || (companyId != switchProductConfigEOP.getCompanyId()))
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
            boolean bindEffectiveDate = false;
            if (effectiveDate == null)
            {
                sb.append(_FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_1);
            }
            else
            {
                bindEffectiveDate = true;
                sb.append(_FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_2);
            }
            sb.append(_FINDER_COLUMN_EFFECTIVEDATE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEffectiveDate)
                {
                    queryPos.add(new Timestamp(effectiveDate.getTime()));
                }
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOP>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop in the ordered set where effectiveDate
     * = &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByEffectiveDate_First(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByEffectiveDate_First(effectiveDate, companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("effectiveDate=");
        sb.append(effectiveDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the first switch product config eop in the ordered set where effectiveDate
     * = &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByEffectiveDate_First(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        List<SwitchProductConfigEOP> list = findByEffectiveDate(effectiveDate, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop in the ordered set where effectiveDate =
     * &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByEffectiveDate_Last(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByEffectiveDate_Last(effectiveDate, companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("effectiveDate=");
        sb.append(effectiveDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the last switch product config eop in the ordered set where effectiveDate =
     * &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByEffectiveDate_Last(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        int count = countByEffectiveDate(effectiveDate, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOP> list = findByEffectiveDate(effectiveDate, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where effectiveDate = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP[] findByEffectiveDate_PrevAndNext(long planChangeRequestIndex, Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = findByPrimaryKey(planChangeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOP[] array = new SwitchProductConfigEOPImpl[3];
            array[0] = getByEffectiveDate_PrevAndNext(session, switchProductConfigEOP, effectiveDate, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOP;
            array[2] = getByEffectiveDate_PrevAndNext(session, switchProductConfigEOP, effectiveDate, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOP getByEffectiveDate_PrevAndNext(Session session, SwitchProductConfigEOP switchProductConfigEOP,
            Date effectiveDate, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
        boolean bindEffectiveDate = false;
        if (effectiveDate == null)
        {
            sb.append(_FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_1);
        }
        else
        {
            bindEffectiveDate = true;
            sb.append(_FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_2);
        }
        sb.append(_FINDER_COLUMN_EFFECTIVEDATE_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindEffectiveDate)
        {
            queryPos.add(new Timestamp(effectiveDate.getTime()));
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOP))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOP> list = query.list();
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
     * Removes all the switch product config eops where effectiveDate = &#63; and
     * companyId = &#63; from the database.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     */
    @Override
    public void removeByEffectiveDate(Date effectiveDate, long companyId)
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : findByEffectiveDate(effectiveDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(switchProductConfigEOP);
        }
    }


    /**
     * Returns the number of switch product config eops where effectiveDate = &#63; and
     * companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    @Override
    public int countByEffectiveDate(Date effectiveDate, long companyId)
    {
        FinderPath finderPath = _finderPathCountByEffectiveDate;
        Object[] finderArgs = new Object[]{_getTime(effectiveDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOP_WHERE);
            boolean bindEffectiveDate = false;
            if (effectiveDate == null)
            {
                sb.append(_FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_1);
            }
            else
            {
                bindEffectiveDate = true;
                sb.append(_FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_2);
            }
            sb.append(_FINDER_COLUMN_EFFECTIVEDATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEffectiveDate)
                {
                    queryPos.add(new Timestamp(effectiveDate.getTime()));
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

    private static final String _FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_1 = "switchProductConfigEOP.effectiveDate IS NULL AND ";
    private static final String _FINDER_COLUMN_EFFECTIVEDATE_EFFECTIVEDATE_2 = "switchProductConfigEOP.effectiveDate = ? AND ";
    private static final String _FINDER_COLUMN_EFFECTIVEDATE_COMPANYID_2 = "switchProductConfigEOP.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByPlanIndex;
    private FinderPath _finderPathWithoutPaginationFindByPlanIndex;
    private FinderPath _finderPathCountByPlanIndex;


    /**
     * Returns all the switch product config eops where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId)
    {
        return findByPlanIndex(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eops where planIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end)
    {
        return findByPlanIndex(planIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eops where planIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return findByPlanIndex(planIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eops where planIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPlanIndex;
                finderArgs = new Object[]{planIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPlanIndex;
            finderArgs = new Object[]{planIndex, companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOP> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOP>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOP switchProductConfigEOP : list)
                {
                    if ((planIndex != switchProductConfigEOP.getPlanIndex()) || (companyId != switchProductConfigEOP.getCompanyId()))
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
            sb.append(_FINDER_COLUMN_PLANINDEX_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOP>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByPlanIndex_First(long planIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByPlanIndex_First(planIndex, companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the first switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByPlanIndex_First(long planIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        List<SwitchProductConfigEOP> list = findByPlanIndex(planIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByPlanIndex_Last(planIndex, companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the last switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        int count = countByPlanIndex(planIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOP> list = findByPlanIndex(planIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP[] findByPlanIndex_PrevAndNext(long planChangeRequestIndex, long planIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = findByPrimaryKey(planChangeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOP[] array = new SwitchProductConfigEOPImpl[3];
            array[0] = getByPlanIndex_PrevAndNext(session, switchProductConfigEOP, planIndex, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOP;
            array[2] = getByPlanIndex_PrevAndNext(session, switchProductConfigEOP, planIndex, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOP getByPlanIndex_PrevAndNext(Session session, SwitchProductConfigEOP switchProductConfigEOP, long planIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
        sb.append(_FINDER_COLUMN_PLANINDEX_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_PLANINDEX_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(planIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOP))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOP> list = query.list();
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
     * Removes all the switch product config eops where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByPlanIndex(long planIndex, long companyId)
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : findByPlanIndex(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOP);
        }
    }


    /**
     * Returns the number of switch product config eops where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    @Override
    public int countByPlanIndex(long planIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanIndex;
        Object[] finderArgs = new Object[]{planIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOP_WHERE);
            sb.append(_FINDER_COLUMN_PLANINDEX_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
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

    private static final String _FINDER_COLUMN_PLANINDEX_PLANINDEX_2 = "switchProductConfigEOP.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANINDEX_COMPANYID_2 = "switchProductConfigEOP.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByUserIndexAndOperationType;
    private FinderPath _finderPathWithoutPaginationFindByUserIndexAndOperationType;
    private FinderPath _finderPathCountByUserIndexAndOperationType;


    /**
     * Returns all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId)
    {
        return findByUserIndexAndOperationType(userIndex, operationType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start, int end)
    {
        return findByUserIndexAndOperationType(userIndex, operationType, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return findByUserIndexAndOperationType(userIndex, operationType, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        operationType = Objects.toString(operationType, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserIndexAndOperationType;
                finderArgs = new Object[]{userIndex, operationType, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserIndexAndOperationType;
            finderArgs = new Object[]{userIndex, operationType, companyId, start, end, orderByComparator};
        }
        List<SwitchProductConfigEOP> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOP>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOP switchProductConfigEOP : list)
                {
                    if ((userIndex != switchProductConfigEOP.getUserIndex()) || !operationType.equals(switchProductConfigEOP.getOperationType())
                            || (companyId != switchProductConfigEOP.getCompanyId()))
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_USERINDEX_2);
            boolean bindOperationType = false;
            if (operationType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_3);
            }
            else
            {
                bindOperationType = true;
                sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_2);
            }
            sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                if (bindOperationType)
                {
                    queryPos.add(operationType);
                }
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOP>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByUserIndexAndOperationType_First(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByUserIndexAndOperationType_First(userIndex, operationType, companyId,
                orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", operationType=");
        sb.append(operationType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByUserIndexAndOperationType_First(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        List<SwitchProductConfigEOP> list = findByUserIndexAndOperationType(userIndex, operationType, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByUserIndexAndOperationType_Last(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByUserIndexAndOperationType_Last(userIndex, operationType, companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", operationType=");
        sb.append(operationType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByUserIndexAndOperationType_Last(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        int count = countByUserIndexAndOperationType(userIndex, operationType, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOP> list = findByUserIndexAndOperationType(userIndex, operationType, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where userIndex = &#63; and operationType = &#63; and
     * companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP[] findByUserIndexAndOperationType_PrevAndNext(long planChangeRequestIndex, long userIndex, String operationType,
            long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        operationType = Objects.toString(operationType, "");
        SwitchProductConfigEOP switchProductConfigEOP = findByPrimaryKey(planChangeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOP[] array = new SwitchProductConfigEOPImpl[3];
            array[0] = getByUserIndexAndOperationType_PrevAndNext(session, switchProductConfigEOP, userIndex, operationType, companyId,
                    orderByComparator, true);
            array[1] = switchProductConfigEOP;
            array[2] = getByUserIndexAndOperationType_PrevAndNext(session, switchProductConfigEOP, userIndex, operationType, companyId,
                    orderByComparator, false);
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


    protected SwitchProductConfigEOP getByUserIndexAndOperationType_PrevAndNext(Session session, SwitchProductConfigEOP switchProductConfigEOP,
            long userIndex, String operationType, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
        sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_USERINDEX_2);
        boolean bindOperationType = false;
        if (operationType.isEmpty())
        {
            sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_3);
        }
        else
        {
            bindOperationType = true;
            sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_2);
        }
        sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_COMPANYID_2);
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
            sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        if (bindOperationType)
        {
            queryPos.add(operationType);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOP))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOP> list = query.list();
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
     * Removes all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     */
    @Override
    public void removeByUserIndexAndOperationType(long userIndex, String operationType, long companyId)
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : findByUserIndexAndOperationType(userIndex, operationType, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOP);
        }
    }


    /**
     * Returns the number of switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    @Override
    public int countByUserIndexAndOperationType(long userIndex, String operationType, long companyId)
    {
        operationType = Objects.toString(operationType, "");
        FinderPath finderPath = _finderPathCountByUserIndexAndOperationType;
        Object[] finderArgs = new Object[]{userIndex, operationType, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOP_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_USERINDEX_2);
            boolean bindOperationType = false;
            if (operationType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_3);
            }
            else
            {
                bindOperationType = true;
                sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_2);
            }
            sb.append(_FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                if (bindOperationType)
                {
                    queryPos.add(operationType);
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

    private static final String _FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_USERINDEX_2 = "switchProductConfigEOP.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_2 = "switchProductConfigEOP.operationType = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_OPERATIONTYPE_3 = "(switchProductConfigEOP.operationType IS NULL OR switchProductConfigEOP.operationType = '') AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDOPERATIONTYPE_COMPANYID_2 = "switchProductConfigEOP.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the switch product config eops where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eops where companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eops where companyId =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eops where companyId =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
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
        List<SwitchProductConfigEOP> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOP>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SwitchProductConfigEOP switchProductConfigEOP : list)
                {
                    if (companyId != switchProductConfigEOP.getCompanyId())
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
            sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SwitchProductConfigEOP>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByCompanyId_First(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByCompanyId_First(companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the first switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByCompanyId_First(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        List<SwitchProductConfigEOP> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    @Override
    public SwitchProductConfigEOP findByCompanyId_Last(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByCompanyId_Last(companyId, orderByComparator);
        if (switchProductConfigEOP != null)
        {
            return switchProductConfigEOP;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSwitchProductConfigEOPException(sb.toString());
    }


    /**
     * Returns the last switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByCompanyId_Last(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SwitchProductConfigEOP> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP[] findByCompanyId_PrevAndNext(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = findByPrimaryKey(planChangeRequestIndex);
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOP[] array = new SwitchProductConfigEOPImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, switchProductConfigEOP, companyId, orderByComparator, true);
            array[1] = switchProductConfigEOP;
            array[2] = getByCompanyId_PrevAndNext(session, switchProductConfigEOP, companyId, orderByComparator, false);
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


    protected SwitchProductConfigEOP getByCompanyId_PrevAndNext(Session session, SwitchProductConfigEOP switchProductConfigEOP, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE);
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
            sb.append(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(switchProductConfigEOP))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SwitchProductConfigEOP> list = query.list();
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
     * Removes all the switch product config eops where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(switchProductConfigEOP);
        }
    }


    /**
     * Returns the number of switch product config eops where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching switch product config eops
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
            sb.append(_SQL_COUNT_SWITCHPRODUCTCONFIGEOP_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "switchProductConfigEOP.companyId = ?";


    public SwitchProductConfigEOPPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("planChangeRequestIndex", "PlanChangeRequestIndex");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("planIndex", "PlanIndex");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("effectiveDate", "EffectiveDate");
        dbColumnNames.put("operationType", "OperationType");
        setDBColumnNames(dbColumnNames);
        setModelClass(SwitchProductConfigEOP.class);
        setModelImplClass(SwitchProductConfigEOPImpl.class);
        setModelPKClass(long.class);
        setTable(SwitchProductConfigEOPTable.INSTANCE);
    }


    /**
     * Caches the switch product config eop in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOP the switch product config eop
     */
    @Override
    public void cacheResult(SwitchProductConfigEOP switchProductConfigEOP)
    {
        dummyEntityCache.putResult(SwitchProductConfigEOPImpl.class, switchProductConfigEOP.getPrimaryKey(), switchProductConfigEOP);
    }


    /**
     * Caches the switch product config eops in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOPs the switch product config eops
     */
    @Override
    public void cacheResult(List<SwitchProductConfigEOP> switchProductConfigEOPs)
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : switchProductConfigEOPs)
        {
            if (dummyEntityCache.getResult(SwitchProductConfigEOPImpl.class, switchProductConfigEOP.getPrimaryKey()) == null)
            {
                cacheResult(switchProductConfigEOP);
            }
        }
    }


    /**
     * Clears the cache for all switch product config eops.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SwitchProductConfigEOPImpl.class);
        dummyFinderCache.clearCache(SwitchProductConfigEOPImpl.class);
    }


    /**
     * Clears the cache for the switch product config eop.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SwitchProductConfigEOP switchProductConfigEOP)
    {
        dummyEntityCache.removeResult(SwitchProductConfigEOPImpl.class, switchProductConfigEOP);
    }


    @Override
    public void clearCache(List<SwitchProductConfigEOP> switchProductConfigEOPs)
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : switchProductConfigEOPs)
        {
            dummyEntityCache.removeResult(SwitchProductConfigEOPImpl.class, switchProductConfigEOP);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SwitchProductConfigEOPImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SwitchProductConfigEOPImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new switch product config eop with the primary key. Does not add the
     * switch product config eop to the database.
     *
     * @param planChangeRequestIndex the primary key for the new switch product config eop
     * @return the new switch product config eop
     */
    @Override
    public SwitchProductConfigEOP create(long planChangeRequestIndex)
    {
        SwitchProductConfigEOP switchProductConfigEOP = new SwitchProductConfigEOPImpl();
        switchProductConfigEOP.setNew(true);
        switchProductConfigEOP.setPrimaryKey(planChangeRequestIndex);
        switchProductConfigEOP.setCompanyId(CompanyThreadLocal.getCompanyId());
        return switchProductConfigEOP;
    }


    /**
     * Removes the switch product config eop with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop that was removed
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP remove(long planChangeRequestIndex) throws NoSuchSwitchProductConfigEOPException
    {
        return remove((Serializable) planChangeRequestIndex);
    }


    /**
     * Removes the switch product config eop with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the switch product config eop
     * @return the switch product config eop that was removed
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP remove(Serializable primaryKey) throws NoSuchSwitchProductConfigEOPException
    {
        Session session = null;
        try
        {
            session = openSession();
            SwitchProductConfigEOP switchProductConfigEOP = (SwitchProductConfigEOP) session.get(SwitchProductConfigEOPImpl.class, primaryKey);
            if (switchProductConfigEOP == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSwitchProductConfigEOPException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(switchProductConfigEOP);
        }
        catch (NoSuchSwitchProductConfigEOPException noSuchEntityException)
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
    protected SwitchProductConfigEOP removeImpl(SwitchProductConfigEOP switchProductConfigEOP)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(switchProductConfigEOP))
            {
                switchProductConfigEOP = (SwitchProductConfigEOP) session.get(SwitchProductConfigEOPImpl.class,
                        switchProductConfigEOP.getPrimaryKeyObj());
            }
            if (switchProductConfigEOP != null)
            {
                session.delete(switchProductConfigEOP);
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
        if (switchProductConfigEOP != null)
        {
            clearCache(switchProductConfigEOP);
        }
        return switchProductConfigEOP;
    }


    @Override
    public SwitchProductConfigEOP updateImpl(SwitchProductConfigEOP switchProductConfigEOP)
    {
        boolean isNew = switchProductConfigEOP.isNew();
        if (!(switchProductConfigEOP instanceof SwitchProductConfigEOPModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(switchProductConfigEOP.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(switchProductConfigEOP);
                throw new IllegalArgumentException("Implement ModelWrapper in switchProductConfigEOP proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom SwitchProductConfigEOP implementation " + switchProductConfigEOP.getClass());
        }
        SwitchProductConfigEOPModelImpl switchProductConfigEOPModelImpl = (SwitchProductConfigEOPModelImpl) switchProductConfigEOP;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(switchProductConfigEOP);
            }
            else
            {
                switchProductConfigEOP = (SwitchProductConfigEOP) session.merge(switchProductConfigEOP);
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
        dummyEntityCache.putResult(SwitchProductConfigEOPImpl.class, switchProductConfigEOPModelImpl, false, true);
        if (isNew)
        {
            switchProductConfigEOP.setNew(false);
        }
        switchProductConfigEOP.resetOriginalValues();
        return switchProductConfigEOP;
    }


    /**
     * Returns the switch product config eop with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the switch product config eop
     * @return the switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP findByPrimaryKey(Serializable primaryKey) throws NoSuchSwitchProductConfigEOPException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchByPrimaryKey(primaryKey);
        if (switchProductConfigEOP == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSwitchProductConfigEOPException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return switchProductConfigEOP;
    }


    /**
     * Returns the switch product config eop with the primary key or throws a
     * <code>NoSuchSwitchProductConfigEOPException</code> if it could not be found.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP findByPrimaryKey(long planChangeRequestIndex) throws NoSuchSwitchProductConfigEOPException
    {
        return findByPrimaryKey((Serializable) planChangeRequestIndex);
    }


    /**
     * Returns the switch product config eop with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop, or <code>null</code> if a switch product
     *         config eop with the primary key could not be found
     */
    @Override
    public SwitchProductConfigEOP fetchByPrimaryKey(long planChangeRequestIndex)
    {
        return fetchByPrimaryKey((Serializable) planChangeRequestIndex);
    }


    /**
     * Returns all the switch product config eops.
     *
     * @return the switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the switch product config eops.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the switch product config eops.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the switch product config eops.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of switch product config eops
     */
    @Override
    public List<SwitchProductConfigEOP> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOP> orderByComparator,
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
        List<SwitchProductConfigEOP> list = null;
        if (useFinderCache)
        {
            list = (List<SwitchProductConfigEOP>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SWITCHPRODUCTCONFIGEOP);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SWITCHPRODUCTCONFIGEOP;
                sql = sql.concat(SwitchProductConfigEOPModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SwitchProductConfigEOP>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the switch product config eops from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SwitchProductConfigEOP switchProductConfigEOP : findAll())
        {
            remove(switchProductConfigEOP);
        }
    }


    /**
     * Returns the number of switch product config eops.
     *
     * @return the number of switch product config eops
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
                Query query = session.createQuery(_SQL_COUNT_SWITCHPRODUCTCONFIGEOP);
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
        return "PlanChangeRequestIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SWITCHPRODUCTCONFIGEOP;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SwitchProductConfigEOPModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the switch product config eop persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SwitchProductConfigEOPModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByUserIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUserIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUserIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"UserIndex", "companyId"}, true);
        _finderPathCountByUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"UserIndex", "companyId"}, false);
        _finderPathWithPaginationFindByEffectiveDate = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByEffectiveDate", new String[]{Date.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"EffectiveDate", "companyId"}, true);
        _finderPathWithoutPaginationFindByEffectiveDate = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByEffectiveDate",
                new String[]{Date.class.getName(), Long.class.getName()}, new String[]{"EffectiveDate", "companyId"}, true);
        _finderPathCountByEffectiveDate = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEffectiveDate",
                new String[]{Date.class.getName(), Long.class.getName()}, new String[]{"EffectiveDate", "companyId"}, false);
        _finderPathWithPaginationFindByPlanIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPlanIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PlanIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPlanIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPlanIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PlanIndex", "companyId"}, true);
        _finderPathCountByPlanIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPlanIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PlanIndex", "companyId"}, false);
        _finderPathWithPaginationFindByUserIndexAndOperationType = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByUserIndexAndOperationType", new String[]{Long.class.getName(), String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "OperationType", "companyId"}, true);
        _finderPathWithoutPaginationFindByUserIndexAndOperationType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByUserIndexAndOperationType", new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "OperationType", "companyId"}, true);
        _finderPathCountByUserIndexAndOperationType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserIndexAndOperationType",
                new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "OperationType", "companyId"}, false);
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
        dummyEntityCache.removeCache(SwitchProductConfigEOPImpl.class.getName());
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


    private static Long _getTime(Date date)
    {
        if (date == null)
        {
            return null;
        }
        return date.getTime();
    }

    private static final String _SQL_SELECT_SWITCHPRODUCTCONFIGEOP = "SELECT switchProductConfigEOP FROM SwitchProductConfigEOP switchProductConfigEOP";
    private static final String _SQL_SELECT_SWITCHPRODUCTCONFIGEOP_WHERE = "SELECT switchProductConfigEOP FROM SwitchProductConfigEOP switchProductConfigEOP WHERE ";
    private static final String _SQL_COUNT_SWITCHPRODUCTCONFIGEOP = "SELECT COUNT(switchProductConfigEOP) FROM SwitchProductConfigEOP switchProductConfigEOP";
    private static final String _SQL_COUNT_SWITCHPRODUCTCONFIGEOP_WHERE = "SELECT COUNT(switchProductConfigEOP) FROM SwitchProductConfigEOP switchProductConfigEOP WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "switchProductConfigEOP.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SwitchProductConfigEOP exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SwitchProductConfigEOP exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SwitchProductConfigEOPPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"planChangeRequestIndex", "userIndex", "planIndex", "createDate", "effectiveDate", "operationType"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SwitchProductConfigEOPModelArgumentsResolver implements ArgumentsResolver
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
            SwitchProductConfigEOPModelImpl switchProductConfigEOPModelImpl = (SwitchProductConfigEOPModelImpl) baseModel;
            long columnBitmask = switchProductConfigEOPModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(switchProductConfigEOPModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= switchProductConfigEOPModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(switchProductConfigEOPModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SwitchProductConfigEOPImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SwitchProductConfigEOPTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SwitchProductConfigEOPModelImpl switchProductConfigEOPModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = switchProductConfigEOPModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = switchProductConfigEOPModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}