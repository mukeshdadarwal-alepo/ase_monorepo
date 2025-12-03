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
package com.alepo.se.config.management.service.persistence.impl;

import com.alepo.se.config.management.exception.NoSuchConfFilePathException;
import com.alepo.se.config.management.model.ConfFilePath;
import com.alepo.se.config.management.model.ConfFilePathTable;
import com.alepo.se.config.management.model.impl.ConfFilePathImpl;
import com.alepo.se.config.management.model.impl.ConfFilePathModelImpl;
import com.alepo.se.config.management.service.persistence.ConfFilePathPersistence;
import com.alepo.se.config.management.service.persistence.impl.constants.asePersistenceConstants;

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
 * The persistence implementation for the conf file path service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ConfFilePathPersistence.class, BasePersistence.class})
public class ConfFilePathPersistenceImpl extends BasePersistenceImpl<ConfFilePath> implements ConfFilePathPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ConfFilePathUtil</code> to access the conf file path persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ConfFilePathImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the conf file paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching conf file paths
     */
    @Override
    public List<ConfFilePath> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the conf file paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @return the range of matching conf file paths
     */
    @Override
    public List<ConfFilePath> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the conf file paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching conf file paths
     */
    @Override
    public List<ConfFilePath> findByCompanyId(long companyId, int start, int end, OrderByComparator<ConfFilePath> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the conf file paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching conf file paths
     */
    @Override
    public List<ConfFilePath> findByCompanyId(long companyId, int start, int end, OrderByComparator<ConfFilePath> orderByComparator,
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
        List<ConfFilePath> list = null;
        if (useFinderCache)
        {
            list = (List<ConfFilePath>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ConfFilePath confFilePath : list)
                {
                    if (companyId != confFilePath.getCompanyId())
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
            sb.append(_SQL_SELECT_CONFFILEPATH_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ConfFilePathModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ConfFilePath>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf file path
     * @throws NoSuchConfFilePathException if a matching conf file path could not be found
     */
    @Override
    public ConfFilePath findByCompanyId_First(long companyId, OrderByComparator<ConfFilePath> orderByComparator) throws NoSuchConfFilePathException
    {
        ConfFilePath confFilePath = fetchByCompanyId_First(companyId, orderByComparator);
        if (confFilePath != null)
        {
            return confFilePath;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchConfFilePathException(sb.toString());
    }


    /**
     * Returns the first conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf file path, or <code>null</code> if a matching conf
     *         file path could not be found
     */
    @Override
    public ConfFilePath fetchByCompanyId_First(long companyId, OrderByComparator<ConfFilePath> orderByComparator)
    {
        List<ConfFilePath> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf file path
     * @throws NoSuchConfFilePathException if a matching conf file path could not be found
     */
    @Override
    public ConfFilePath findByCompanyId_Last(long companyId, OrderByComparator<ConfFilePath> orderByComparator) throws NoSuchConfFilePathException
    {
        ConfFilePath confFilePath = fetchByCompanyId_Last(companyId, orderByComparator);
        if (confFilePath != null)
        {
            return confFilePath;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchConfFilePathException(sb.toString());
    }


    /**
     * Returns the last conf file path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf file path, or <code>null</code> if a matching conf
     *         file path could not be found
     */
    @Override
    public ConfFilePath fetchByCompanyId_Last(long companyId, OrderByComparator<ConfFilePath> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ConfFilePath> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the conf file paths before and after the current conf file path in the
     * ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current conf file path
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next conf file path
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    @Override
    public ConfFilePath[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<ConfFilePath> orderByComparator)
            throws NoSuchConfFilePathException
    {
        ConfFilePath confFilePath = findByPrimaryKey(recId);
        Session session = null;
        try
        {
            session = openSession();
            ConfFilePath[] array = new ConfFilePathImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, confFilePath, companyId, orderByComparator, true);
            array[1] = confFilePath;
            array[2] = getByCompanyId_PrevAndNext(session, confFilePath, companyId, orderByComparator, false);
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


    protected ConfFilePath getByCompanyId_PrevAndNext(Session session, ConfFilePath confFilePath, long companyId,
            OrderByComparator<ConfFilePath> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CONFFILEPATH_WHERE);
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
            sb.append(ConfFilePathModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(confFilePath))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ConfFilePath> list = query.list();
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
     * Removes all the conf file paths where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ConfFilePath confFilePath : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(confFilePath);
        }
    }


    /**
     * Returns the number of conf file paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching conf file paths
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
            sb.append(_SQL_COUNT_CONFFILEPATH_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "confFilePath.companyId = ?";


    public ConfFilePathPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("recId", "recid");
        dbColumnNames.put("path", "path_");
        setDBColumnNames(dbColumnNames);
        setModelClass(ConfFilePath.class);
        setModelImplClass(ConfFilePathImpl.class);
        setModelPKClass(long.class);
        setTable(ConfFilePathTable.INSTANCE);
    }


    /**
     * Caches the conf file path in the entity cache if it is enabled.
     *
     * @param confFilePath the conf file path
     */
    @Override
    public void cacheResult(ConfFilePath confFilePath)
    {
        dummyEntityCache.putResult(ConfFilePathImpl.class, confFilePath.getPrimaryKey(), confFilePath);
    }


    /**
     * Caches the conf file paths in the entity cache if it is enabled.
     *
     * @param confFilePaths the conf file paths
     */
    @Override
    public void cacheResult(List<ConfFilePath> confFilePaths)
    {
        for (ConfFilePath confFilePath : confFilePaths)
        {
            if (dummyEntityCache.getResult(ConfFilePathImpl.class, confFilePath.getPrimaryKey()) == null)
            {
                cacheResult(confFilePath);
            }
        }
    }


    /**
     * Clears the cache for all conf file paths.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ConfFilePathImpl.class);
        dummyFinderCache.clearCache(ConfFilePathImpl.class);
    }


    /**
     * Clears the cache for the conf file path.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ConfFilePath confFilePath)
    {
        dummyEntityCache.removeResult(ConfFilePathImpl.class, confFilePath);
    }


    @Override
    public void clearCache(List<ConfFilePath> confFilePaths)
    {
        for (ConfFilePath confFilePath : confFilePaths)
        {
            dummyEntityCache.removeResult(ConfFilePathImpl.class, confFilePath);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ConfFilePathImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ConfFilePathImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new conf file path with the primary key. Does not add the conf file path
     * to the database.
     *
     * @param recId the primary key for the new conf file path
     * @return the new conf file path
     */
    @Override
    public ConfFilePath create(long recId)
    {
        ConfFilePath confFilePath = new ConfFilePathImpl();
        confFilePath.setNew(true);
        confFilePath.setPrimaryKey(recId);
        confFilePath.setCompanyId(CompanyThreadLocal.getCompanyId());
        return confFilePath;
    }


    /**
     * Removes the conf file path with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path that was removed
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    @Override
    public ConfFilePath remove(long recId) throws NoSuchConfFilePathException
    {
        return remove((Serializable) recId);
    }


    /**
     * Removes the conf file path with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the conf file path
     * @return the conf file path that was removed
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    @Override
    public ConfFilePath remove(Serializable primaryKey) throws NoSuchConfFilePathException
    {
        Session session = null;
        try
        {
            session = openSession();
            ConfFilePath confFilePath = (ConfFilePath) session.get(ConfFilePathImpl.class, primaryKey);
            if (confFilePath == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchConfFilePathException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(confFilePath);
        }
        catch (NoSuchConfFilePathException noSuchEntityException)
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
    protected ConfFilePath removeImpl(ConfFilePath confFilePath)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(confFilePath))
            {
                confFilePath = (ConfFilePath) session.get(ConfFilePathImpl.class, confFilePath.getPrimaryKeyObj());
            }
            if (confFilePath != null)
            {
                session.delete(confFilePath);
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
        if (confFilePath != null)
        {
            clearCache(confFilePath);
        }
        return confFilePath;
    }


    @Override
    public ConfFilePath updateImpl(ConfFilePath confFilePath)
    {
        boolean isNew = confFilePath.isNew();
        if (!(confFilePath instanceof ConfFilePathModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(confFilePath.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(confFilePath);
                throw new IllegalArgumentException("Implement ModelWrapper in confFilePath proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ConfFilePath implementation " + confFilePath.getClass());
        }
        ConfFilePathModelImpl confFilePathModelImpl = (ConfFilePathModelImpl) confFilePath;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(confFilePath);
            }
            else
            {
                confFilePath = (ConfFilePath) session.merge(confFilePath);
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
        dummyEntityCache.putResult(ConfFilePathImpl.class, confFilePathModelImpl, false, true);
        if (isNew)
        {
            confFilePath.setNew(false);
        }
        confFilePath.resetOriginalValues();
        return confFilePath;
    }


    /**
     * Returns the conf file path with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the conf file path
     * @return the conf file path
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    @Override
    public ConfFilePath findByPrimaryKey(Serializable primaryKey) throws NoSuchConfFilePathException
    {
        ConfFilePath confFilePath = fetchByPrimaryKey(primaryKey);
        if (confFilePath == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchConfFilePathException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return confFilePath;
    }


    /**
     * Returns the conf file path with the primary key or throws a
     * <code>NoSuchConfFilePathException</code> if it could not be found.
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path
     * @throws NoSuchConfFilePathException if a conf file path with the primary key could
     *             not be found
     */
    @Override
    public ConfFilePath findByPrimaryKey(long recId) throws NoSuchConfFilePathException
    {
        return findByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns the conf file path with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path, or <code>null</code> if a conf file path with the
     *         primary key could not be found
     */
    @Override
    public ConfFilePath fetchByPrimaryKey(long recId)
    {
        return fetchByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns all the conf file paths.
     *
     * @return the conf file paths
     */
    @Override
    public List<ConfFilePath> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the conf file paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @return the range of conf file paths
     */
    @Override
    public List<ConfFilePath> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the conf file paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of conf file paths
     */
    @Override
    public List<ConfFilePath> findAll(int start, int end, OrderByComparator<ConfFilePath> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the conf file paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of conf file paths
     */
    @Override
    public List<ConfFilePath> findAll(int start, int end, OrderByComparator<ConfFilePath> orderByComparator, boolean useFinderCache)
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
        List<ConfFilePath> list = null;
        if (useFinderCache)
        {
            list = (List<ConfFilePath>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CONFFILEPATH);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CONFFILEPATH;
                sql = sql.concat(ConfFilePathModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ConfFilePath>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the conf file paths from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ConfFilePath confFilePath : findAll())
        {
            remove(confFilePath);
        }
    }


    /**
     * Returns the number of conf file paths.
     *
     * @return the number of conf file paths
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
                Query query = session.createQuery(_SQL_COUNT_CONFFILEPATH);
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
        return "recid";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CONFFILEPATH;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ConfFilePathModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the conf file path persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ConfFilePathModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(ConfFilePathImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = asePersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_CONFFILEPATH = "SELECT confFilePath FROM ConfFilePath confFilePath";
    private static final String _SQL_SELECT_CONFFILEPATH_WHERE = "SELECT confFilePath FROM ConfFilePath confFilePath WHERE ";
    private static final String _SQL_COUNT_CONFFILEPATH = "SELECT COUNT(confFilePath) FROM ConfFilePath confFilePath";
    private static final String _SQL_COUNT_CONFFILEPATH_WHERE = "SELECT COUNT(confFilePath) FROM ConfFilePath confFilePath WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "confFilePath.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ConfFilePath exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ConfFilePath exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ConfFilePathPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"recId", "path"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ConfFilePathModelArgumentsResolver implements ArgumentsResolver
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
            ConfFilePathModelImpl confFilePathModelImpl = (ConfFilePathModelImpl) baseModel;
            long columnBitmask = confFilePathModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(confFilePathModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= confFilePathModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(confFilePathModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ConfFilePathImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ConfFilePathTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ConfFilePathModelImpl confFilePathModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = confFilePathModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = confFilePathModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}