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

import com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException;
import com.alepo.se.crm.tt.model.TTSubcategoryDept;
import com.alepo.se.crm.tt.model.TTSubcategoryDeptTable;
import com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptImpl;
import com.alepo.se.crm.tt.model.impl.TTSubcategoryDeptModelImpl;
import com.alepo.se.crm.tt.service.persistence.TTSubcategoryDeptPersistence;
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
 * The persistence implementation for the tt subcategory dept service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TTSubcategoryDeptPersistence.class, BasePersistence.class})
public class TTSubcategoryDeptPersistenceImpl extends BasePersistenceImpl<TTSubcategoryDept> implements TTSubcategoryDeptPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TTSubcategoryDeptUtil</code> to access the tt subcategory dept persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TTSubcategoryDeptImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySubCategoryDepartment;
    private FinderPath _finderPathWithoutPaginationFindBySubCategoryDepartment;
    private FinderPath _finderPathCountBySubCategoryDepartment;


    /**
     * Returns all the tt subcategory depts where ttSubcategoryIndex = &#63; and companyId
     * = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId)
    {
        return findBySubCategoryDepartment(ttSubcategoryIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt subcategory depts where ttSubcategoryIndex = &#63;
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end)
    {
        return findBySubCategoryDepartment(ttSubcategoryIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts where ttSubcategoryIndex =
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return findBySubCategoryDepartment(ttSubcategoryIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts where ttSubcategoryIndex =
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubCategoryDepartment;
                finderArgs = new Object[]{ttSubcategoryIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubCategoryDepartment;
            finderArgs = new Object[]{ttSubcategoryIndex, companyId, start, end, orderByComparator};
        }
        List<TTSubcategoryDept> list = null;
        if (useFinderCache)
        {
            list = (List<TTSubcategoryDept>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TTSubcategoryDept ttSubcategoryDept : list)
                {
                    if ((ttSubcategoryIndex != ttSubcategoryDept.getTtSubcategoryIndex()) || (companyId != ttSubcategoryDept.getCompanyId()))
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
            sb.append(_SQL_SELECT_TTSUBCATEGORYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_SUBCATEGORYDEPARTMENT_TTSUBCATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_SUBCATEGORYDEPARTMENT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TTSubcategoryDeptModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ttSubcategoryIndex);
                queryPos.add(companyId);
                list = (List<TTSubcategoryDept>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    @Override
    public TTSubcategoryDept findBySubCategoryDepartment_First(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = fetchBySubCategoryDepartment_First(ttSubcategoryIndex, companyId, orderByComparator);
        if (ttSubcategoryDept != null)
        {
            return ttSubcategoryDept;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttSubcategoryIndex=");
        sb.append(ttSubcategoryIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTSubcategoryDeptException(sb.toString());
    }


    /**
     * Returns the first tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    @Override
    public TTSubcategoryDept fetchBySubCategoryDepartment_First(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        List<TTSubcategoryDept> list = findBySubCategoryDepartment(ttSubcategoryIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    @Override
    public TTSubcategoryDept findBySubCategoryDepartment_Last(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = fetchBySubCategoryDepartment_Last(ttSubcategoryIndex, companyId, orderByComparator);
        if (ttSubcategoryDept != null)
        {
            return ttSubcategoryDept;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttSubcategoryIndex=");
        sb.append(ttSubcategoryIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTSubcategoryDeptException(sb.toString());
    }


    /**
     * Returns the last tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    @Override
    public TTSubcategoryDept fetchBySubCategoryDepartment_Last(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        int count = countBySubCategoryDepartment(ttSubcategoryIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TTSubcategoryDept> list = findBySubCategoryDepartment(ttSubcategoryIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tt subcategory depts before and after the current tt subcategory dept
     * in the ordered set where ttSubcategoryIndex = &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryDeptIndex the primary key of the current tt subcategory dept
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    @Override
    public TTSubcategoryDept[] findBySubCategoryDepartment_PrevAndNext(long ttSubcategoryDeptIndex, long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = findByPrimaryKey(ttSubcategoryDeptIndex);
        Session session = null;
        try
        {
            session = openSession();
            TTSubcategoryDept[] array = new TTSubcategoryDeptImpl[3];
            array[0] = getBySubCategoryDepartment_PrevAndNext(session, ttSubcategoryDept, ttSubcategoryIndex, companyId, orderByComparator, true);
            array[1] = ttSubcategoryDept;
            array[2] = getBySubCategoryDepartment_PrevAndNext(session, ttSubcategoryDept, ttSubcategoryIndex, companyId, orderByComparator, false);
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


    protected TTSubcategoryDept getBySubCategoryDepartment_PrevAndNext(Session session, TTSubcategoryDept ttSubcategoryDept, long ttSubcategoryIndex,
            long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TTSUBCATEGORYDEPT_WHERE);
        sb.append(_FINDER_COLUMN_SUBCATEGORYDEPARTMENT_TTSUBCATEGORYINDEX_2);
        sb.append(_FINDER_COLUMN_SUBCATEGORYDEPARTMENT_COMPANYID_2);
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
            sb.append(TTSubcategoryDeptModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(ttSubcategoryIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ttSubcategoryDept))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TTSubcategoryDept> list = query.list();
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
     * Removes all the tt subcategory depts where ttSubcategoryIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubCategoryDepartment(long ttSubcategoryIndex, long companyId)
    {
        for (TTSubcategoryDept ttSubcategoryDept : findBySubCategoryDepartment(ttSubcategoryIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(ttSubcategoryDept);
        }
    }


    /**
     * Returns the number of tt subcategory depts where ttSubcategoryIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    @Override
    public int countBySubCategoryDepartment(long ttSubcategoryIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubCategoryDepartment;
        Object[] finderArgs = new Object[]{ttSubcategoryIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TTSUBCATEGORYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_SUBCATEGORYDEPARTMENT_TTSUBCATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_SUBCATEGORYDEPARTMENT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ttSubcategoryIndex);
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

    private static final String _FINDER_COLUMN_SUBCATEGORYDEPARTMENT_TTSUBCATEGORYINDEX_2 = "ttSubcategoryDept.ttSubcategoryIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBCATEGORYDEPARTMENT_COMPANYID_2 = "ttSubcategoryDept.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCategoryDepartment;
    private FinderPath _finderPathWithoutPaginationFindByCategoryDepartment;
    private FinderPath _finderPathCountByCategoryDepartment;


    /**
     * Returns all the tt subcategory depts where ttCategoryIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId)
    {
        return findByCategoryDepartment(ttCategoryIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt subcategory depts where ttCategoryIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end)
    {
        return findByCategoryDepartment(ttCategoryIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts where ttCategoryIndex =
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return findByCategoryDepartment(ttCategoryIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts where ttCategoryIndex =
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCategoryDepartment;
                finderArgs = new Object[]{ttCategoryIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCategoryDepartment;
            finderArgs = new Object[]{ttCategoryIndex, companyId, start, end, orderByComparator};
        }
        List<TTSubcategoryDept> list = null;
        if (useFinderCache)
        {
            list = (List<TTSubcategoryDept>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TTSubcategoryDept ttSubcategoryDept : list)
                {
                    if ((ttCategoryIndex != ttSubcategoryDept.getTtCategoryIndex()) || (companyId != ttSubcategoryDept.getCompanyId()))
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
            sb.append(_SQL_SELECT_TTSUBCATEGORYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_CATEGORYDEPARTMENT_TTCATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_CATEGORYDEPARTMENT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TTSubcategoryDeptModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ttCategoryIndex);
                queryPos.add(companyId);
                list = (List<TTSubcategoryDept>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    @Override
    public TTSubcategoryDept findByCategoryDepartment_First(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = fetchByCategoryDepartment_First(ttCategoryIndex, companyId, orderByComparator);
        if (ttSubcategoryDept != null)
        {
            return ttSubcategoryDept;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttCategoryIndex=");
        sb.append(ttCategoryIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTSubcategoryDeptException(sb.toString());
    }


    /**
     * Returns the first tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    @Override
    public TTSubcategoryDept fetchByCategoryDepartment_First(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        List<TTSubcategoryDept> list = findByCategoryDepartment(ttCategoryIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    @Override
    public TTSubcategoryDept findByCategoryDepartment_Last(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = fetchByCategoryDepartment_Last(ttCategoryIndex, companyId, orderByComparator);
        if (ttSubcategoryDept != null)
        {
            return ttSubcategoryDept;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ttCategoryIndex=");
        sb.append(ttCategoryIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTSubcategoryDeptException(sb.toString());
    }


    /**
     * Returns the last tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    @Override
    public TTSubcategoryDept fetchByCategoryDepartment_Last(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        int count = countByCategoryDepartment(ttCategoryIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TTSubcategoryDept> list = findByCategoryDepartment(ttCategoryIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tt subcategory depts before and after the current tt subcategory dept
     * in the ordered set where ttCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryDeptIndex the primary key of the current tt subcategory dept
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    @Override
    public TTSubcategoryDept[] findByCategoryDepartment_PrevAndNext(long ttSubcategoryDeptIndex, long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = findByPrimaryKey(ttSubcategoryDeptIndex);
        Session session = null;
        try
        {
            session = openSession();
            TTSubcategoryDept[] array = new TTSubcategoryDeptImpl[3];
            array[0] = getByCategoryDepartment_PrevAndNext(session, ttSubcategoryDept, ttCategoryIndex, companyId, orderByComparator, true);
            array[1] = ttSubcategoryDept;
            array[2] = getByCategoryDepartment_PrevAndNext(session, ttSubcategoryDept, ttCategoryIndex, companyId, orderByComparator, false);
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


    protected TTSubcategoryDept getByCategoryDepartment_PrevAndNext(Session session, TTSubcategoryDept ttSubcategoryDept, long ttCategoryIndex,
            long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TTSUBCATEGORYDEPT_WHERE);
        sb.append(_FINDER_COLUMN_CATEGORYDEPARTMENT_TTCATEGORYINDEX_2);
        sb.append(_FINDER_COLUMN_CATEGORYDEPARTMENT_COMPANYID_2);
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
            sb.append(TTSubcategoryDeptModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(ttCategoryIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ttSubcategoryDept))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TTSubcategoryDept> list = query.list();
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
     * Removes all the tt subcategory depts where ttCategoryIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     */
    @Override
    public void removeByCategoryDepartment(long ttCategoryIndex, long companyId)
    {
        for (TTSubcategoryDept ttSubcategoryDept : findByCategoryDepartment(ttCategoryIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ttSubcategoryDept);
        }
    }


    /**
     * Returns the number of tt subcategory depts where ttCategoryIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    @Override
    public int countByCategoryDepartment(long ttCategoryIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByCategoryDepartment;
        Object[] finderArgs = new Object[]{ttCategoryIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TTSUBCATEGORYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_CATEGORYDEPARTMENT_TTCATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_CATEGORYDEPARTMENT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ttCategoryIndex);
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

    private static final String _FINDER_COLUMN_CATEGORYDEPARTMENT_TTCATEGORYINDEX_2 = "ttSubcategoryDept.ttCategoryIndex = ? AND ";
    private static final String _FINDER_COLUMN_CATEGORYDEPARTMENT_COMPANYID_2 = "ttSubcategoryDept.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the tt subcategory depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt subcategory depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator,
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
        List<TTSubcategoryDept> list = null;
        if (useFinderCache)
        {
            list = (List<TTSubcategoryDept>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TTSubcategoryDept ttSubcategoryDept : list)
                {
                    if (companyId != ttSubcategoryDept.getCompanyId())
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
            sb.append(_SQL_SELECT_TTSUBCATEGORYDEPT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TTSubcategoryDeptModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TTSubcategoryDept>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    @Override
    public TTSubcategoryDept findByCompanyId_First(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
            throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = fetchByCompanyId_First(companyId, orderByComparator);
        if (ttSubcategoryDept != null)
        {
            return ttSubcategoryDept;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTSubcategoryDeptException(sb.toString());
    }


    /**
     * Returns the first tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    @Override
    public TTSubcategoryDept fetchByCompanyId_First(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        List<TTSubcategoryDept> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    @Override
    public TTSubcategoryDept findByCompanyId_Last(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
            throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = fetchByCompanyId_Last(companyId, orderByComparator);
        if (ttSubcategoryDept != null)
        {
            return ttSubcategoryDept;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTTSubcategoryDeptException(sb.toString());
    }


    /**
     * Returns the last tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    @Override
    public TTSubcategoryDept fetchByCompanyId_Last(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TTSubcategoryDept> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tt subcategory depts before and after the current tt subcategory dept
     * in the ordered set where companyId = &#63;.
     *
     * @param ttSubcategoryDeptIndex the primary key of the current tt subcategory dept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    @Override
    public TTSubcategoryDept[] findByCompanyId_PrevAndNext(long ttSubcategoryDeptIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = findByPrimaryKey(ttSubcategoryDeptIndex);
        Session session = null;
        try
        {
            session = openSession();
            TTSubcategoryDept[] array = new TTSubcategoryDeptImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, ttSubcategoryDept, companyId, orderByComparator, true);
            array[1] = ttSubcategoryDept;
            array[2] = getByCompanyId_PrevAndNext(session, ttSubcategoryDept, companyId, orderByComparator, false);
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


    protected TTSubcategoryDept getByCompanyId_PrevAndNext(Session session, TTSubcategoryDept ttSubcategoryDept, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TTSUBCATEGORYDEPT_WHERE);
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
            sb.append(TTSubcategoryDeptModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ttSubcategoryDept))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TTSubcategoryDept> list = query.list();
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
     * Removes all the tt subcategory depts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TTSubcategoryDept ttSubcategoryDept : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ttSubcategoryDept);
        }
    }


    /**
     * Returns the number of tt subcategory depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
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
            sb.append(_SQL_COUNT_TTSUBCATEGORYDEPT_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "ttSubcategoryDept.companyId = ?";


    public TTSubcategoryDeptPersistenceImpl()
    {
        setModelClass(TTSubcategoryDept.class);
        setModelImplClass(TTSubcategoryDeptImpl.class);
        setModelPKClass(long.class);
        setTable(TTSubcategoryDeptTable.INSTANCE);
    }


    /**
     * Caches the tt subcategory dept in the entity cache if it is enabled.
     *
     * @param ttSubcategoryDept the tt subcategory dept
     */
    @Override
    public void cacheResult(TTSubcategoryDept ttSubcategoryDept)
    {
        dummyEntityCache.putResult(TTSubcategoryDeptImpl.class, ttSubcategoryDept.getPrimaryKey(), ttSubcategoryDept);
    }


    /**
     * Caches the tt subcategory depts in the entity cache if it is enabled.
     *
     * @param ttSubcategoryDepts the tt subcategory depts
     */
    @Override
    public void cacheResult(List<TTSubcategoryDept> ttSubcategoryDepts)
    {
        for (TTSubcategoryDept ttSubcategoryDept : ttSubcategoryDepts)
        {
            if (dummyEntityCache.getResult(TTSubcategoryDeptImpl.class, ttSubcategoryDept.getPrimaryKey()) == null)
            {
                cacheResult(ttSubcategoryDept);
            }
        }
    }


    /**
     * Clears the cache for all tt subcategory depts.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TTSubcategoryDeptImpl.class);
        dummyFinderCache.clearCache(TTSubcategoryDeptImpl.class);
    }


    /**
     * Clears the cache for the tt subcategory dept.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TTSubcategoryDept ttSubcategoryDept)
    {
        dummyEntityCache.removeResult(TTSubcategoryDeptImpl.class, ttSubcategoryDept);
    }


    @Override
    public void clearCache(List<TTSubcategoryDept> ttSubcategoryDepts)
    {
        for (TTSubcategoryDept ttSubcategoryDept : ttSubcategoryDepts)
        {
            dummyEntityCache.removeResult(TTSubcategoryDeptImpl.class, ttSubcategoryDept);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TTSubcategoryDeptImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TTSubcategoryDeptImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new tt subcategory dept with the primary key. Does not add the tt
     * subcategory dept to the database.
     *
     * @param ttSubcategoryDeptIndex the primary key for the new tt subcategory dept
     * @return the new tt subcategory dept
     */
    @Override
    public TTSubcategoryDept create(long ttSubcategoryDeptIndex)
    {
        TTSubcategoryDept ttSubcategoryDept = new TTSubcategoryDeptImpl();
        ttSubcategoryDept.setNew(true);
        ttSubcategoryDept.setPrimaryKey(ttSubcategoryDeptIndex);
        ttSubcategoryDept.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ttSubcategoryDept;
    }


    /**
     * Removes the tt subcategory dept with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept that was removed
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    @Override
    public TTSubcategoryDept remove(long ttSubcategoryDeptIndex) throws NoSuchTTSubcategoryDeptException
    {
        return remove((Serializable) ttSubcategoryDeptIndex);
    }


    /**
     * Removes the tt subcategory dept with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the tt subcategory dept
     * @return the tt subcategory dept that was removed
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    @Override
    public TTSubcategoryDept remove(Serializable primaryKey) throws NoSuchTTSubcategoryDeptException
    {
        Session session = null;
        try
        {
            session = openSession();
            TTSubcategoryDept ttSubcategoryDept = (TTSubcategoryDept) session.get(TTSubcategoryDeptImpl.class, primaryKey);
            if (ttSubcategoryDept == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTTSubcategoryDeptException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(ttSubcategoryDept);
        }
        catch (NoSuchTTSubcategoryDeptException noSuchEntityException)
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
    protected TTSubcategoryDept removeImpl(TTSubcategoryDept ttSubcategoryDept)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(ttSubcategoryDept))
            {
                ttSubcategoryDept = (TTSubcategoryDept) session.get(TTSubcategoryDeptImpl.class, ttSubcategoryDept.getPrimaryKeyObj());
            }
            if (ttSubcategoryDept != null)
            {
                session.delete(ttSubcategoryDept);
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
        if (ttSubcategoryDept != null)
        {
            clearCache(ttSubcategoryDept);
        }
        return ttSubcategoryDept;
    }


    @Override
    public TTSubcategoryDept updateImpl(TTSubcategoryDept ttSubcategoryDept)
    {
        boolean isNew = ttSubcategoryDept.isNew();
        if (!(ttSubcategoryDept instanceof TTSubcategoryDeptModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(ttSubcategoryDept.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(ttSubcategoryDept);
                throw new IllegalArgumentException("Implement ModelWrapper in ttSubcategoryDept proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TTSubcategoryDept implementation " + ttSubcategoryDept.getClass());
        }
        TTSubcategoryDeptModelImpl ttSubcategoryDeptModelImpl = (TTSubcategoryDeptModelImpl) ttSubcategoryDept;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(ttSubcategoryDept);
            }
            else
            {
                ttSubcategoryDept = (TTSubcategoryDept) session.merge(ttSubcategoryDept);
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
        dummyEntityCache.putResult(TTSubcategoryDeptImpl.class, ttSubcategoryDeptModelImpl, false, true);
        if (isNew)
        {
            ttSubcategoryDept.setNew(false);
        }
        ttSubcategoryDept.resetOriginalValues();
        return ttSubcategoryDept;
    }


    /**
     * Returns the tt subcategory dept with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tt subcategory dept
     * @return the tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    @Override
    public TTSubcategoryDept findByPrimaryKey(Serializable primaryKey) throws NoSuchTTSubcategoryDeptException
    {
        TTSubcategoryDept ttSubcategoryDept = fetchByPrimaryKey(primaryKey);
        if (ttSubcategoryDept == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTTSubcategoryDeptException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return ttSubcategoryDept;
    }


    /**
     * Returns the tt subcategory dept with the primary key or throws a
     * <code>NoSuchTTSubcategoryDeptException</code> if it could not be found.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    @Override
    public TTSubcategoryDept findByPrimaryKey(long ttSubcategoryDeptIndex) throws NoSuchTTSubcategoryDeptException
    {
        return findByPrimaryKey((Serializable) ttSubcategoryDeptIndex);
    }


    /**
     * Returns the tt subcategory dept with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept, or <code>null</code> if a tt subcategory dept with
     *         the primary key could not be found
     */
    @Override
    public TTSubcategoryDept fetchByPrimaryKey(long ttSubcategoryDeptIndex)
    {
        return fetchByPrimaryKey((Serializable) ttSubcategoryDeptIndex);
    }


    /**
     * Returns all the tt subcategory depts.
     *
     * @return the tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tt subcategory depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findAll(int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tt subcategory depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tt subcategory depts
     */
    @Override
    public List<TTSubcategoryDept> findAll(int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache)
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
        List<TTSubcategoryDept> list = null;
        if (useFinderCache)
        {
            list = (List<TTSubcategoryDept>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TTSUBCATEGORYDEPT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TTSUBCATEGORYDEPT;
                sql = sql.concat(TTSubcategoryDeptModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TTSubcategoryDept>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tt subcategory depts from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TTSubcategoryDept ttSubcategoryDept : findAll())
        {
            remove(ttSubcategoryDept);
        }
    }


    /**
     * Returns the number of tt subcategory depts.
     *
     * @return the number of tt subcategory depts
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
                Query query = session.createQuery(_SQL_COUNT_TTSUBCATEGORYDEPT);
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
        return "ttSubcategoryDeptIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TTSUBCATEGORYDEPT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TTSubcategoryDeptModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tt subcategory dept persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TTSubcategoryDeptModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySubCategoryDepartment = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubCategoryDepartment", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ttSubcategoryIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubCategoryDepartment = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubCategoryDepartment", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"ttSubcategoryIndex", "companyId"}, true);
        _finderPathCountBySubCategoryDepartment = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubCategoryDepartment",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ttSubcategoryIndex", "companyId"}, false);
        _finderPathWithPaginationFindByCategoryDepartment = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCategoryDepartment", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ttCategoryIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByCategoryDepartment = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCategoryDepartment",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ttCategoryIndex", "companyId"}, true);
        _finderPathCountByCategoryDepartment = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCategoryDepartment",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ttCategoryIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(TTSubcategoryDeptImpl.class.getName());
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
    private static final String _SQL_SELECT_TTSUBCATEGORYDEPT = "SELECT ttSubcategoryDept FROM TTSubcategoryDept ttSubcategoryDept";
    private static final String _SQL_SELECT_TTSUBCATEGORYDEPT_WHERE = "SELECT ttSubcategoryDept FROM TTSubcategoryDept ttSubcategoryDept WHERE ";
    private static final String _SQL_COUNT_TTSUBCATEGORYDEPT = "SELECT COUNT(ttSubcategoryDept) FROM TTSubcategoryDept ttSubcategoryDept";
    private static final String _SQL_COUNT_TTSUBCATEGORYDEPT_WHERE = "SELECT COUNT(ttSubcategoryDept) FROM TTSubcategoryDept ttSubcategoryDept WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "ttSubcategoryDept.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TTSubcategoryDept exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TTSubcategoryDept exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TTSubcategoryDeptPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TTSubcategoryDeptModelArgumentsResolver implements ArgumentsResolver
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
            TTSubcategoryDeptModelImpl ttSubcategoryDeptModelImpl = (TTSubcategoryDeptModelImpl) baseModel;
            long columnBitmask = ttSubcategoryDeptModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(ttSubcategoryDeptModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= ttSubcategoryDeptModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(ttSubcategoryDeptModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TTSubcategoryDeptImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TTSubcategoryDeptTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TTSubcategoryDeptModelImpl ttSubcategoryDeptModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = ttSubcategoryDeptModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = ttSubcategoryDeptModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}