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
package com.alepo.se.crm.pc.service.persistence.impl;

import com.alepo.se.crm.pc.exception.NoSuchTaxTypesException;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.model.TaxTypesTable;
import com.alepo.se.crm.pc.model.impl.TaxTypesImpl;
import com.alepo.se.crm.pc.model.impl.TaxTypesModelImpl;
import com.alepo.se.crm.pc.service.persistence.TaxTypesPersistence;
import com.alepo.se.crm.pc.service.persistence.impl.constants.productcatalogPersistenceConstants;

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
 * The persistence implementation for the tax types service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TaxTypesPersistence.class, BasePersistence.class})
public class TaxTypesPersistenceImpl extends BasePersistenceImpl<TaxTypes> implements TaxTypesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>TaxTypesUtil</code>
     * to access the tax types persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TaxTypesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByName;
    private FinderPath _finderPathCountByName;


    /**
     * Returns the tax types where name = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTaxTypesException</code> if it could not be found.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching tax types
     * @throws NoSuchTaxTypesException if a matching tax types could not be found
     */
    @Override
    public TaxTypes findByName(String name, long companyId) throws NoSuchTaxTypesException
    {
        TaxTypes taxTypes = fetchByName(name, companyId);
        if (taxTypes == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("name=");
            sb.append(name);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchTaxTypesException(sb.toString());
        }
        return taxTypes;
    }


    /**
     * Returns the tax types where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching tax types, or <code>null</code> if a matching tax types could
     *         not be found
     */
    @Override
    public TaxTypes fetchByName(String name, long companyId)
    {
        return fetchByName(name, companyId, true);
    }


    /**
     * Returns the tax types where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tax types, or <code>null</code> if a matching tax types could
     *         not be found
     */
    @Override
    public TaxTypes fetchByName(String name, long companyId, boolean useFinderCache)
    {
        name = Objects.toString(name, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{name, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByName, finderArgs);
        }
        if (result instanceof TaxTypes)
        {
            TaxTypes taxTypes = (TaxTypes) result;
            if (!Objects.equals(name, taxTypes.getName()) || (companyId != taxTypes.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_TAXTYPES_WHERE);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_NAME_NAME_2);
            }
            sb.append(_FINDER_COLUMN_NAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindName)
                {
                    queryPos.add(name);
                }
                queryPos.add(companyId);
                List<TaxTypes> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByName, finderArgs, list);
                    }
                }
                else
                {
                    TaxTypes taxTypes = list.get(0);
                    result = taxTypes;
                    cacheResult(taxTypes);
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
            return (TaxTypes) result;
        }
    }


    /**
     * Removes the tax types where name = &#63; and companyId = &#63; from the database.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the tax types that was removed
     */
    @Override
    public TaxTypes removeByName(String name, long companyId) throws NoSuchTaxTypesException
    {
        TaxTypes taxTypes = findByName(name, companyId);
        return remove(taxTypes);
    }


    /**
     * Returns the number of tax typeses where name = &#63; and companyId = &#63;.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the number of matching tax typeses
     */
    @Override
    public int countByName(String name, long companyId)
    {
        name = Objects.toString(name, "");
        FinderPath finderPath = _finderPathCountByName;
        Object[] finderArgs = new Object[]{name, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TAXTYPES_WHERE);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_NAME_NAME_2);
            }
            sb.append(_FINDER_COLUMN_NAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindName)
                {
                    queryPos.add(name);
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

    private static final String _FINDER_COLUMN_NAME_NAME_2 = "taxTypes.name = ? AND ";
    private static final String _FINDER_COLUMN_NAME_NAME_3 = "(taxTypes.name IS NULL OR taxTypes.name = '') AND ";
    private static final String _FINDER_COLUMN_NAME_COMPANYID_2 = "taxTypes.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the tax typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tax typeses
     */
    @Override
    public List<TaxTypes> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tax typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @return the range of matching tax typeses
     */
    @Override
    public List<TaxTypes> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tax typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tax typeses
     */
    @Override
    public List<TaxTypes> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypes> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tax typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tax typeses
     */
    @Override
    public List<TaxTypes> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypes> orderByComparator, boolean useFinderCache)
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
        List<TaxTypes> list = null;
        if (useFinderCache)
        {
            list = (List<TaxTypes>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TaxTypes taxTypes : list)
                {
                    if (companyId != taxTypes.getCompanyId())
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
            sb.append(_SQL_SELECT_TAXTYPES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TaxTypesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TaxTypes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types
     * @throws NoSuchTaxTypesException if a matching tax types could not be found
     */
    @Override
    public TaxTypes findByCompanyId_First(long companyId, OrderByComparator<TaxTypes> orderByComparator) throws NoSuchTaxTypesException
    {
        TaxTypes taxTypes = fetchByCompanyId_First(companyId, orderByComparator);
        if (taxTypes != null)
        {
            return taxTypes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTaxTypesException(sb.toString());
    }


    /**
     * Returns the first tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types, or <code>null</code> if a matching tax types
     *         could not be found
     */
    @Override
    public TaxTypes fetchByCompanyId_First(long companyId, OrderByComparator<TaxTypes> orderByComparator)
    {
        List<TaxTypes> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types
     * @throws NoSuchTaxTypesException if a matching tax types could not be found
     */
    @Override
    public TaxTypes findByCompanyId_Last(long companyId, OrderByComparator<TaxTypes> orderByComparator) throws NoSuchTaxTypesException
    {
        TaxTypes taxTypes = fetchByCompanyId_Last(companyId, orderByComparator);
        if (taxTypes != null)
        {
            return taxTypes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTaxTypesException(sb.toString());
    }


    /**
     * Returns the last tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types, or <code>null</code> if a matching tax types
     *         could not be found
     */
    @Override
    public TaxTypes fetchByCompanyId_Last(long companyId, OrderByComparator<TaxTypes> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TaxTypes> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tax typeses before and after the current tax types in the ordered set
     * where companyId = &#63;.
     *
     * @param taxTypeIndex the primary key of the current tax types
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tax types
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    @Override
    public TaxTypes[] findByCompanyId_PrevAndNext(long taxTypeIndex, long companyId, OrderByComparator<TaxTypes> orderByComparator)
            throws NoSuchTaxTypesException
    {
        TaxTypes taxTypes = findByPrimaryKey(taxTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            TaxTypes[] array = new TaxTypesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, taxTypes, companyId, orderByComparator, true);
            array[1] = taxTypes;
            array[2] = getByCompanyId_PrevAndNext(session, taxTypes, companyId, orderByComparator, false);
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


    protected TaxTypes getByCompanyId_PrevAndNext(Session session, TaxTypes taxTypes, long companyId, OrderByComparator<TaxTypes> orderByComparator,
            boolean previous)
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
        sb.append(_SQL_SELECT_TAXTYPES_WHERE);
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
            sb.append(TaxTypesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(taxTypes))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TaxTypes> list = query.list();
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
     * Removes all the tax typeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TaxTypes taxTypes : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(taxTypes);
        }
    }


    /**
     * Returns the number of tax typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tax typeses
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
            sb.append(_SQL_COUNT_TAXTYPES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "taxTypes.companyId = ?";


    public TaxTypesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("taxTypeIndex", "TaxTypeIndex");
        dbColumnNames.put("name", "Name");
        dbColumnNames.put("state", "State");
        dbColumnNames.put("taxOneDesc", "Tax1Desc");
        dbColumnNames.put("taxOneRate", "Tax1Rate");
        dbColumnNames.put("taxOneApplyState", "Tax1ApplyState");
        dbColumnNames.put("taxTwoDesc", "Tax2Desc");
        dbColumnNames.put("taxTwoRate", "Tax2Rate");
        dbColumnNames.put("taxTwoApplyState", "Tax2ApplyState");
        dbColumnNames.put("taxThreeDesc", "Tax3Desc");
        dbColumnNames.put("taxThreeRate", "Tax3Rate");
        dbColumnNames.put("taxThreeApplyState", "Tax3ApplyState");
        dbColumnNames.put("taxOneGlCode", "Tax1GLCode");
        dbColumnNames.put("taxTwoGlCode", "Tax2GLCode");
        dbColumnNames.put("taxThreeGlCode", "Tax3GLCode");
        dbColumnNames.put("useExternalTaxService", "UseExternalTaxService");
        setDBColumnNames(dbColumnNames);
        setModelClass(TaxTypes.class);
        setModelImplClass(TaxTypesImpl.class);
        setModelPKClass(long.class);
        setTable(TaxTypesTable.INSTANCE);
    }


    /**
     * Caches the tax types in the entity cache if it is enabled.
     *
     * @param taxTypes the tax types
     */
    @Override
    public void cacheResult(TaxTypes taxTypes)
    {
        entityCache.putResult(TaxTypesImpl.class, taxTypes.getPrimaryKey(), taxTypes);
        finderCache.putResult(_finderPathFetchByName, new Object[]{taxTypes.getName(), taxTypes.getCompanyId()}, taxTypes);
    }


    /**
     * Caches the tax typeses in the entity cache if it is enabled.
     *
     * @param taxTypeses the tax typeses
     */
    @Override
    public void cacheResult(List<TaxTypes> taxTypeses)
    {
        for (TaxTypes taxTypes : taxTypeses)
        {
            if (entityCache.getResult(TaxTypesImpl.class, taxTypes.getPrimaryKey()) == null)
            {
                cacheResult(taxTypes);
            }
        }
    }


    /**
     * Clears the cache for all tax typeses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(TaxTypesImpl.class);
        finderCache.clearCache(TaxTypesImpl.class);
    }


    /**
     * Clears the cache for the tax types.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TaxTypes taxTypes)
    {
        entityCache.removeResult(TaxTypesImpl.class, taxTypes);
    }


    @Override
    public void clearCache(List<TaxTypes> taxTypeses)
    {
        for (TaxTypes taxTypes : taxTypeses)
        {
            entityCache.removeResult(TaxTypesImpl.class, taxTypes);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(TaxTypesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(TaxTypesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(TaxTypesModelImpl taxTypesModelImpl)
    {
        Object[] args = new Object[]{taxTypesModelImpl.getName(), taxTypesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByName, args, taxTypesModelImpl);
    }


    /**
     * Creates a new tax types with the primary key. Does not add the tax types to the
     * database.
     *
     * @param taxTypeIndex the primary key for the new tax types
     * @return the new tax types
     */
    @Override
    public TaxTypes create(long taxTypeIndex)
    {
        TaxTypes taxTypes = new TaxTypesImpl();
        taxTypes.setNew(true);
        taxTypes.setPrimaryKey(taxTypeIndex);
        taxTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return taxTypes;
    }


    /**
     * Removes the tax types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types that was removed
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    @Override
    public TaxTypes remove(long taxTypeIndex) throws NoSuchTaxTypesException
    {
        return remove((Serializable) taxTypeIndex);
    }


    /**
     * Removes the tax types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the tax types
     * @return the tax types that was removed
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    @Override
    public TaxTypes remove(Serializable primaryKey) throws NoSuchTaxTypesException
    {
        Session session = null;
        try
        {
            session = openSession();
            TaxTypes taxTypes = (TaxTypes) session.get(TaxTypesImpl.class, primaryKey);
            if (taxTypes == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTaxTypesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(taxTypes);
        }
        catch (NoSuchTaxTypesException noSuchEntityException)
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
    protected TaxTypes removeImpl(TaxTypes taxTypes)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(taxTypes))
            {
                taxTypes = (TaxTypes) session.get(TaxTypesImpl.class, taxTypes.getPrimaryKeyObj());
            }
            if (taxTypes != null)
            {
                session.delete(taxTypes);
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
        if (taxTypes != null)
        {
            clearCache(taxTypes);
        }
        return taxTypes;
    }


    @Override
    public TaxTypes updateImpl(TaxTypes taxTypes)
    {
        boolean isNew = taxTypes.isNew();
        if (!(taxTypes instanceof TaxTypesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(taxTypes.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(taxTypes);
                throw new IllegalArgumentException("Implement ModelWrapper in taxTypes proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TaxTypes implementation " + taxTypes.getClass());
        }
        TaxTypesModelImpl taxTypesModelImpl = (TaxTypesModelImpl) taxTypes;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(taxTypes);
            }
            else
            {
                taxTypes = (TaxTypes) session.merge(taxTypes);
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
        entityCache.putResult(TaxTypesImpl.class, taxTypesModelImpl, false, true);
        cacheUniqueFindersCache(taxTypesModelImpl);
        if (isNew)
        {
            taxTypes.setNew(false);
        }
        taxTypes.resetOriginalValues();
        return taxTypes;
    }


    /**
     * Returns the tax types with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tax types
     * @return the tax types
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    @Override
    public TaxTypes findByPrimaryKey(Serializable primaryKey) throws NoSuchTaxTypesException
    {
        TaxTypes taxTypes = fetchByPrimaryKey(primaryKey);
        if (taxTypes == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTaxTypesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return taxTypes;
    }


    /**
     * Returns the tax types with the primary key or throws a
     * <code>NoSuchTaxTypesException</code> if it could not be found.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    @Override
    public TaxTypes findByPrimaryKey(long taxTypeIndex) throws NoSuchTaxTypesException
    {
        return findByPrimaryKey((Serializable) taxTypeIndex);
    }


    /**
     * Returns the tax types with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types, or <code>null</code> if a tax types with the primary key
     *         could not be found
     */
    @Override
    public TaxTypes fetchByPrimaryKey(long taxTypeIndex)
    {
        return fetchByPrimaryKey((Serializable) taxTypeIndex);
    }


    /**
     * Returns all the tax typeses.
     *
     * @return the tax typeses
     */
    @Override
    public List<TaxTypes> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @return the range of tax typeses
     */
    @Override
    public List<TaxTypes> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tax typeses
     */
    @Override
    public List<TaxTypes> findAll(int start, int end, OrderByComparator<TaxTypes> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tax typeses
     */
    @Override
    public List<TaxTypes> findAll(int start, int end, OrderByComparator<TaxTypes> orderByComparator, boolean useFinderCache)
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
        List<TaxTypes> list = null;
        if (useFinderCache)
        {
            list = (List<TaxTypes>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TAXTYPES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TAXTYPES;
                sql = sql.concat(TaxTypesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TaxTypes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tax typeses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TaxTypes taxTypes : findAll())
        {
            remove(taxTypes);
        }
    }


    /**
     * Returns the number of tax typeses.
     *
     * @return the number of tax typeses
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
                Query query = session.createQuery(_SQL_COUNT_TAXTYPES);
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
    public Set<String> getBadColumnNames()
    {
        return _badColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "TaxTypeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TAXTYPES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TaxTypesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tax types persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TaxTypesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByName", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"Name", "companyId"}, true);
        _finderPathCountByName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"Name", "companyId"}, false);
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
        entityCache.removeCache(TaxTypesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_TAXTYPES = "SELECT taxTypes FROM TaxTypes taxTypes";
    private static final String _SQL_SELECT_TAXTYPES_WHERE = "SELECT taxTypes FROM TaxTypes taxTypes WHERE ";
    private static final String _SQL_COUNT_TAXTYPES = "SELECT COUNT(taxTypes) FROM TaxTypes taxTypes";
    private static final String _SQL_COUNT_TAXTYPES_WHERE = "SELECT COUNT(taxTypes) FROM TaxTypes taxTypes WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "taxTypes.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TaxTypes exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TaxTypes exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TaxTypesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"taxTypeIndex", "name", "state", "taxOneDesc", "taxOneRate",
            "taxOneApplyState", "taxTwoDesc", "taxTwoRate", "taxTwoApplyState", "taxThreeDesc", "taxThreeRate", "taxThreeApplyState", "taxOneGlCode",
            "taxTwoGlCode", "taxThreeGlCode", "useExternalTaxService"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TaxTypesModelArgumentsResolver implements ArgumentsResolver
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
            TaxTypesModelImpl taxTypesModelImpl = (TaxTypesModelImpl) baseModel;
            long columnBitmask = taxTypesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(taxTypesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= taxTypesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(taxTypesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TaxTypesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TaxTypesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TaxTypesModelImpl taxTypesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = taxTypesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = taxTypesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}