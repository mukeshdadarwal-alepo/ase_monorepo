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

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException;
import com.alepo.se.crm.tt.model.TroubleTicketCategory;
import com.alepo.se.crm.tt.model.TroubleTicketCategoryTable;
import com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryImpl;
import com.alepo.se.crm.tt.model.impl.TroubleTicketCategoryModelImpl;
import com.alepo.se.crm.tt.service.persistence.TroubleTicketCategoryPersistence;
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
 * The persistence implementation for the trouble ticket category service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TroubleTicketCategoryPersistence.class, BasePersistence.class})
public class TroubleTicketCategoryPersistenceImpl extends BasePersistenceImpl<TroubleTicketCategory> implements TroubleTicketCategoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TroubleTicketCategoryUtil</code> to access the trouble ticket category
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TroubleTicketCategoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByTroubleTicketApplicableFor;
    private FinderPath _finderPathWithoutPaginationFindByTroubleTicketApplicableFor;
    private FinderPath _finderPathCountByTroubleTicketApplicableFor;


    /**
     * Returns all the trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @return the matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId)
    {
        return findByTroubleTicketApplicableFor(ttApplicableFor, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticket categories where ttApplicableFor = &#63;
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end)
    {
        return findByTroubleTicketApplicableFor(ttApplicableFor, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where ttApplicableFor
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return findByTroubleTicketApplicableFor(ttApplicableFor, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where ttApplicableFor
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end,
            OrderByComparator<TroubleTicketCategory> orderByComparator, boolean useFinderCache)
    {
        ttApplicableFor = Objects.toString(ttApplicableFor, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByTroubleTicketApplicableFor;
                finderArgs = new Object[]{ttApplicableFor, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByTroubleTicketApplicableFor;
            finderArgs = new Object[]{ttApplicableFor, companyId, start, end, orderByComparator};
        }
        List<TroubleTicketCategory> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketCategory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TroubleTicketCategory troubleTicketCategory : list)
                {
                    if (!ttApplicableFor.equals(troubleTicketCategory.getTtApplicableFor()) || (companyId != troubleTicketCategory.getCompanyId()))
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
            sb.append(_SQL_SELECT_TROUBLETICKETCATEGORY_WHERE);
            boolean bindTtApplicableFor = false;
            if (ttApplicableFor.isEmpty())
            {
                sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_3);
            }
            else
            {
                bindTtApplicableFor = true;
                sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_2);
            }
            sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TroubleTicketCategoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTtApplicableFor)
                {
                    queryPos.add(ttApplicableFor);
                }
                queryPos.add(companyId);
                list = (List<TroubleTicketCategory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first trouble ticket category in the ordered set where ttApplicableFor
     * = &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    @Override
    public TroubleTicketCategory findByTroubleTicketApplicableFor_First(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException
    {
        TroubleTicketCategory troubleTicketCategory = fetchByTroubleTicketApplicableFor_First(ttApplicableFor, companyId, orderByComparator);
        if (troubleTicketCategory != null)
        {
            return troubleTicketCategory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttApplicableFor=");
        sb.append(ttApplicableFor);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketCategoryException(sb.toString());
    }


    /**
     * Returns the first trouble ticket category in the ordered set where ttApplicableFor
     * = &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    @Override
    public TroubleTicketCategory fetchByTroubleTicketApplicableFor_First(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        List<TroubleTicketCategory> list = findByTroubleTicketApplicableFor(ttApplicableFor, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last trouble ticket category in the ordered set where ttApplicableFor =
     * &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    @Override
    public TroubleTicketCategory findByTroubleTicketApplicableFor_Last(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException
    {
        TroubleTicketCategory troubleTicketCategory = fetchByTroubleTicketApplicableFor_Last(ttApplicableFor, companyId, orderByComparator);
        if (troubleTicketCategory != null)
        {
            return troubleTicketCategory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttApplicableFor=");
        sb.append(ttApplicableFor);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketCategoryException(sb.toString());
    }


    /**
     * Returns the last trouble ticket category in the ordered set where ttApplicableFor =
     * &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    @Override
    public TroubleTicketCategory fetchByTroubleTicketApplicableFor_Last(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        int count = countByTroubleTicketApplicableFor(ttApplicableFor, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TroubleTicketCategory> list = findByTroubleTicketApplicableFor(ttApplicableFor, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the trouble ticket categories before and after the current trouble ticket
     * category in the ordered set where ttApplicableFor = &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the primary key of the current trouble ticket category
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketCategory[] findByTroubleTicketApplicableFor_PrevAndNext(long ttCategoryIndex, String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException
    {
        ttApplicableFor = Objects.toString(ttApplicableFor, "");
        TroubleTicketCategory troubleTicketCategory = findByPrimaryKey(ttCategoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketCategory[] array = new TroubleTicketCategoryImpl[3];
            array[0] = getByTroubleTicketApplicableFor_PrevAndNext(session, troubleTicketCategory, ttApplicableFor, companyId, orderByComparator,
                    true);
            array[1] = troubleTicketCategory;
            array[2] = getByTroubleTicketApplicableFor_PrevAndNext(session, troubleTicketCategory, ttApplicableFor, companyId, orderByComparator,
                    false);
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


    protected TroubleTicketCategory getByTroubleTicketApplicableFor_PrevAndNext(Session session, TroubleTicketCategory troubleTicketCategory,
            String ttApplicableFor, long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TROUBLETICKETCATEGORY_WHERE);
        boolean bindTtApplicableFor = false;
        if (ttApplicableFor.isEmpty())
        {
            sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_3);
        }
        else
        {
            bindTtApplicableFor = true;
            sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_2);
        }
        sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_COMPANYID_2);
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
            sb.append(TroubleTicketCategoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindTtApplicableFor)
        {
            queryPos.add(ttApplicableFor);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(troubleTicketCategory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TroubleTicketCategory> list = query.list();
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
     * Removes all the trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63; from the database.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     */
    @Override
    public void removeByTroubleTicketApplicableFor(String ttApplicableFor, long companyId)
    {
        for (TroubleTicketCategory troubleTicketCategory : findByTroubleTicketApplicableFor(ttApplicableFor, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(troubleTicketCategory);
        }
    }


    /**
     * Returns the number of trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @return the number of matching trouble ticket categories
     */
    @Override
    public int countByTroubleTicketApplicableFor(String ttApplicableFor, long companyId)
    {
        ttApplicableFor = Objects.toString(ttApplicableFor, "");
        FinderPath finderPath = _finderPathCountByTroubleTicketApplicableFor;
        Object[] finderArgs = new Object[]{ttApplicableFor, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TROUBLETICKETCATEGORY_WHERE);
            boolean bindTtApplicableFor = false;
            if (ttApplicableFor.isEmpty())
            {
                sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_3);
            }
            else
            {
                bindTtApplicableFor = true;
                sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_2);
            }
            sb.append(_FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTtApplicableFor)
                {
                    queryPos.add(ttApplicableFor);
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

    private static final String _FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_2 = "troubleTicketCategory.ttApplicableFor = ? AND ";
    private static final String _FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_TTAPPLICABLEFOR_3 = "(troubleTicketCategory.ttApplicableFor IS NULL OR troubleTicketCategory.ttApplicableFor = '') AND ";
    private static final String _FINDER_COLUMN_TROUBLETICKETAPPLICABLEFOR_COMPANYID_2 = "troubleTicketCategory.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the trouble ticket categories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticket categories where companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where companyId =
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where companyId =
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTicketCategory> orderByComparator,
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
        List<TroubleTicketCategory> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketCategory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TroubleTicketCategory troubleTicketCategory : list)
                {
                    if (companyId != troubleTicketCategory.getCompanyId())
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
            sb.append(_SQL_SELECT_TROUBLETICKETCATEGORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TroubleTicketCategoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TroubleTicketCategory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    @Override
    public TroubleTicketCategory findByCompanyId_First(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
            throws NoSuchTroubleTicketCategoryException
    {
        TroubleTicketCategory troubleTicketCategory = fetchByCompanyId_First(companyId, orderByComparator);
        if (troubleTicketCategory != null)
        {
            return troubleTicketCategory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketCategoryException(sb.toString());
    }


    /**
     * Returns the first trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    @Override
    public TroubleTicketCategory fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        List<TroubleTicketCategory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    @Override
    public TroubleTicketCategory findByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
            throws NoSuchTroubleTicketCategoryException
    {
        TroubleTicketCategory troubleTicketCategory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (troubleTicketCategory != null)
        {
            return troubleTicketCategory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketCategoryException(sb.toString());
    }


    /**
     * Returns the last trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    @Override
    public TroubleTicketCategory fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TroubleTicketCategory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the trouble ticket categories before and after the current trouble ticket
     * category in the ordered set where companyId = &#63;.
     *
     * @param ttCategoryIndex the primary key of the current trouble ticket category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketCategory[] findByCompanyId_PrevAndNext(long ttCategoryIndex, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException
    {
        TroubleTicketCategory troubleTicketCategory = findByPrimaryKey(ttCategoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketCategory[] array = new TroubleTicketCategoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, troubleTicketCategory, companyId, orderByComparator, true);
            array[1] = troubleTicketCategory;
            array[2] = getByCompanyId_PrevAndNext(session, troubleTicketCategory, companyId, orderByComparator, false);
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


    protected TroubleTicketCategory getByCompanyId_PrevAndNext(Session session, TroubleTicketCategory troubleTicketCategory, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TROUBLETICKETCATEGORY_WHERE);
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
            sb.append(TroubleTicketCategoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(troubleTicketCategory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TroubleTicketCategory> list = query.list();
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
     * Removes all the trouble ticket categories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TroubleTicketCategory troubleTicketCategory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(troubleTicketCategory);
        }
    }


    /**
     * Returns the number of trouble ticket categories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket categories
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
            sb.append(_SQL_COUNT_TROUBLETICKETCATEGORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "troubleTicketCategory.companyId = ?";


    public TroubleTicketCategoryPersistenceImpl()
    {
        setModelClass(TroubleTicketCategory.class);
        setModelImplClass(TroubleTicketCategoryImpl.class);
        setModelPKClass(long.class);
        setTable(TroubleTicketCategoryTable.INSTANCE);
    }


    /**
     * Caches the trouble ticket category in the entity cache if it is enabled.
     *
     * @param troubleTicketCategory the trouble ticket category
     */
    @Override
    public void cacheResult(TroubleTicketCategory troubleTicketCategory)
    {
        dummyEntityCache.putResult(TroubleTicketCategoryImpl.class, troubleTicketCategory.getPrimaryKey(), troubleTicketCategory);
    }


    /**
     * Caches the trouble ticket categories in the entity cache if it is enabled.
     *
     * @param troubleTicketCategories the trouble ticket categories
     */
    @Override
    public void cacheResult(List<TroubleTicketCategory> troubleTicketCategories)
    {
        for (TroubleTicketCategory troubleTicketCategory : troubleTicketCategories)
        {
            if (dummyEntityCache.getResult(TroubleTicketCategoryImpl.class, troubleTicketCategory.getPrimaryKey()) == null)
            {
                cacheResult(troubleTicketCategory);
            }
        }
    }


    /**
     * Clears the cache for all trouble ticket categories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TroubleTicketCategoryImpl.class);
        dummyFinderCache.clearCache(TroubleTicketCategoryImpl.class);
    }


    /**
     * Clears the cache for the trouble ticket category.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TroubleTicketCategory troubleTicketCategory)
    {
        dummyEntityCache.removeResult(TroubleTicketCategoryImpl.class, troubleTicketCategory);
    }


    @Override
    public void clearCache(List<TroubleTicketCategory> troubleTicketCategories)
    {
        for (TroubleTicketCategory troubleTicketCategory : troubleTicketCategories)
        {
            dummyEntityCache.removeResult(TroubleTicketCategoryImpl.class, troubleTicketCategory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TroubleTicketCategoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TroubleTicketCategoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new trouble ticket category with the primary key. Does not add the
     * trouble ticket category to the database.
     *
     * @param ttCategoryIndex the primary key for the new trouble ticket category
     * @return the new trouble ticket category
     */
    @Override
    public TroubleTicketCategory create(long ttCategoryIndex)
    {
        TroubleTicketCategory troubleTicketCategory = new TroubleTicketCategoryImpl();
        troubleTicketCategory.setNew(true);
        troubleTicketCategory.setPrimaryKey(ttCategoryIndex);
        troubleTicketCategory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return troubleTicketCategory;
    }


    /**
     * Removes the trouble ticket category with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category that was removed
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketCategory remove(long ttCategoryIndex) throws NoSuchTroubleTicketCategoryException
    {
        return remove((Serializable) ttCategoryIndex);
    }


    /**
     * Removes the trouble ticket category with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the trouble ticket category
     * @return the trouble ticket category that was removed
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketCategory remove(Serializable primaryKey) throws NoSuchTroubleTicketCategoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketCategory troubleTicketCategory = (TroubleTicketCategory) session.get(TroubleTicketCategoryImpl.class, primaryKey);
            if (troubleTicketCategory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTroubleTicketCategoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(troubleTicketCategory);
        }
        catch (NoSuchTroubleTicketCategoryException noSuchEntityException)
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
    protected TroubleTicketCategory removeImpl(TroubleTicketCategory troubleTicketCategory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(troubleTicketCategory))
            {
                troubleTicketCategory = (TroubleTicketCategory) session.get(TroubleTicketCategoryImpl.class,
                        troubleTicketCategory.getPrimaryKeyObj());
            }
            if (troubleTicketCategory != null)
            {
                session.delete(troubleTicketCategory);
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
        if (troubleTicketCategory != null)
        {
            clearCache(troubleTicketCategory);
        }
        return troubleTicketCategory;
    }


    @Override
    public TroubleTicketCategory updateImpl(TroubleTicketCategory troubleTicketCategory)
    {
        boolean isNew = troubleTicketCategory.isNew();
        if (!(troubleTicketCategory instanceof TroubleTicketCategoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(troubleTicketCategory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(troubleTicketCategory);
                throw new IllegalArgumentException("Implement ModelWrapper in troubleTicketCategory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom TroubleTicketCategory implementation " + troubleTicketCategory.getClass());
        }
        TroubleTicketCategoryModelImpl troubleTicketCategoryModelImpl = (TroubleTicketCategoryModelImpl) troubleTicketCategory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(troubleTicketCategory);
            }
            else
            {
                troubleTicketCategory = (TroubleTicketCategory) session.merge(troubleTicketCategory);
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
        dummyEntityCache.putResult(TroubleTicketCategoryImpl.class, troubleTicketCategoryModelImpl, false, true);
        if (isNew)
        {
            troubleTicketCategory.setNew(false);
        }
        troubleTicketCategory.resetOriginalValues();
        return troubleTicketCategory;
    }


    /**
     * Returns the trouble ticket category with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the trouble ticket category
     * @return the trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketCategory findByPrimaryKey(Serializable primaryKey) throws NoSuchTroubleTicketCategoryException
    {
        TroubleTicketCategory troubleTicketCategory = fetchByPrimaryKey(primaryKey);
        if (troubleTicketCategory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTroubleTicketCategoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return troubleTicketCategory;
    }


    /**
     * Returns the trouble ticket category with the primary key or throws a
     * <code>NoSuchTroubleTicketCategoryException</code> if it could not be found.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketCategory findByPrimaryKey(long ttCategoryIndex) throws NoSuchTroubleTicketCategoryException
    {
        return findByPrimaryKey((Serializable) ttCategoryIndex);
    }


    /**
     * Returns the trouble ticket category with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category, or <code>null</code> if a trouble ticket
     *         category with the primary key could not be found
     */
    @Override
    public TroubleTicketCategory fetchByPrimaryKey(long ttCategoryIndex)
    {
        return fetchByPrimaryKey((Serializable) ttCategoryIndex);
    }


    /**
     * Returns all the trouble ticket categories.
     *
     * @return the trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findAll(int start, int end, OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket categories
     */
    @Override
    public List<TroubleTicketCategory> findAll(int start, int end, OrderByComparator<TroubleTicketCategory> orderByComparator, boolean useFinderCache)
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
        List<TroubleTicketCategory> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketCategory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TROUBLETICKETCATEGORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TROUBLETICKETCATEGORY;
                sql = sql.concat(TroubleTicketCategoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TroubleTicketCategory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the trouble ticket categories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TroubleTicketCategory troubleTicketCategory : findAll())
        {
            remove(troubleTicketCategory);
        }
    }


    /**
     * Returns the number of trouble ticket categories.
     *
     * @return the number of trouble ticket categories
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
                Query query = session.createQuery(_SQL_COUNT_TROUBLETICKETCATEGORY);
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
        return "ttCategoryIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TROUBLETICKETCATEGORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TroubleTicketCategoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the trouble ticket category persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new TroubleTicketCategoryModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByTroubleTicketApplicableFor = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByTroubleTicketApplicableFor", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ttApplicableFor", "companyId"}, true);
        _finderPathWithoutPaginationFindByTroubleTicketApplicableFor = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByTroubleTicketApplicableFor", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"ttApplicableFor", "companyId"}, true);
        _finderPathCountByTroubleTicketApplicableFor = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByTroubleTicketApplicableFor",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"ttApplicableFor", "companyId"}, false);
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
        dummyEntityCache.removeCache(TroubleTicketCategoryImpl.class.getName());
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
    private static final String _SQL_SELECT_TROUBLETICKETCATEGORY = "SELECT troubleTicketCategory FROM TroubleTicketCategory troubleTicketCategory";
    private static final String _SQL_SELECT_TROUBLETICKETCATEGORY_WHERE = "SELECT troubleTicketCategory FROM TroubleTicketCategory troubleTicketCategory WHERE ";
    private static final String _SQL_COUNT_TROUBLETICKETCATEGORY = "SELECT COUNT(troubleTicketCategory) FROM TroubleTicketCategory troubleTicketCategory";
    private static final String _SQL_COUNT_TROUBLETICKETCATEGORY_WHERE = "SELECT COUNT(troubleTicketCategory) FROM TroubleTicketCategory troubleTicketCategory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "troubleTicketCategory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TroubleTicketCategory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TroubleTicketCategory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TroubleTicketCategoryPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TroubleTicketCategoryModelArgumentsResolver implements ArgumentsResolver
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
            TroubleTicketCategoryModelImpl troubleTicketCategoryModelImpl = (TroubleTicketCategoryModelImpl) baseModel;
            long columnBitmask = troubleTicketCategoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(troubleTicketCategoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= troubleTicketCategoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(troubleTicketCategoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TroubleTicketCategoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TroubleTicketCategoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TroubleTicketCategoryModelImpl troubleTicketCategoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = troubleTicketCategoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = troubleTicketCategoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}