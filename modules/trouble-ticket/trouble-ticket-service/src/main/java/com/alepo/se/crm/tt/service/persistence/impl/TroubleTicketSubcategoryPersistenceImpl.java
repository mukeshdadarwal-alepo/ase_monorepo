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

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategoryTable;
import com.alepo.se.crm.tt.model.impl.TroubleTicketSubcategoryImpl;
import com.alepo.se.crm.tt.model.impl.TroubleTicketSubcategoryModelImpl;
import com.alepo.se.crm.tt.service.persistence.TroubleTicketSubcategoryPersistence;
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
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the trouble ticket subcategory service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TroubleTicketSubcategoryPersistence.class, BasePersistence.class})
public class TroubleTicketSubcategoryPersistenceImpl extends BasePersistenceImpl<TroubleTicketSubcategory>
        implements
            TroubleTicketSubcategoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TroubleTicketSubcategoryUtil</code> to access the trouble ticket subcategory
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TroubleTicketSubcategoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByTroubleTicketSubcategoryNameAndCategoryIndex;
    private FinderPath _finderPathCountByTroubleTicketSubcategoryNameAndCategoryIndex;


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; or throws a
     * <code>NoSuchTroubleTicketSubcategoryException</code> if it could not be found.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @return the matching trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a matching trouble ticket
     *             subcategory could not be found
     */
    @Override
    public TroubleTicketSubcategory findByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex)
            throws NoSuchTroubleTicketSubcategoryException
    {
        TroubleTicketSubcategory troubleTicketSubcategory = fetchByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex);
        if (troubleTicketSubcategory == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("ttSubcategoryName=");
            sb.append(ttSubcategoryName);
            sb.append(", ttCategoryIndex=");
            sb.append(ttCategoryIndex);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchTroubleTicketSubcategoryException(sb.toString());
        }
        return troubleTicketSubcategory;
    }


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @return the matching trouble ticket subcategory, or <code>null</code> if a matching
     *         trouble ticket subcategory could not be found
     */
    @Override
    public TroubleTicketSubcategory fetchByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex)
    {
        return fetchByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex, true);
    }


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param useFinderCache whether to use the finder cache
     * @return the matching trouble ticket subcategory, or <code>null</code> if a matching
     *         trouble ticket subcategory could not be found
     */
    @Override
    public TroubleTicketSubcategory fetchByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            boolean useFinderCache)
    {
        ttSubcategoryName = Objects.toString(ttSubcategoryName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{ttSubcategoryName, ttCategoryIndex};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByTroubleTicketSubcategoryNameAndCategoryIndex, finderArgs);
        }
        if (result instanceof TroubleTicketSubcategory)
        {
            TroubleTicketSubcategory troubleTicketSubcategory = (TroubleTicketSubcategory) result;
            if (!Objects.equals(ttSubcategoryName, troubleTicketSubcategory.getTtSubcategoryName())
                    || (ttCategoryIndex != troubleTicketSubcategory.getTtCategoryIndex()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_TROUBLETICKETSUBCATEGORY_WHERE);
            boolean bindTtSubcategoryName = false;
            if (ttSubcategoryName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTSUBCATEGORYNAME_3);
            }
            else
            {
                bindTtSubcategoryName = true;
                sb.append(_FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTSUBCATEGORYNAME_2);
            }
            sb.append(_FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTCATEGORYINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTtSubcategoryName)
                {
                    queryPos.add(ttSubcategoryName);
                }
                queryPos.add(ttCategoryIndex);
                List<TroubleTicketSubcategory> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByTroubleTicketSubcategoryNameAndCategoryIndex, finderArgs, list);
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
                                finderArgs = new Object[]{ttSubcategoryName, ttCategoryIndex};
                            }
                            _log.warn(
                                    "TroubleTicketSubcategoryPersistenceImpl.fetchByTroubleTicketSubcategoryNameAndCategoryIndex(String, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    TroubleTicketSubcategory troubleTicketSubcategory = list.get(0);
                    result = troubleTicketSubcategory;
                    cacheResult(troubleTicketSubcategory);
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
            return (TroubleTicketSubcategory) result;
        }
    }


    /**
     * Removes the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; from the database.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @return the trouble ticket subcategory that was removed
     */
    @Override
    public TroubleTicketSubcategory removeByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex)
            throws NoSuchTroubleTicketSubcategoryException
    {
        TroubleTicketSubcategory troubleTicketSubcategory = findByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex);
        return remove(troubleTicketSubcategory);
    }


    /**
     * Returns the number of trouble ticket subcategories where ttSubcategoryName = &#63;
     * and ttCategoryIndex = &#63;.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @return the number of matching trouble ticket subcategories
     */
    @Override
    public int countByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex)
    {
        ttSubcategoryName = Objects.toString(ttSubcategoryName, "");
        FinderPath finderPath = _finderPathCountByTroubleTicketSubcategoryNameAndCategoryIndex;
        Object[] finderArgs = new Object[]{ttSubcategoryName, ttCategoryIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TROUBLETICKETSUBCATEGORY_WHERE);
            boolean bindTtSubcategoryName = false;
            if (ttSubcategoryName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTSUBCATEGORYNAME_3);
            }
            else
            {
                bindTtSubcategoryName = true;
                sb.append(_FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTSUBCATEGORYNAME_2);
            }
            sb.append(_FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTCATEGORYINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindTtSubcategoryName)
                {
                    queryPos.add(ttSubcategoryName);
                }
                queryPos.add(ttCategoryIndex);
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

    private static final String _FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTSUBCATEGORYNAME_2 = "troubleTicketSubcategory.ttSubcategoryName = ? AND ";
    private static final String _FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTSUBCATEGORYNAME_3 = "(troubleTicketSubcategory.ttSubcategoryName IS NULL OR troubleTicketSubcategory.ttSubcategoryName = '') AND ";
    private static final String _FINDER_COLUMN_TROUBLETICKETSUBCATEGORYNAMEANDCATEGORYINDEX_TTCATEGORYINDEX_2 = "troubleTicketSubcategory.ttCategoryIndex = ?";


    public TroubleTicketSubcategoryPersistenceImpl()
    {
        setModelClass(TroubleTicketSubcategory.class);
        setModelImplClass(TroubleTicketSubcategoryImpl.class);
        setModelPKClass(long.class);
        setTable(TroubleTicketSubcategoryTable.INSTANCE);
    }


    /**
     * Caches the trouble ticket subcategory in the entity cache if it is enabled.
     *
     * @param troubleTicketSubcategory the trouble ticket subcategory
     */
    @Override
    public void cacheResult(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        dummyEntityCache.putResult(TroubleTicketSubcategoryImpl.class, troubleTicketSubcategory.getPrimaryKey(), troubleTicketSubcategory);
        dummyFinderCache.putResult(_finderPathFetchByTroubleTicketSubcategoryNameAndCategoryIndex,
                new Object[]{troubleTicketSubcategory.getTtSubcategoryName(), troubleTicketSubcategory.getTtCategoryIndex()},
                troubleTicketSubcategory);
    }


    /**
     * Caches the trouble ticket subcategories in the entity cache if it is enabled.
     *
     * @param troubleTicketSubcategories the trouble ticket subcategories
     */
    @Override
    public void cacheResult(List<TroubleTicketSubcategory> troubleTicketSubcategories)
    {
        for (TroubleTicketSubcategory troubleTicketSubcategory : troubleTicketSubcategories)
        {
            if (dummyEntityCache.getResult(TroubleTicketSubcategoryImpl.class, troubleTicketSubcategory.getPrimaryKey()) == null)
            {
                cacheResult(troubleTicketSubcategory);
            }
        }
    }


    /**
     * Clears the cache for all trouble ticket subcategories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TroubleTicketSubcategoryImpl.class);
        dummyFinderCache.clearCache(TroubleTicketSubcategoryImpl.class);
    }


    /**
     * Clears the cache for the trouble ticket subcategory.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        dummyEntityCache.removeResult(TroubleTicketSubcategoryImpl.class, troubleTicketSubcategory);
    }


    @Override
    public void clearCache(List<TroubleTicketSubcategory> troubleTicketSubcategories)
    {
        for (TroubleTicketSubcategory troubleTicketSubcategory : troubleTicketSubcategories)
        {
            dummyEntityCache.removeResult(TroubleTicketSubcategoryImpl.class, troubleTicketSubcategory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TroubleTicketSubcategoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TroubleTicketSubcategoryImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(TroubleTicketSubcategoryModelImpl troubleTicketSubcategoryModelImpl)
    {
        Object[] args = new Object[]{troubleTicketSubcategoryModelImpl.getTtSubcategoryName(),
                troubleTicketSubcategoryModelImpl.getTtCategoryIndex()};
        dummyFinderCache.putResult(_finderPathCountByTroubleTicketSubcategoryNameAndCategoryIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByTroubleTicketSubcategoryNameAndCategoryIndex, args, troubleTicketSubcategoryModelImpl);
    }


    /**
     * Creates a new trouble ticket subcategory with the primary key. Does not add the
     * trouble ticket subcategory to the database.
     *
     * @param ttSubcategoryIndex the primary key for the new trouble ticket subcategory
     * @return the new trouble ticket subcategory
     */
    @Override
    public TroubleTicketSubcategory create(long ttSubcategoryIndex)
    {
        TroubleTicketSubcategory troubleTicketSubcategory = new TroubleTicketSubcategoryImpl();
        troubleTicketSubcategory.setNew(true);
        troubleTicketSubcategory.setPrimaryKey(ttSubcategoryIndex);
        return troubleTicketSubcategory;
    }


    /**
     * Removes the trouble ticket subcategory with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory that was removed
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    @Override
    public TroubleTicketSubcategory remove(long ttSubcategoryIndex) throws NoSuchTroubleTicketSubcategoryException
    {
        return remove((Serializable) ttSubcategoryIndex);
    }


    /**
     * Removes the trouble ticket subcategory with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory that was removed
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    @Override
    public TroubleTicketSubcategory remove(Serializable primaryKey) throws NoSuchTroubleTicketSubcategoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketSubcategory troubleTicketSubcategory = (TroubleTicketSubcategory) session.get(TroubleTicketSubcategoryImpl.class,
                    primaryKey);
            if (troubleTicketSubcategory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTroubleTicketSubcategoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(troubleTicketSubcategory);
        }
        catch (NoSuchTroubleTicketSubcategoryException noSuchEntityException)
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
    protected TroubleTicketSubcategory removeImpl(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(troubleTicketSubcategory))
            {
                troubleTicketSubcategory = (TroubleTicketSubcategory) session.get(TroubleTicketSubcategoryImpl.class,
                        troubleTicketSubcategory.getPrimaryKeyObj());
            }
            if (troubleTicketSubcategory != null)
            {
                session.delete(troubleTicketSubcategory);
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
        if (troubleTicketSubcategory != null)
        {
            clearCache(troubleTicketSubcategory);
        }
        return troubleTicketSubcategory;
    }


    @Override
    public TroubleTicketSubcategory updateImpl(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        boolean isNew = troubleTicketSubcategory.isNew();
        if (!(troubleTicketSubcategory instanceof TroubleTicketSubcategoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(troubleTicketSubcategory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(troubleTicketSubcategory);
                throw new IllegalArgumentException("Implement ModelWrapper in troubleTicketSubcategory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom TroubleTicketSubcategory implementation " + troubleTicketSubcategory.getClass());
        }
        TroubleTicketSubcategoryModelImpl troubleTicketSubcategoryModelImpl = (TroubleTicketSubcategoryModelImpl) troubleTicketSubcategory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(troubleTicketSubcategory);
            }
            else
            {
                troubleTicketSubcategory = (TroubleTicketSubcategory) session.merge(troubleTicketSubcategory);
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
        dummyEntityCache.putResult(TroubleTicketSubcategoryImpl.class, troubleTicketSubcategoryModelImpl, false, true);
        cacheUniqueFindersCache(troubleTicketSubcategoryModelImpl);
        if (isNew)
        {
            troubleTicketSubcategory.setNew(false);
        }
        troubleTicketSubcategory.resetOriginalValues();
        return troubleTicketSubcategory;
    }


    /**
     * Returns the trouble ticket subcategory with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    @Override
    public TroubleTicketSubcategory findByPrimaryKey(Serializable primaryKey) throws NoSuchTroubleTicketSubcategoryException
    {
        TroubleTicketSubcategory troubleTicketSubcategory = fetchByPrimaryKey(primaryKey);
        if (troubleTicketSubcategory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTroubleTicketSubcategoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return troubleTicketSubcategory;
    }


    /**
     * Returns the trouble ticket subcategory with the primary key or throws a
     * <code>NoSuchTroubleTicketSubcategoryException</code> if it could not be found.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    @Override
    public TroubleTicketSubcategory findByPrimaryKey(long ttSubcategoryIndex) throws NoSuchTroubleTicketSubcategoryException
    {
        return findByPrimaryKey((Serializable) ttSubcategoryIndex);
    }


    /**
     * Returns the trouble ticket subcategory with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory, or <code>null</code> if a trouble ticket
     *         subcategory with the primary key could not be found
     */
    @Override
    public TroubleTicketSubcategory fetchByPrimaryKey(long ttSubcategoryIndex)
    {
        return fetchByPrimaryKey((Serializable) ttSubcategoryIndex);
    }


    /**
     * Returns all the trouble ticket subcategories.
     *
     * @return the trouble ticket subcategories
     */
    @Override
    public List<TroubleTicketSubcategory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticket subcategories.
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @return the range of trouble ticket subcategories
     */
    @Override
    public List<TroubleTicketSubcategory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticket subcategories.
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket subcategories
     */
    @Override
    public List<TroubleTicketSubcategory> findAll(int start, int end, OrderByComparator<TroubleTicketSubcategory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticket subcategories.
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket subcategories
     */
    @Override
    public List<TroubleTicketSubcategory> findAll(int start, int end, OrderByComparator<TroubleTicketSubcategory> orderByComparator,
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
        List<TroubleTicketSubcategory> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketSubcategory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TROUBLETICKETSUBCATEGORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TROUBLETICKETSUBCATEGORY;
                sql = sql.concat(TroubleTicketSubcategoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TroubleTicketSubcategory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the trouble ticket subcategories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TroubleTicketSubcategory troubleTicketSubcategory : findAll())
        {
            remove(troubleTicketSubcategory);
        }
    }


    /**
     * Returns the number of trouble ticket subcategories.
     *
     * @return the number of trouble ticket subcategories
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
                Query query = session.createQuery(_SQL_COUNT_TROUBLETICKETSUBCATEGORY);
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
        return "ttSubcategoryIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TROUBLETICKETSUBCATEGORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TroubleTicketSubcategoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the trouble ticket subcategory persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new TroubleTicketSubcategoryModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByTroubleTicketSubcategoryNameAndCategoryIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchByTroubleTicketSubcategoryNameAndCategoryIndex", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"ttSubcategoryName", "ttCategoryIndex"}, true);
        _finderPathCountByTroubleTicketSubcategoryNameAndCategoryIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByTroubleTicketSubcategoryNameAndCategoryIndex", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"ttSubcategoryName", "ttCategoryIndex"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(TroubleTicketSubcategoryImpl.class.getName());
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
    private static final String _SQL_SELECT_TROUBLETICKETSUBCATEGORY = "SELECT troubleTicketSubcategory FROM TroubleTicketSubcategory troubleTicketSubcategory";
    private static final String _SQL_SELECT_TROUBLETICKETSUBCATEGORY_WHERE = "SELECT troubleTicketSubcategory FROM TroubleTicketSubcategory troubleTicketSubcategory WHERE ";
    private static final String _SQL_COUNT_TROUBLETICKETSUBCATEGORY = "SELECT COUNT(troubleTicketSubcategory) FROM TroubleTicketSubcategory troubleTicketSubcategory";
    private static final String _SQL_COUNT_TROUBLETICKETSUBCATEGORY_WHERE = "SELECT COUNT(troubleTicketSubcategory) FROM TroubleTicketSubcategory troubleTicketSubcategory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "troubleTicketSubcategory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TroubleTicketSubcategory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TroubleTicketSubcategory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TroubleTicketSubcategoryPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TroubleTicketSubcategoryModelArgumentsResolver implements ArgumentsResolver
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
            TroubleTicketSubcategoryModelImpl troubleTicketSubcategoryModelImpl = (TroubleTicketSubcategoryModelImpl) baseModel;
            long columnBitmask = troubleTicketSubcategoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(troubleTicketSubcategoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= troubleTicketSubcategoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(troubleTicketSubcategoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TroubleTicketSubcategoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TroubleTicketSubcategoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TroubleTicketSubcategoryModelImpl troubleTicketSubcategoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = troubleTicketSubcategoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = troubleTicketSubcategoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}