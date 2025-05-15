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

import com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException;
import com.alepo.se.crm.tt.model.TicketHierarchy;
import com.alepo.se.crm.tt.model.TicketHierarchyTable;
import com.alepo.se.crm.tt.model.impl.TicketHierarchyImpl;
import com.alepo.se.crm.tt.model.impl.TicketHierarchyModelImpl;
import com.alepo.se.crm.tt.service.persistence.TicketHierarchyPersistence;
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
 * The persistence implementation for the ticket hierarchy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TicketHierarchyPersistence.class, BasePersistence.class})
public class TicketHierarchyPersistenceImpl extends BasePersistenceImpl<TicketHierarchy> implements TicketHierarchyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TicketHierarchyUtil</code> to access the ticket hierarchy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TicketHierarchyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByParentTicketIndex;
    private FinderPath _finderPathWithoutPaginationFindByParentTicketIndex;
    private FinderPath _finderPathCountByParentTicketIndex;


    /**
     * Returns all the ticket hierarchies where parentTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId)
    {
        return findByParentTicketIndex(parentTicketIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the ticket hierarchies where parentTicketIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end)
    {
        return findByParentTicketIndex(parentTicketIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where parentTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return findByParentTicketIndex(parentTicketIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where parentTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByParentTicketIndex;
                finderArgs = new Object[]{parentTicketIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByParentTicketIndex;
            finderArgs = new Object[]{parentTicketIndex, companyId, start, end, orderByComparator};
        }
        List<TicketHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<TicketHierarchy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TicketHierarchy ticketHierarchy : list)
                {
                    if ((parentTicketIndex != ticketHierarchy.getParentTicketIndex()) || (companyId != ticketHierarchy.getCompanyId()))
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
            sb.append(_SQL_SELECT_TICKETHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTTICKETINDEX_PARENTTICKETINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTTICKETINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TicketHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentTicketIndex);
                queryPos.add(companyId);
                list = (List<TicketHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    @Override
    public TicketHierarchy findByParentTicketIndex_First(long parentTicketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = fetchByParentTicketIndex_First(parentTicketIndex, companyId, orderByComparator);
        if (ticketHierarchy != null)
        {
            return ticketHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentTicketIndex=");
        sb.append(parentTicketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketHierarchyException(sb.toString());
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    @Override
    public TicketHierarchy fetchByParentTicketIndex_First(long parentTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        List<TicketHierarchy> list = findByParentTicketIndex(parentTicketIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    @Override
    public TicketHierarchy findByParentTicketIndex_Last(long parentTicketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = fetchByParentTicketIndex_Last(parentTicketIndex, companyId, orderByComparator);
        if (ticketHierarchy != null)
        {
            return ticketHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentTicketIndex=");
        sb.append(parentTicketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketHierarchyException(sb.toString());
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    @Override
    public TicketHierarchy fetchByParentTicketIndex_Last(long parentTicketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        int count = countByParentTicketIndex(parentTicketIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TicketHierarchy> list = findByParentTicketIndex(parentTicketIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where parentTicketIndex = &#63; and companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    @Override
    public TicketHierarchy[] findByParentTicketIndex_PrevAndNext(long ticketIndex, long parentTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = findByPrimaryKey(ticketIndex);
        Session session = null;
        try
        {
            session = openSession();
            TicketHierarchy[] array = new TicketHierarchyImpl[3];
            array[0] = getByParentTicketIndex_PrevAndNext(session, ticketHierarchy, parentTicketIndex, companyId, orderByComparator, true);
            array[1] = ticketHierarchy;
            array[2] = getByParentTicketIndex_PrevAndNext(session, ticketHierarchy, parentTicketIndex, companyId, orderByComparator, false);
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


    protected TicketHierarchy getByParentTicketIndex_PrevAndNext(Session session, TicketHierarchy ticketHierarchy, long parentTicketIndex,
            long companyId, OrderByComparator<TicketHierarchy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TICKETHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_PARENTTICKETINDEX_PARENTTICKETINDEX_2);
        sb.append(_FINDER_COLUMN_PARENTTICKETINDEX_COMPANYID_2);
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
            sb.append(TicketHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(parentTicketIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ticketHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TicketHierarchy> list = query.list();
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
     * Removes all the ticket hierarchies where parentTicketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     */
    @Override
    public void removeByParentTicketIndex(long parentTicketIndex, long companyId)
    {
        for (TicketHierarchy ticketHierarchy : findByParentTicketIndex(parentTicketIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ticketHierarchy);
        }
    }


    /**
     * Returns the number of ticket hierarchies where parentTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    @Override
    public int countByParentTicketIndex(long parentTicketIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByParentTicketIndex;
        Object[] finderArgs = new Object[]{parentTicketIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TICKETHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTTICKETINDEX_PARENTTICKETINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTTICKETINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentTicketIndex);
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

    private static final String _FINDER_COLUMN_PARENTTICKETINDEX_PARENTTICKETINDEX_2 = "ticketHierarchy.parentTicketIndex = ? AND ";
    private static final String _FINDER_COLUMN_PARENTTICKETINDEX_COMPANYID_2 = "ticketHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRootTicketIndex;
    private FinderPath _finderPathWithoutPaginationFindByRootTicketIndex;
    private FinderPath _finderPathCountByRootTicketIndex;


    /**
     * Returns all the ticket hierarchies where rootTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId)
    {
        return findByRootTicketIndex(rootTicketIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the ticket hierarchies where rootTicketIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end)
    {
        return findByRootTicketIndex(rootTicketIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where rootTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return findByRootTicketIndex(rootTicketIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where rootTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRootTicketIndex;
                finderArgs = new Object[]{rootTicketIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRootTicketIndex;
            finderArgs = new Object[]{rootTicketIndex, companyId, start, end, orderByComparator};
        }
        List<TicketHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<TicketHierarchy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TicketHierarchy ticketHierarchy : list)
                {
                    if ((rootTicketIndex != ticketHierarchy.getRootTicketIndex()) || (companyId != ticketHierarchy.getCompanyId()))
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
            sb.append(_SQL_SELECT_TICKETHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ROOTTICKETINDEX_ROOTTICKETINDEX_2);
            sb.append(_FINDER_COLUMN_ROOTTICKETINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TicketHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(rootTicketIndex);
                queryPos.add(companyId);
                list = (List<TicketHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    @Override
    public TicketHierarchy findByRootTicketIndex_First(long rootTicketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = fetchByRootTicketIndex_First(rootTicketIndex, companyId, orderByComparator);
        if (ticketHierarchy != null)
        {
            return ticketHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("rootTicketIndex=");
        sb.append(rootTicketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketHierarchyException(sb.toString());
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    @Override
    public TicketHierarchy fetchByRootTicketIndex_First(long rootTicketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        List<TicketHierarchy> list = findByRootTicketIndex(rootTicketIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    @Override
    public TicketHierarchy findByRootTicketIndex_Last(long rootTicketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = fetchByRootTicketIndex_Last(rootTicketIndex, companyId, orderByComparator);
        if (ticketHierarchy != null)
        {
            return ticketHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("rootTicketIndex=");
        sb.append(rootTicketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketHierarchyException(sb.toString());
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    @Override
    public TicketHierarchy fetchByRootTicketIndex_Last(long rootTicketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        int count = countByRootTicketIndex(rootTicketIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TicketHierarchy> list = findByRootTicketIndex(rootTicketIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where rootTicketIndex = &#63; and companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    @Override
    public TicketHierarchy[] findByRootTicketIndex_PrevAndNext(long ticketIndex, long rootTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = findByPrimaryKey(ticketIndex);
        Session session = null;
        try
        {
            session = openSession();
            TicketHierarchy[] array = new TicketHierarchyImpl[3];
            array[0] = getByRootTicketIndex_PrevAndNext(session, ticketHierarchy, rootTicketIndex, companyId, orderByComparator, true);
            array[1] = ticketHierarchy;
            array[2] = getByRootTicketIndex_PrevAndNext(session, ticketHierarchy, rootTicketIndex, companyId, orderByComparator, false);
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


    protected TicketHierarchy getByRootTicketIndex_PrevAndNext(Session session, TicketHierarchy ticketHierarchy, long rootTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TICKETHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_ROOTTICKETINDEX_ROOTTICKETINDEX_2);
        sb.append(_FINDER_COLUMN_ROOTTICKETINDEX_COMPANYID_2);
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
            sb.append(TicketHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(rootTicketIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ticketHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TicketHierarchy> list = query.list();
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
     * Removes all the ticket hierarchies where rootTicketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     */
    @Override
    public void removeByRootTicketIndex(long rootTicketIndex, long companyId)
    {
        for (TicketHierarchy ticketHierarchy : findByRootTicketIndex(rootTicketIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ticketHierarchy);
        }
    }


    /**
     * Returns the number of ticket hierarchies where rootTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    @Override
    public int countByRootTicketIndex(long rootTicketIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRootTicketIndex;
        Object[] finderArgs = new Object[]{rootTicketIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TICKETHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ROOTTICKETINDEX_ROOTTICKETINDEX_2);
            sb.append(_FINDER_COLUMN_ROOTTICKETINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(rootTicketIndex);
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

    private static final String _FINDER_COLUMN_ROOTTICKETINDEX_ROOTTICKETINDEX_2 = "ticketHierarchy.rootTicketIndex = ? AND ";
    private static final String _FINDER_COLUMN_ROOTTICKETINDEX_COMPANYID_2 = "ticketHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the ticket hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketHierarchy> orderByComparator,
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
        List<TicketHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<TicketHierarchy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TicketHierarchy ticketHierarchy : list)
                {
                    if (companyId != ticketHierarchy.getCompanyId())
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
            sb.append(_SQL_SELECT_TICKETHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TicketHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TicketHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    @Override
    public TicketHierarchy findByCompanyId_First(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = fetchByCompanyId_First(companyId, orderByComparator);
        if (ticketHierarchy != null)
        {
            return ticketHierarchy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketHierarchyException(sb.toString());
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    @Override
    public TicketHierarchy fetchByCompanyId_First(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        List<TicketHierarchy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    @Override
    public TicketHierarchy findByCompanyId_Last(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (ticketHierarchy != null)
        {
            return ticketHierarchy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketHierarchyException(sb.toString());
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    @Override
    public TicketHierarchy fetchByCompanyId_Last(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TicketHierarchy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    @Override
    public TicketHierarchy[] findByCompanyId_PrevAndNext(long ticketIndex, long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = findByPrimaryKey(ticketIndex);
        Session session = null;
        try
        {
            session = openSession();
            TicketHierarchy[] array = new TicketHierarchyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, ticketHierarchy, companyId, orderByComparator, true);
            array[1] = ticketHierarchy;
            array[2] = getByCompanyId_PrevAndNext(session, ticketHierarchy, companyId, orderByComparator, false);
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


    protected TicketHierarchy getByCompanyId_PrevAndNext(Session session, TicketHierarchy ticketHierarchy, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TICKETHIERARCHY_WHERE);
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
            sb.append(TicketHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ticketHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TicketHierarchy> list = query.list();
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
     * Removes all the ticket hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TicketHierarchy ticketHierarchy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ticketHierarchy);
        }
    }


    /**
     * Returns the number of ticket hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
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
            sb.append(_SQL_COUNT_TICKETHIERARCHY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "ticketHierarchy.companyId = ?";


    public TicketHierarchyPersistenceImpl()
    {
        setModelClass(TicketHierarchy.class);
        setModelImplClass(TicketHierarchyImpl.class);
        setModelPKClass(long.class);
        setTable(TicketHierarchyTable.INSTANCE);
    }


    /**
     * Caches the ticket hierarchy in the entity cache if it is enabled.
     *
     * @param ticketHierarchy the ticket hierarchy
     */
    @Override
    public void cacheResult(TicketHierarchy ticketHierarchy)
    {
        dummyEntityCache.putResult(TicketHierarchyImpl.class, ticketHierarchy.getPrimaryKey(), ticketHierarchy);
    }


    /**
     * Caches the ticket hierarchies in the entity cache if it is enabled.
     *
     * @param ticketHierarchies the ticket hierarchies
     */
    @Override
    public void cacheResult(List<TicketHierarchy> ticketHierarchies)
    {
        for (TicketHierarchy ticketHierarchy : ticketHierarchies)
        {
            if (dummyEntityCache.getResult(TicketHierarchyImpl.class, ticketHierarchy.getPrimaryKey()) == null)
            {
                cacheResult(ticketHierarchy);
            }
        }
    }


    /**
     * Clears the cache for all ticket hierarchies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TicketHierarchyImpl.class);
        dummyFinderCache.clearCache(TicketHierarchyImpl.class);
    }


    /**
     * Clears the cache for the ticket hierarchy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TicketHierarchy ticketHierarchy)
    {
        dummyEntityCache.removeResult(TicketHierarchyImpl.class, ticketHierarchy);
    }


    @Override
    public void clearCache(List<TicketHierarchy> ticketHierarchies)
    {
        for (TicketHierarchy ticketHierarchy : ticketHierarchies)
        {
            dummyEntityCache.removeResult(TicketHierarchyImpl.class, ticketHierarchy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TicketHierarchyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TicketHierarchyImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new ticket hierarchy with the primary key. Does not add the ticket
     * hierarchy to the database.
     *
     * @param ticketIndex the primary key for the new ticket hierarchy
     * @return the new ticket hierarchy
     */
    @Override
    public TicketHierarchy create(long ticketIndex)
    {
        TicketHierarchy ticketHierarchy = new TicketHierarchyImpl();
        ticketHierarchy.setNew(true);
        ticketHierarchy.setPrimaryKey(ticketIndex);
        ticketHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ticketHierarchy;
    }


    /**
     * Removes the ticket hierarchy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy that was removed
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    @Override
    public TicketHierarchy remove(long ticketIndex) throws NoSuchTicketHierarchyException
    {
        return remove((Serializable) ticketIndex);
    }


    /**
     * Removes the ticket hierarchy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the ticket hierarchy
     * @return the ticket hierarchy that was removed
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    @Override
    public TicketHierarchy remove(Serializable primaryKey) throws NoSuchTicketHierarchyException
    {
        Session session = null;
        try
        {
            session = openSession();
            TicketHierarchy ticketHierarchy = (TicketHierarchy) session.get(TicketHierarchyImpl.class, primaryKey);
            if (ticketHierarchy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTicketHierarchyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(ticketHierarchy);
        }
        catch (NoSuchTicketHierarchyException noSuchEntityException)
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
    protected TicketHierarchy removeImpl(TicketHierarchy ticketHierarchy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(ticketHierarchy))
            {
                ticketHierarchy = (TicketHierarchy) session.get(TicketHierarchyImpl.class, ticketHierarchy.getPrimaryKeyObj());
            }
            if (ticketHierarchy != null)
            {
                session.delete(ticketHierarchy);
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
        if (ticketHierarchy != null)
        {
            clearCache(ticketHierarchy);
        }
        return ticketHierarchy;
    }


    @Override
    public TicketHierarchy updateImpl(TicketHierarchy ticketHierarchy)
    {
        boolean isNew = ticketHierarchy.isNew();
        if (!(ticketHierarchy instanceof TicketHierarchyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(ticketHierarchy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(ticketHierarchy);
                throw new IllegalArgumentException("Implement ModelWrapper in ticketHierarchy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TicketHierarchy implementation " + ticketHierarchy.getClass());
        }
        TicketHierarchyModelImpl ticketHierarchyModelImpl = (TicketHierarchyModelImpl) ticketHierarchy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(ticketHierarchy);
            }
            else
            {
                ticketHierarchy = (TicketHierarchy) session.merge(ticketHierarchy);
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
        dummyEntityCache.putResult(TicketHierarchyImpl.class, ticketHierarchyModelImpl, false, true);
        if (isNew)
        {
            ticketHierarchy.setNew(false);
        }
        ticketHierarchy.resetOriginalValues();
        return ticketHierarchy;
    }


    /**
     * Returns the ticket hierarchy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the ticket hierarchy
     * @return the ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    @Override
    public TicketHierarchy findByPrimaryKey(Serializable primaryKey) throws NoSuchTicketHierarchyException
    {
        TicketHierarchy ticketHierarchy = fetchByPrimaryKey(primaryKey);
        if (ticketHierarchy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTicketHierarchyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return ticketHierarchy;
    }


    /**
     * Returns the ticket hierarchy with the primary key or throws a
     * <code>NoSuchTicketHierarchyException</code> if it could not be found.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    @Override
    public TicketHierarchy findByPrimaryKey(long ticketIndex) throws NoSuchTicketHierarchyException
    {
        return findByPrimaryKey((Serializable) ticketIndex);
    }


    /**
     * Returns the ticket hierarchy with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy, or <code>null</code> if a ticket hierarchy with the
     *         primary key could not be found
     */
    @Override
    public TicketHierarchy fetchByPrimaryKey(long ticketIndex)
    {
        return fetchByPrimaryKey((Serializable) ticketIndex);
    }


    /**
     * Returns all the ticket hierarchies.
     *
     * @return the ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findAll(int start, int end, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of ticket hierarchies
     */
    @Override
    public List<TicketHierarchy> findAll(int start, int end, OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache)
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
        List<TicketHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<TicketHierarchy>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TICKETHIERARCHY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TICKETHIERARCHY;
                sql = sql.concat(TicketHierarchyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TicketHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the ticket hierarchies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TicketHierarchy ticketHierarchy : findAll())
        {
            remove(ticketHierarchy);
        }
    }


    /**
     * Returns the number of ticket hierarchies.
     *
     * @return the number of ticket hierarchies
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
                Query query = session.createQuery(_SQL_COUNT_TICKETHIERARCHY);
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
        return "ticketIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TICKETHIERARCHY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TicketHierarchyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the ticket hierarchy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TicketHierarchyModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByParentTicketIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByParentTicketIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"parentTicketIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByParentTicketIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByParentTicketIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"parentTicketIndex", "companyId"}, true);
        _finderPathCountByParentTicketIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByParentTicketIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"parentTicketIndex", "companyId"}, false);
        _finderPathWithPaginationFindByRootTicketIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByRootTicketIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"rootTicketIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByRootTicketIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByRootTicketIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"rootTicketIndex", "companyId"}, true);
        _finderPathCountByRootTicketIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRootTicketIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"rootTicketIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(TicketHierarchyImpl.class.getName());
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
    private static final String _SQL_SELECT_TICKETHIERARCHY = "SELECT ticketHierarchy FROM TicketHierarchy ticketHierarchy";
    private static final String _SQL_SELECT_TICKETHIERARCHY_WHERE = "SELECT ticketHierarchy FROM TicketHierarchy ticketHierarchy WHERE ";
    private static final String _SQL_COUNT_TICKETHIERARCHY = "SELECT COUNT(ticketHierarchy) FROM TicketHierarchy ticketHierarchy";
    private static final String _SQL_COUNT_TICKETHIERARCHY_WHERE = "SELECT COUNT(ticketHierarchy) FROM TicketHierarchy ticketHierarchy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "ticketHierarchy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TicketHierarchy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TicketHierarchy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TicketHierarchyPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TicketHierarchyModelArgumentsResolver implements ArgumentsResolver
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
            TicketHierarchyModelImpl ticketHierarchyModelImpl = (TicketHierarchyModelImpl) baseModel;
            long columnBitmask = ticketHierarchyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(ticketHierarchyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= ticketHierarchyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(ticketHierarchyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TicketHierarchyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TicketHierarchyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TicketHierarchyModelImpl ticketHierarchyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = ticketHierarchyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = ticketHierarchyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}