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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException;
import com.alepo.se.crm.billing.model.BillsSections;
import com.alepo.se.crm.billing.model.BillsSectionsTable;
import com.alepo.se.crm.billing.model.impl.BillsSectionsImpl;
import com.alepo.se.crm.billing.model.impl.BillsSectionsModelImpl;
import com.alepo.se.crm.billing.service.persistence.BillsSectionsPK;
import com.alepo.se.crm.billing.service.persistence.BillsSectionsPersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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
 * The persistence implementation for the bills sections service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BillsSectionsPersistence.class, BasePersistence.class})
public class BillsSectionsPersistenceImpl extends BasePersistenceImpl<BillsSections> implements BillsSectionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BillsSectionsUtil</code> to access the bills sections persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BillsSectionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the bills sectionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bills sectionses
     */
    @Override
    public List<BillsSections> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of matching bills sectionses
     */
    @Override
    public List<BillsSections> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bills sectionses
     */
    @Override
    public List<BillsSections> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillsSections> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bills sectionses
     */
    @Override
    public List<BillsSections> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillsSections> orderByComparator,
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
        List<BillsSections> list = null;
        if (useFinderCache)
        {
            list = (List<BillsSections>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BillsSections billsSections : list)
                {
                    if (companyId != billsSections.getCompanyId())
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
            sb.append(_SQL_SELECT_BILLSSECTIONS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BillsSectionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BillsSections>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills sections
     * @throws NoSuchBillsSectionsException if a matching bills sections could not be
     *             found
     */
    @Override
    public BillsSections findByCompanyId_First(long companyId, OrderByComparator<BillsSections> orderByComparator) throws NoSuchBillsSectionsException
    {
        BillsSections billsSections = fetchByCompanyId_First(companyId, orderByComparator);
        if (billsSections != null)
        {
            return billsSections;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsSectionsException(sb.toString());
    }


    /**
     * Returns the first bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills sections, or <code>null</code> if a matching bills
     *         sections could not be found
     */
    @Override
    public BillsSections fetchByCompanyId_First(long companyId, OrderByComparator<BillsSections> orderByComparator)
    {
        List<BillsSections> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills sections
     * @throws NoSuchBillsSectionsException if a matching bills sections could not be
     *             found
     */
    @Override
    public BillsSections findByCompanyId_Last(long companyId, OrderByComparator<BillsSections> orderByComparator) throws NoSuchBillsSectionsException
    {
        BillsSections billsSections = fetchByCompanyId_Last(companyId, orderByComparator);
        if (billsSections != null)
        {
            return billsSections;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsSectionsException(sb.toString());
    }


    /**
     * Returns the last bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills sections, or <code>null</code> if a matching bills
     *         sections could not be found
     */
    @Override
    public BillsSections fetchByCompanyId_Last(long companyId, OrderByComparator<BillsSections> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BillsSections> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bills sectionses before and after the current bills sections in the
     * ordered set where companyId = &#63;.
     *
     * @param billsSectionsPK the primary key of the current bills sections
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections[] findByCompanyId_PrevAndNext(BillsSectionsPK billsSectionsPK, long companyId,
            OrderByComparator<BillsSections> orderByComparator) throws NoSuchBillsSectionsException
    {
        BillsSections billsSections = findByPrimaryKey(billsSectionsPK);
        Session session = null;
        try
        {
            session = openSession();
            BillsSections[] array = new BillsSectionsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, billsSections, companyId, orderByComparator, true);
            array[1] = billsSections;
            array[2] = getByCompanyId_PrevAndNext(session, billsSections, companyId, orderByComparator, false);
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


    protected BillsSections getByCompanyId_PrevAndNext(Session session, BillsSections billsSections, long companyId,
            OrderByComparator<BillsSections> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BILLSSECTIONS_WHERE);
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
            sb.append(BillsSectionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(billsSections))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BillsSections> list = query.list();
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
     * Removes all the bills sectionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BillsSections billsSections : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(billsSections);
        }
    }


    /**
     * Returns the number of bills sectionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bills sectionses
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
            sb.append(_SQL_COUNT_BILLSSECTIONS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "billsSections.companyId = ?";


    public BillsSectionsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("billSectionIndex", "BillSectionIndex");
        dbColumnNames.put("billIndex", "BillIndex");
        dbColumnNames.put("type", "Type");
        dbColumnNames.put("charge", "Charge");
        dbColumnNames.put("infoOne", "Info1");
        dbColumnNames.put("infoTwo", "Info2");
        dbColumnNames.put("infoThree", "Info3");
        dbColumnNames.put("remark", "Remark");
        dbColumnNames.put("glCode", "GLCode");
        dbColumnNames.put("foreignCurrencyCharge", "ForeignCurrencyCharge");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("serviceTransactionIndex", "ServiceTransactionIndex");
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("productIndex", "ProductIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(BillsSections.class);
        setModelImplClass(BillsSectionsImpl.class);
        setModelPKClass(BillsSectionsPK.class);
        setTable(BillsSectionsTable.INSTANCE);
    }


    /**
     * Caches the bills sections in the entity cache if it is enabled.
     *
     * @param billsSections the bills sections
     */
    @Override
    public void cacheResult(BillsSections billsSections)
    {
        dummyEntityCache.putResult(BillsSectionsImpl.class, billsSections.getPrimaryKey(), billsSections);
    }


    /**
     * Caches the bills sectionses in the entity cache if it is enabled.
     *
     * @param billsSectionses the bills sectionses
     */
    @Override
    public void cacheResult(List<BillsSections> billsSectionses)
    {
        for (BillsSections billsSections : billsSectionses)
        {
            if (dummyEntityCache.getResult(BillsSectionsImpl.class, billsSections.getPrimaryKey()) == null)
            {
                cacheResult(billsSections);
            }
        }
    }


    /**
     * Clears the cache for all bills sectionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BillsSectionsImpl.class);
        dummyFinderCache.clearCache(BillsSectionsImpl.class);
    }


    /**
     * Clears the cache for the bills sections.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BillsSections billsSections)
    {
        dummyEntityCache.removeResult(BillsSectionsImpl.class, billsSections);
    }


    @Override
    public void clearCache(List<BillsSections> billsSectionses)
    {
        for (BillsSections billsSections : billsSectionses)
        {
            dummyEntityCache.removeResult(BillsSectionsImpl.class, billsSections);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BillsSectionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BillsSectionsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new bills sections with the primary key. Does not add the bills sections
     * to the database.
     *
     * @param billsSectionsPK the primary key for the new bills sections
     * @return the new bills sections
     */
    @Override
    public BillsSections create(BillsSectionsPK billsSectionsPK)
    {
        BillsSections billsSections = new BillsSectionsImpl();
        billsSections.setNew(true);
        billsSections.setPrimaryKey(billsSectionsPK);
        billsSections.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billsSections;
    }


    /**
     * Removes the bills sections with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections that was removed
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections remove(BillsSectionsPK billsSectionsPK) throws NoSuchBillsSectionsException
    {
        return remove((Serializable) billsSectionsPK);
    }


    /**
     * Removes the bills sections with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the bills sections
     * @return the bills sections that was removed
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections remove(Serializable primaryKey) throws NoSuchBillsSectionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            BillsSections billsSections = (BillsSections) session.get(BillsSectionsImpl.class, primaryKey);
            if (billsSections == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBillsSectionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(billsSections);
        }
        catch (NoSuchBillsSectionsException noSuchEntityException)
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
    protected BillsSections removeImpl(BillsSections billsSections)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(billsSections))
            {
                billsSections = (BillsSections) session.get(BillsSectionsImpl.class, billsSections.getPrimaryKeyObj());
            }
            if (billsSections != null)
            {
                session.delete(billsSections);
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
        if (billsSections != null)
        {
            clearCache(billsSections);
        }
        return billsSections;
    }


    @Override
    public BillsSections updateImpl(BillsSections billsSections)
    {
        boolean isNew = billsSections.isNew();
        if (!(billsSections instanceof BillsSectionsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(billsSections.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(billsSections);
                throw new IllegalArgumentException("Implement ModelWrapper in billsSections proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BillsSections implementation " + billsSections.getClass());
        }
        BillsSectionsModelImpl billsSectionsModelImpl = (BillsSectionsModelImpl) billsSections;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(billsSections);
            }
            else
            {
                billsSections = (BillsSections) session.merge(billsSections);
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
        dummyEntityCache.putResult(BillsSectionsImpl.class, billsSectionsModelImpl, false, true);
        if (isNew)
        {
            billsSections.setNew(false);
        }
        billsSections.resetOriginalValues();
        return billsSections;
    }


    /**
     * Returns the bills sections with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the bills sections
     * @return the bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections findByPrimaryKey(Serializable primaryKey) throws NoSuchBillsSectionsException
    {
        BillsSections billsSections = fetchByPrimaryKey(primaryKey);
        if (billsSections == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBillsSectionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return billsSections;
    }


    /**
     * Returns the bills sections with the primary key or throws a
     * <code>NoSuchBillsSectionsException</code> if it could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections findByPrimaryKey(BillsSectionsPK billsSectionsPK) throws NoSuchBillsSectionsException
    {
        return findByPrimaryKey((Serializable) billsSectionsPK);
    }


    /**
     * Returns the bills sections with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections, or <code>null</code> if a bills sections with the
     *         primary key could not be found
     */
    @Override
    public BillsSections fetchByPrimaryKey(BillsSectionsPK billsSectionsPK)
    {
        return fetchByPrimaryKey((Serializable) billsSectionsPK);
    }


    /**
     * Returns all the bills sectionses.
     *
     * @return the bills sectionses
     */
    @Override
    public List<BillsSections> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of bills sectionses
     */
    @Override
    public List<BillsSections> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bills sectionses
     */
    @Override
    public List<BillsSections> findAll(int start, int end, OrderByComparator<BillsSections> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bills sectionses
     */
    @Override
    public List<BillsSections> findAll(int start, int end, OrderByComparator<BillsSections> orderByComparator, boolean useFinderCache)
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
        List<BillsSections> list = null;
        if (useFinderCache)
        {
            list = (List<BillsSections>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BILLSSECTIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BILLSSECTIONS;
                sql = sql.concat(BillsSectionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BillsSections>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the bills sectionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BillsSections billsSections : findAll())
        {
            remove(billsSections);
        }
    }


    /**
     * Returns the number of bills sectionses.
     *
     * @return the number of bills sectionses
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
                Query query = session.createQuery(_SQL_COUNT_BILLSSECTIONS);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "billsSectionsPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BILLSSECTIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BillsSectionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the bills sections persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BillsSectionsModelArgumentsResolver(),
                new HashMapDictionary<>());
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
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(BillsSectionsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_BILLSSECTIONS = "SELECT billsSections FROM BillsSections billsSections";
    private static final String _SQL_SELECT_BILLSSECTIONS_WHERE = "SELECT billsSections FROM BillsSections billsSections WHERE ";
    private static final String _SQL_COUNT_BILLSSECTIONS = "SELECT COUNT(billsSections) FROM BillsSections billsSections";
    private static final String _SQL_COUNT_BILLSSECTIONS_WHERE = "SELECT COUNT(billsSections) FROM BillsSections billsSections WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "billsSections.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BillsSections exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BillsSections exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BillsSectionsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"billSectionIndex", "billIndex", "type", "charge", "infoOne",
            "infoTwo", "infoThree", "remark", "glCode", "foreignCurrencyCharge", "customField1", "customField2", "customField3", "customField4",
            "customField5", "serviceTransactionIndex", "serviceOptionIndex", "productIndex"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"billSectionIndex", "billIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BillsSectionsModelArgumentsResolver implements ArgumentsResolver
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
            BillsSectionsModelImpl billsSectionsModelImpl = (BillsSectionsModelImpl) baseModel;
            long columnBitmask = billsSectionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(billsSectionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= billsSectionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(billsSectionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BillsSectionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BillsSectionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BillsSectionsModelImpl billsSectionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = billsSectionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = billsSectionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}