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

import com.alepo.se.administrator.exception.NoSuchDataTableViewPreferencesException;
import com.alepo.se.administrator.model.DataTableViewPreferences;
import com.alepo.se.administrator.model.DataTableViewPreferencesTable;
import com.alepo.se.administrator.model.impl.DataTableViewPreferencesImpl;
import com.alepo.se.administrator.model.impl.DataTableViewPreferencesModelImpl;
import com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK;
import com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPersistence;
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
 * The persistence implementation for the data table view preferences service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {DataTableViewPreferencesPersistence.class, BasePersistence.class})
public class DataTableViewPreferencesPersistenceImpl extends BasePersistenceImpl<DataTableViewPreferences>
        implements
            DataTableViewPreferencesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>DataTableViewPreferencesUtil</code> to access the data table view preferences
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = DataTableViewPreferencesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the data table view preferenceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the data table view preferenceses where companyId = &#63;.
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @return the range of matching data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the data table view preferenceses where companyId =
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DataTableViewPreferences> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the data table view preferenceses where companyId =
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DataTableViewPreferences> orderByComparator, boolean useFinderCache)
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
        List<DataTableViewPreferences> list = null;
        if (useFinderCache)
        {
            list = (List<DataTableViewPreferences>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (DataTableViewPreferences dataTableViewPreferences : list)
                {
                    if (companyId != dataTableViewPreferences.getCompanyId())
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
            sb.append(_SQL_SELECT_DATATABLEVIEWPREFERENCES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(DataTableViewPreferencesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<DataTableViewPreferences>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a matching data table view
     *             preferences could not be found
     */
    @Override
    public DataTableViewPreferences findByCompanyId_First(long companyId, OrderByComparator<DataTableViewPreferences> orderByComparator)
            throws NoSuchDataTableViewPreferencesException
    {
        DataTableViewPreferences dataTableViewPreferences = fetchByCompanyId_First(companyId, orderByComparator);
        if (dataTableViewPreferences != null)
        {
            return dataTableViewPreferences;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDataTableViewPreferencesException(sb.toString());
    }


    /**
     * Returns the first data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching data table view preferences, or <code>null</code> if a
     *         matching data table view preferences could not be found
     */
    @Override
    public DataTableViewPreferences fetchByCompanyId_First(long companyId, OrderByComparator<DataTableViewPreferences> orderByComparator)
    {
        List<DataTableViewPreferences> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a matching data table view
     *             preferences could not be found
     */
    @Override
    public DataTableViewPreferences findByCompanyId_Last(long companyId, OrderByComparator<DataTableViewPreferences> orderByComparator)
            throws NoSuchDataTableViewPreferencesException
    {
        DataTableViewPreferences dataTableViewPreferences = fetchByCompanyId_Last(companyId, orderByComparator);
        if (dataTableViewPreferences != null)
        {
            return dataTableViewPreferences;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDataTableViewPreferencesException(sb.toString());
    }


    /**
     * Returns the last data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching data table view preferences, or <code>null</code> if a
     *         matching data table view preferences could not be found
     */
    @Override
    public DataTableViewPreferences fetchByCompanyId_Last(long companyId, OrderByComparator<DataTableViewPreferences> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<DataTableViewPreferences> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the data table view preferenceses before and after the current data table
     * view preferences in the ordered set where companyId = &#63;.
     *
     * @param dataTableViewPreferencesPK the primary key of the current data table view
     *            preferences
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    @Override
    public DataTableViewPreferences[] findByCompanyId_PrevAndNext(DataTableViewPreferencesPK dataTableViewPreferencesPK, long companyId,
            OrderByComparator<DataTableViewPreferences> orderByComparator) throws NoSuchDataTableViewPreferencesException
    {
        DataTableViewPreferences dataTableViewPreferences = findByPrimaryKey(dataTableViewPreferencesPK);
        Session session = null;
        try
        {
            session = openSession();
            DataTableViewPreferences[] array = new DataTableViewPreferencesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, dataTableViewPreferences, companyId, orderByComparator, true);
            array[1] = dataTableViewPreferences;
            array[2] = getByCompanyId_PrevAndNext(session, dataTableViewPreferences, companyId, orderByComparator, false);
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


    protected DataTableViewPreferences getByCompanyId_PrevAndNext(Session session, DataTableViewPreferences dataTableViewPreferences, long companyId,
            OrderByComparator<DataTableViewPreferences> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_DATATABLEVIEWPREFERENCES_WHERE);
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
            sb.append(DataTableViewPreferencesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(dataTableViewPreferences))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<DataTableViewPreferences> list = query.list();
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
     * Removes all the data table view preferenceses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (DataTableViewPreferences dataTableViewPreferences : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(dataTableViewPreferences);
        }
    }


    /**
     * Returns the number of data table view preferenceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching data table view preferenceses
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
            sb.append(_SQL_COUNT_DATATABLEVIEWPREFERENCES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "dataTableViewPreferences.companyId = ?";


    public DataTableViewPreferencesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("userId", "userid");
        setDBColumnNames(dbColumnNames);
        setModelClass(DataTableViewPreferences.class);
        setModelImplClass(DataTableViewPreferencesImpl.class);
        setModelPKClass(DataTableViewPreferencesPK.class);
        setTable(DataTableViewPreferencesTable.INSTANCE);
    }


    /**
     * Caches the data table view preferences in the entity cache if it is enabled.
     *
     * @param dataTableViewPreferences the data table view preferences
     */
    @Override
    public void cacheResult(DataTableViewPreferences dataTableViewPreferences)
    {
        entityCache.putResult(DataTableViewPreferencesImpl.class, dataTableViewPreferences.getPrimaryKey(), dataTableViewPreferences);
    }


    /**
     * Caches the data table view preferenceses in the entity cache if it is enabled.
     *
     * @param dataTableViewPreferenceses the data table view preferenceses
     */
    @Override
    public void cacheResult(List<DataTableViewPreferences> dataTableViewPreferenceses)
    {
        for (DataTableViewPreferences dataTableViewPreferences : dataTableViewPreferenceses)
        {
            if (entityCache.getResult(DataTableViewPreferencesImpl.class, dataTableViewPreferences.getPrimaryKey()) == null)
            {
                cacheResult(dataTableViewPreferences);
            }
        }
    }


    /**
     * Clears the cache for all data table view preferenceses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(DataTableViewPreferencesImpl.class);
        finderCache.clearCache(DataTableViewPreferencesImpl.class);
    }


    /**
     * Clears the cache for the data table view preferences.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(DataTableViewPreferences dataTableViewPreferences)
    {
        entityCache.removeResult(DataTableViewPreferencesImpl.class, dataTableViewPreferences);
    }


    @Override
    public void clearCache(List<DataTableViewPreferences> dataTableViewPreferenceses)
    {
        for (DataTableViewPreferences dataTableViewPreferences : dataTableViewPreferenceses)
        {
            entityCache.removeResult(DataTableViewPreferencesImpl.class, dataTableViewPreferences);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(DataTableViewPreferencesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(DataTableViewPreferencesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new data table view preferences with the primary key. Does not add the
     * data table view preferences to the database.
     *
     * @param dataTableViewPreferencesPK the primary key for the new data table view
     *            preferences
     * @return the new data table view preferences
     */
    @Override
    public DataTableViewPreferences create(DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        DataTableViewPreferences dataTableViewPreferences = new DataTableViewPreferencesImpl();
        dataTableViewPreferences.setNew(true);
        dataTableViewPreferences.setPrimaryKey(dataTableViewPreferencesPK);
        dataTableViewPreferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        return dataTableViewPreferences;
    }


    /**
     * Removes the data table view preferences with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences that was removed
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    @Override
    public DataTableViewPreferences remove(DataTableViewPreferencesPK dataTableViewPreferencesPK) throws NoSuchDataTableViewPreferencesException
    {
        return remove((Serializable) dataTableViewPreferencesPK);
    }


    /**
     * Removes the data table view preferences with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the data table view preferences
     * @return the data table view preferences that was removed
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    @Override
    public DataTableViewPreferences remove(Serializable primaryKey) throws NoSuchDataTableViewPreferencesException
    {
        Session session = null;
        try
        {
            session = openSession();
            DataTableViewPreferences dataTableViewPreferences = (DataTableViewPreferences) session.get(DataTableViewPreferencesImpl.class,
                    primaryKey);
            if (dataTableViewPreferences == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchDataTableViewPreferencesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(dataTableViewPreferences);
        }
        catch (NoSuchDataTableViewPreferencesException noSuchEntityException)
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
    protected DataTableViewPreferences removeImpl(DataTableViewPreferences dataTableViewPreferences)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(dataTableViewPreferences))
            {
                dataTableViewPreferences = (DataTableViewPreferences) session.get(DataTableViewPreferencesImpl.class,
                        dataTableViewPreferences.getPrimaryKeyObj());
            }
            if (dataTableViewPreferences != null)
            {
                session.delete(dataTableViewPreferences);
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
        if (dataTableViewPreferences != null)
        {
            clearCache(dataTableViewPreferences);
        }
        return dataTableViewPreferences;
    }


    @Override
    public DataTableViewPreferences updateImpl(DataTableViewPreferences dataTableViewPreferences)
    {
        boolean isNew = dataTableViewPreferences.isNew();
        if (!(dataTableViewPreferences instanceof DataTableViewPreferencesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(dataTableViewPreferences.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(dataTableViewPreferences);
                throw new IllegalArgumentException("Implement ModelWrapper in dataTableViewPreferences proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom DataTableViewPreferences implementation " + dataTableViewPreferences.getClass());
        }
        DataTableViewPreferencesModelImpl dataTableViewPreferencesModelImpl = (DataTableViewPreferencesModelImpl) dataTableViewPreferences;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(dataTableViewPreferences);
            }
            else
            {
                dataTableViewPreferences = (DataTableViewPreferences) session.merge(dataTableViewPreferences);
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
        entityCache.putResult(DataTableViewPreferencesImpl.class, dataTableViewPreferencesModelImpl, false, true);
        if (isNew)
        {
            dataTableViewPreferences.setNew(false);
        }
        dataTableViewPreferences.resetOriginalValues();
        return dataTableViewPreferences;
    }


    /**
     * Returns the data table view preferences with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the data table view preferences
     * @return the data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    @Override
    public DataTableViewPreferences findByPrimaryKey(Serializable primaryKey) throws NoSuchDataTableViewPreferencesException
    {
        DataTableViewPreferences dataTableViewPreferences = fetchByPrimaryKey(primaryKey);
        if (dataTableViewPreferences == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchDataTableViewPreferencesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return dataTableViewPreferences;
    }


    /**
     * Returns the data table view preferences with the primary key or throws a
     * <code>NoSuchDataTableViewPreferencesException</code> if it could not be found.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    @Override
    public DataTableViewPreferences findByPrimaryKey(DataTableViewPreferencesPK dataTableViewPreferencesPK)
            throws NoSuchDataTableViewPreferencesException
    {
        return findByPrimaryKey((Serializable) dataTableViewPreferencesPK);
    }


    /**
     * Returns the data table view preferences with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences, or <code>null</code> if a data table view
     *         preferences with the primary key could not be found
     */
    @Override
    public DataTableViewPreferences fetchByPrimaryKey(DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        return fetchByPrimaryKey((Serializable) dataTableViewPreferencesPK);
    }


    /**
     * Returns all the data table view preferenceses.
     *
     * @return the data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the data table view preferenceses.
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @return the range of data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the data table view preferenceses.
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findAll(int start, int end, OrderByComparator<DataTableViewPreferences> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the data table view preferenceses.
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of data table view preferenceses
     */
    @Override
    public List<DataTableViewPreferences> findAll(int start, int end, OrderByComparator<DataTableViewPreferences> orderByComparator,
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
        List<DataTableViewPreferences> list = null;
        if (useFinderCache)
        {
            list = (List<DataTableViewPreferences>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_DATATABLEVIEWPREFERENCES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_DATATABLEVIEWPREFERENCES;
                sql = sql.concat(DataTableViewPreferencesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<DataTableViewPreferences>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the data table view preferenceses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (DataTableViewPreferences dataTableViewPreferences : findAll())
        {
            remove(dataTableViewPreferences);
        }
    }


    /**
     * Returns the number of data table view preferenceses.
     *
     * @return the number of data table view preferenceses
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
                Query query = session.createQuery(_SQL_COUNT_DATATABLEVIEWPREFERENCES);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "dataTableViewPreferencesPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_DATATABLEVIEWPREFERENCES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return DataTableViewPreferencesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the data table view preferences persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new DataTableViewPreferencesModelArgumentsResolver(), new HashMapDictionary<>());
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
        entityCache.removeCache(DataTableViewPreferencesImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_DATATABLEVIEWPREFERENCES = "SELECT dataTableViewPreferences FROM DataTableViewPreferences dataTableViewPreferences";
    private static final String _SQL_SELECT_DATATABLEVIEWPREFERENCES_WHERE = "SELECT dataTableViewPreferences FROM DataTableViewPreferences dataTableViewPreferences WHERE ";
    private static final String _SQL_COUNT_DATATABLEVIEWPREFERENCES = "SELECT COUNT(dataTableViewPreferences) FROM DataTableViewPreferences dataTableViewPreferences";
    private static final String _SQL_COUNT_DATATABLEVIEWPREFERENCES_WHERE = "SELECT COUNT(dataTableViewPreferences) FROM DataTableViewPreferences dataTableViewPreferences WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "dataTableViewPreferences.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No DataTableViewPreferences exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No DataTableViewPreferences exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(DataTableViewPreferencesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"userId"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"plId", "userId", "tableId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class DataTableViewPreferencesModelArgumentsResolver implements ArgumentsResolver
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
            DataTableViewPreferencesModelImpl dataTableViewPreferencesModelImpl = (DataTableViewPreferencesModelImpl) baseModel;
            long columnBitmask = dataTableViewPreferencesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(dataTableViewPreferencesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= dataTableViewPreferencesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(dataTableViewPreferencesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return DataTableViewPreferencesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return DataTableViewPreferencesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(DataTableViewPreferencesModelImpl dataTableViewPreferencesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = dataTableViewPreferencesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = dataTableViewPreferencesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}