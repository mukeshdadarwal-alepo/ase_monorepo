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

import com.alepo.se.crm.tt.exception.NoSuchEntityLocksException;
import com.alepo.se.crm.tt.model.EntityLocks;
import com.alepo.se.crm.tt.model.EntityLocksTable;
import com.alepo.se.crm.tt.model.impl.EntityLocksImpl;
import com.alepo.se.crm.tt.model.impl.EntityLocksModelImpl;
import com.alepo.se.crm.tt.service.persistence.EntityLocksPersistence;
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
 * The persistence implementation for the entity locks service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EntityLocksPersistence.class, BasePersistence.class})
public class EntityLocksPersistenceImpl extends BasePersistenceImpl<EntityLocks> implements EntityLocksPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EntityLocksUtil</code> to access the entity locks persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EntityLocksImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the entity lockses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching entity lockses
     */
    @Override
    public List<EntityLocks> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the entity lockses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @return the range of matching entity lockses
     */
    @Override
    public List<EntityLocks> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the entity lockses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching entity lockses
     */
    @Override
    public List<EntityLocks> findByCompanyId(long companyId, int start, int end, OrderByComparator<EntityLocks> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the entity lockses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching entity lockses
     */
    @Override
    public List<EntityLocks> findByCompanyId(long companyId, int start, int end, OrderByComparator<EntityLocks> orderByComparator,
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
        List<EntityLocks> list = null;
        if (useFinderCache)
        {
            list = (List<EntityLocks>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (EntityLocks entityLocks : list)
                {
                    if (companyId != entityLocks.getCompanyId())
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
            sb.append(_SQL_SELECT_ENTITYLOCKS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(EntityLocksModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<EntityLocks>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching entity locks
     * @throws NoSuchEntityLocksException if a matching entity locks could not be found
     */
    @Override
    public EntityLocks findByCompanyId_First(long companyId, OrderByComparator<EntityLocks> orderByComparator) throws NoSuchEntityLocksException
    {
        EntityLocks entityLocks = fetchByCompanyId_First(companyId, orderByComparator);
        if (entityLocks != null)
        {
            return entityLocks;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEntityLocksException(sb.toString());
    }


    /**
     * Returns the first entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching entity locks, or <code>null</code> if a matching entity
     *         locks could not be found
     */
    @Override
    public EntityLocks fetchByCompanyId_First(long companyId, OrderByComparator<EntityLocks> orderByComparator)
    {
        List<EntityLocks> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching entity locks
     * @throws NoSuchEntityLocksException if a matching entity locks could not be found
     */
    @Override
    public EntityLocks findByCompanyId_Last(long companyId, OrderByComparator<EntityLocks> orderByComparator) throws NoSuchEntityLocksException
    {
        EntityLocks entityLocks = fetchByCompanyId_Last(companyId, orderByComparator);
        if (entityLocks != null)
        {
            return entityLocks;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEntityLocksException(sb.toString());
    }


    /**
     * Returns the last entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching entity locks, or <code>null</code> if a matching entity
     *         locks could not be found
     */
    @Override
    public EntityLocks fetchByCompanyId_Last(long companyId, OrderByComparator<EntityLocks> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<EntityLocks> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the entity lockses before and after the current entity locks in the ordered
     * set where companyId = &#63;.
     *
     * @param lockIndex the primary key of the current entity locks
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next entity locks
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    @Override
    public EntityLocks[] findByCompanyId_PrevAndNext(long lockIndex, long companyId, OrderByComparator<EntityLocks> orderByComparator)
            throws NoSuchEntityLocksException
    {
        EntityLocks entityLocks = findByPrimaryKey(lockIndex);
        Session session = null;
        try
        {
            session = openSession();
            EntityLocks[] array = new EntityLocksImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, entityLocks, companyId, orderByComparator, true);
            array[1] = entityLocks;
            array[2] = getByCompanyId_PrevAndNext(session, entityLocks, companyId, orderByComparator, false);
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


    protected EntityLocks getByCompanyId_PrevAndNext(Session session, EntityLocks entityLocks, long companyId,
            OrderByComparator<EntityLocks> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ENTITYLOCKS_WHERE);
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
            sb.append(EntityLocksModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(entityLocks))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<EntityLocks> list = query.list();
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
     * Removes all the entity lockses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (EntityLocks entityLocks : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(entityLocks);
        }
    }


    /**
     * Returns the number of entity lockses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching entity lockses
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
            sb.append(_SQL_COUNT_ENTITYLOCKS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "entityLocks.companyId = ?";


    public EntityLocksPersistenceImpl()
    {
        setModelClass(EntityLocks.class);
        setModelImplClass(EntityLocksImpl.class);
        setModelPKClass(long.class);
        setTable(EntityLocksTable.INSTANCE);
    }


    /**
     * Caches the entity locks in the entity cache if it is enabled.
     *
     * @param entityLocks the entity locks
     */
    @Override
    public void cacheResult(EntityLocks entityLocks)
    {
        dummyEntityCache.putResult(EntityLocksImpl.class, entityLocks.getPrimaryKey(), entityLocks);
    }


    /**
     * Caches the entity lockses in the entity cache if it is enabled.
     *
     * @param entityLockses the entity lockses
     */
    @Override
    public void cacheResult(List<EntityLocks> entityLockses)
    {
        for (EntityLocks entityLocks : entityLockses)
        {
            if (dummyEntityCache.getResult(EntityLocksImpl.class, entityLocks.getPrimaryKey()) == null)
            {
                cacheResult(entityLocks);
            }
        }
    }


    /**
     * Clears the cache for all entity lockses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(EntityLocksImpl.class);
        dummyFinderCache.clearCache(EntityLocksImpl.class);
    }


    /**
     * Clears the cache for the entity locks.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EntityLocks entityLocks)
    {
        dummyEntityCache.removeResult(EntityLocksImpl.class, entityLocks);
    }


    @Override
    public void clearCache(List<EntityLocks> entityLockses)
    {
        for (EntityLocks entityLocks : entityLockses)
        {
            dummyEntityCache.removeResult(EntityLocksImpl.class, entityLocks);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(EntityLocksImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(EntityLocksImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new entity locks with the primary key. Does not add the entity locks to
     * the database.
     *
     * @param lockIndex the primary key for the new entity locks
     * @return the new entity locks
     */
    @Override
    public EntityLocks create(long lockIndex)
    {
        EntityLocks entityLocks = new EntityLocksImpl();
        entityLocks.setNew(true);
        entityLocks.setPrimaryKey(lockIndex);
        entityLocks.setCompanyId(CompanyThreadLocal.getCompanyId());
        return entityLocks;
    }


    /**
     * Removes the entity locks with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks that was removed
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    @Override
    public EntityLocks remove(long lockIndex) throws NoSuchEntityLocksException
    {
        return remove((Serializable) lockIndex);
    }


    /**
     * Removes the entity locks with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the entity locks
     * @return the entity locks that was removed
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    @Override
    public EntityLocks remove(Serializable primaryKey) throws NoSuchEntityLocksException
    {
        Session session = null;
        try
        {
            session = openSession();
            EntityLocks entityLocks = (EntityLocks) session.get(EntityLocksImpl.class, primaryKey);
            if (entityLocks == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEntityLocksException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(entityLocks);
        }
        catch (NoSuchEntityLocksException noSuchEntityException)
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
    protected EntityLocks removeImpl(EntityLocks entityLocks)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(entityLocks))
            {
                entityLocks = (EntityLocks) session.get(EntityLocksImpl.class, entityLocks.getPrimaryKeyObj());
            }
            if (entityLocks != null)
            {
                session.delete(entityLocks);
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
        if (entityLocks != null)
        {
            clearCache(entityLocks);
        }
        return entityLocks;
    }


    @Override
    public EntityLocks updateImpl(EntityLocks entityLocks)
    {
        boolean isNew = entityLocks.isNew();
        if (!(entityLocks instanceof EntityLocksModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(entityLocks.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(entityLocks);
                throw new IllegalArgumentException("Implement ModelWrapper in entityLocks proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom EntityLocks implementation " + entityLocks.getClass());
        }
        EntityLocksModelImpl entityLocksModelImpl = (EntityLocksModelImpl) entityLocks;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(entityLocks);
            }
            else
            {
                entityLocks = (EntityLocks) session.merge(entityLocks);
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
        dummyEntityCache.putResult(EntityLocksImpl.class, entityLocksModelImpl, false, true);
        if (isNew)
        {
            entityLocks.setNew(false);
        }
        entityLocks.resetOriginalValues();
        return entityLocks;
    }


    /**
     * Returns the entity locks with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the entity locks
     * @return the entity locks
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    @Override
    public EntityLocks findByPrimaryKey(Serializable primaryKey) throws NoSuchEntityLocksException
    {
        EntityLocks entityLocks = fetchByPrimaryKey(primaryKey);
        if (entityLocks == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEntityLocksException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return entityLocks;
    }


    /**
     * Returns the entity locks with the primary key or throws a
     * <code>NoSuchEntityLocksException</code> if it could not be found.
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    @Override
    public EntityLocks findByPrimaryKey(long lockIndex) throws NoSuchEntityLocksException
    {
        return findByPrimaryKey((Serializable) lockIndex);
    }


    /**
     * Returns the entity locks with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks, or <code>null</code> if a entity locks with the primary
     *         key could not be found
     */
    @Override
    public EntityLocks fetchByPrimaryKey(long lockIndex)
    {
        return fetchByPrimaryKey((Serializable) lockIndex);
    }


    /**
     * Returns all the entity lockses.
     *
     * @return the entity lockses
     */
    @Override
    public List<EntityLocks> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the entity lockses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @return the range of entity lockses
     */
    @Override
    public List<EntityLocks> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the entity lockses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of entity lockses
     */
    @Override
    public List<EntityLocks> findAll(int start, int end, OrderByComparator<EntityLocks> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the entity lockses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of entity lockses
     */
    @Override
    public List<EntityLocks> findAll(int start, int end, OrderByComparator<EntityLocks> orderByComparator, boolean useFinderCache)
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
        List<EntityLocks> list = null;
        if (useFinderCache)
        {
            list = (List<EntityLocks>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ENTITYLOCKS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ENTITYLOCKS;
                sql = sql.concat(EntityLocksModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EntityLocks>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the entity lockses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EntityLocks entityLocks : findAll())
        {
            remove(entityLocks);
        }
    }


    /**
     * Returns the number of entity lockses.
     *
     * @return the number of entity lockses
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
                Query query = session.createQuery(_SQL_COUNT_ENTITYLOCKS);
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
        return "lockIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ENTITYLOCKS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EntityLocksModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the entity locks persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EntityLocksModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(EntityLocksImpl.class.getName());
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
    private static final String _SQL_SELECT_ENTITYLOCKS = "SELECT entityLocks FROM EntityLocks entityLocks";
    private static final String _SQL_SELECT_ENTITYLOCKS_WHERE = "SELECT entityLocks FROM EntityLocks entityLocks WHERE ";
    private static final String _SQL_COUNT_ENTITYLOCKS = "SELECT COUNT(entityLocks) FROM EntityLocks entityLocks";
    private static final String _SQL_COUNT_ENTITYLOCKS_WHERE = "SELECT COUNT(entityLocks) FROM EntityLocks entityLocks WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "entityLocks.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EntityLocks exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No EntityLocks exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(EntityLocksPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EntityLocksModelArgumentsResolver implements ArgumentsResolver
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
            EntityLocksModelImpl entityLocksModelImpl = (EntityLocksModelImpl) baseModel;
            long columnBitmask = entityLocksModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(entityLocksModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= entityLocksModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(entityLocksModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EntityLocksImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EntityLocksTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EntityLocksModelImpl entityLocksModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = entityLocksModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = entityLocksModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}