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
package com.alepo.se.extension.service.persistence.impl;

import com.alepo.se.extension.exception.NoSuchRoleMappingException;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.model.RoleMappingTable;
import com.alepo.se.extension.model.impl.RoleMappingImpl;
import com.alepo.se.extension.model.impl.RoleMappingModelImpl;
import com.alepo.se.extension.service.persistence.RoleMappingPersistence;
import com.alepo.se.extension.service.persistence.impl.constants.liferayextensionPersistenceConstants;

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
 * The persistence implementation for the role mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RoleMappingPersistence.class, BasePersistence.class})
public class RoleMappingPersistenceImpl extends BasePersistenceImpl<RoleMapping> implements RoleMappingPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RoleMappingUtil</code> to access the role mapping persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RoleMappingImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching role mappings
     */
    @Override
    public List<RoleMapping> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @return the range of matching role mappings
     */
    @Override
    public List<RoleMapping> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching role mappings
     */
    @Override
    public List<RoleMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<RoleMapping> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching role mappings
     */
    @Override
    public List<RoleMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<RoleMapping> orderByComparator,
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
        List<RoleMapping> list = null;
        if (useFinderCache)
        {
            list = (List<RoleMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RoleMapping roleMapping : list)
                {
                    if (companyId != roleMapping.getCompanyId())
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
            sb.append(_SQL_SELECT_ROLEMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RoleMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RoleMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching role mapping
     * @throws NoSuchRoleMappingException if a matching role mapping could not be found
     */
    @Override
    public RoleMapping findByCompanyId_First(long companyId, OrderByComparator<RoleMapping> orderByComparator) throws NoSuchRoleMappingException
    {
        RoleMapping roleMapping = fetchByCompanyId_First(companyId, orderByComparator);
        if (roleMapping != null)
        {
            return roleMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRoleMappingException(sb.toString());
    }


    /**
     * Returns the first role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching role mapping, or <code>null</code> if a matching role
     *         mapping could not be found
     */
    @Override
    public RoleMapping fetchByCompanyId_First(long companyId, OrderByComparator<RoleMapping> orderByComparator)
    {
        List<RoleMapping> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching role mapping
     * @throws NoSuchRoleMappingException if a matching role mapping could not be found
     */
    @Override
    public RoleMapping findByCompanyId_Last(long companyId, OrderByComparator<RoleMapping> orderByComparator) throws NoSuchRoleMappingException
    {
        RoleMapping roleMapping = fetchByCompanyId_Last(companyId, orderByComparator);
        if (roleMapping != null)
        {
            return roleMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRoleMappingException(sb.toString());
    }


    /**
     * Returns the last role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching role mapping, or <code>null</code> if a matching role
     *         mapping could not be found
     */
    @Override
    public RoleMapping fetchByCompanyId_Last(long companyId, OrderByComparator<RoleMapping> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RoleMapping> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the role mappings before and after the current role mapping in the ordered
     * set where companyId = &#63;.
     *
     * @param mappingIndex the primary key of the current role mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next role mapping
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    @Override
    public RoleMapping[] findByCompanyId_PrevAndNext(long mappingIndex, long companyId, OrderByComparator<RoleMapping> orderByComparator)
            throws NoSuchRoleMappingException
    {
        RoleMapping roleMapping = findByPrimaryKey(mappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            RoleMapping[] array = new RoleMappingImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, roleMapping, companyId, orderByComparator, true);
            array[1] = roleMapping;
            array[2] = getByCompanyId_PrevAndNext(session, roleMapping, companyId, orderByComparator, false);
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


    protected RoleMapping getByCompanyId_PrevAndNext(Session session, RoleMapping roleMapping, long companyId,
            OrderByComparator<RoleMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ROLEMAPPING_WHERE);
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
            sb.append(RoleMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(roleMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RoleMapping> list = query.list();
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
     * Removes all the role mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RoleMapping roleMapping : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(roleMapping);
        }
    }


    /**
     * Returns the number of role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching role mappings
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
            sb.append(_SQL_COUNT_ROLEMAPPING_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "roleMapping.companyId = ?";


    public RoleMappingPersistenceImpl()
    {
        setModelClass(RoleMapping.class);
        setModelImplClass(RoleMappingImpl.class);
        setModelPKClass(long.class);
        setTable(RoleMappingTable.INSTANCE);
    }


    /**
     * Caches the role mapping in the entity cache if it is enabled.
     *
     * @param roleMapping the role mapping
     */
    @Override
    public void cacheResult(RoleMapping roleMapping)
    {
        entityCache.putResult(RoleMappingImpl.class, roleMapping.getPrimaryKey(), roleMapping);
    }


    /**
     * Caches the role mappings in the entity cache if it is enabled.
     *
     * @param roleMappings the role mappings
     */
    @Override
    public void cacheResult(List<RoleMapping> roleMappings)
    {
        for (RoleMapping roleMapping : roleMappings)
        {
            if (entityCache.getResult(RoleMappingImpl.class, roleMapping.getPrimaryKey()) == null)
            {
                cacheResult(roleMapping);
            }
        }
    }


    /**
     * Clears the cache for all role mappings.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(RoleMappingImpl.class);
        finderCache.clearCache(RoleMappingImpl.class);
    }


    /**
     * Clears the cache for the role mapping.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RoleMapping roleMapping)
    {
        entityCache.removeResult(RoleMappingImpl.class, roleMapping);
    }


    @Override
    public void clearCache(List<RoleMapping> roleMappings)
    {
        for (RoleMapping roleMapping : roleMappings)
        {
            entityCache.removeResult(RoleMappingImpl.class, roleMapping);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(RoleMappingImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(RoleMappingImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new role mapping with the primary key. Does not add the role mapping to
     * the database.
     *
     * @param mappingIndex the primary key for the new role mapping
     * @return the new role mapping
     */
    @Override
    public RoleMapping create(long mappingIndex)
    {
        RoleMapping roleMapping = new RoleMappingImpl();
        roleMapping.setNew(true);
        roleMapping.setPrimaryKey(mappingIndex);
        roleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return roleMapping;
    }


    /**
     * Removes the role mapping with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping that was removed
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    @Override
    public RoleMapping remove(long mappingIndex) throws NoSuchRoleMappingException
    {
        return remove((Serializable) mappingIndex);
    }


    /**
     * Removes the role mapping with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the role mapping
     * @return the role mapping that was removed
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    @Override
    public RoleMapping remove(Serializable primaryKey) throws NoSuchRoleMappingException
    {
        Session session = null;
        try
        {
            session = openSession();
            RoleMapping roleMapping = (RoleMapping) session.get(RoleMappingImpl.class, primaryKey);
            if (roleMapping == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRoleMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(roleMapping);
        }
        catch (NoSuchRoleMappingException noSuchEntityException)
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
    protected RoleMapping removeImpl(RoleMapping roleMapping)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(roleMapping))
            {
                roleMapping = (RoleMapping) session.get(RoleMappingImpl.class, roleMapping.getPrimaryKeyObj());
            }
            if (roleMapping != null)
            {
                session.delete(roleMapping);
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
        if (roleMapping != null)
        {
            clearCache(roleMapping);
        }
        return roleMapping;
    }


    @Override
    public RoleMapping updateImpl(RoleMapping roleMapping)
    {
        boolean isNew = roleMapping.isNew();
        if (!(roleMapping instanceof RoleMappingModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(roleMapping.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(roleMapping);
                throw new IllegalArgumentException("Implement ModelWrapper in roleMapping proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom RoleMapping implementation " + roleMapping.getClass());
        }
        RoleMappingModelImpl roleMappingModelImpl = (RoleMappingModelImpl) roleMapping;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(roleMapping);
            }
            else
            {
                roleMapping = (RoleMapping) session.merge(roleMapping);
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
        entityCache.putResult(RoleMappingImpl.class, roleMappingModelImpl, false, true);
        if (isNew)
        {
            roleMapping.setNew(false);
        }
        roleMapping.resetOriginalValues();
        return roleMapping;
    }


    /**
     * Returns the role mapping with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the role mapping
     * @return the role mapping
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    @Override
    public RoleMapping findByPrimaryKey(Serializable primaryKey) throws NoSuchRoleMappingException
    {
        RoleMapping roleMapping = fetchByPrimaryKey(primaryKey);
        if (roleMapping == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRoleMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return roleMapping;
    }


    /**
     * Returns the role mapping with the primary key or throws a
     * <code>NoSuchRoleMappingException</code> if it could not be found.
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    @Override
    public RoleMapping findByPrimaryKey(long mappingIndex) throws NoSuchRoleMappingException
    {
        return findByPrimaryKey((Serializable) mappingIndex);
    }


    /**
     * Returns the role mapping with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping, or <code>null</code> if a role mapping with the primary
     *         key could not be found
     */
    @Override
    public RoleMapping fetchByPrimaryKey(long mappingIndex)
    {
        return fetchByPrimaryKey((Serializable) mappingIndex);
    }


    /**
     * Returns all the role mappings.
     *
     * @return the role mappings
     */
    @Override
    public List<RoleMapping> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @return the range of role mappings
     */
    @Override
    public List<RoleMapping> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of role mappings
     */
    @Override
    public List<RoleMapping> findAll(int start, int end, OrderByComparator<RoleMapping> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of role mappings
     */
    @Override
    public List<RoleMapping> findAll(int start, int end, OrderByComparator<RoleMapping> orderByComparator, boolean useFinderCache)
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
        List<RoleMapping> list = null;
        if (useFinderCache)
        {
            list = (List<RoleMapping>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ROLEMAPPING);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ROLEMAPPING;
                sql = sql.concat(RoleMappingModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RoleMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the role mappings from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RoleMapping roleMapping : findAll())
        {
            remove(roleMapping);
        }
    }


    /**
     * Returns the number of role mappings.
     *
     * @return the number of role mappings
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
                Query query = session.createQuery(_SQL_COUNT_ROLEMAPPING);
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
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "mappingIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ROLEMAPPING;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RoleMappingModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the role mapping persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new RoleMappingModelArgumentsResolver(),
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
        entityCache.removeCache(RoleMappingImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_ROLEMAPPING = "SELECT roleMapping FROM RoleMapping roleMapping";
    private static final String _SQL_SELECT_ROLEMAPPING_WHERE = "SELECT roleMapping FROM RoleMapping roleMapping WHERE ";
    private static final String _SQL_COUNT_ROLEMAPPING = "SELECT COUNT(roleMapping) FROM RoleMapping roleMapping";
    private static final String _SQL_COUNT_ROLEMAPPING_WHERE = "SELECT COUNT(roleMapping) FROM RoleMapping roleMapping WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "roleMapping.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RoleMapping exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RoleMapping exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RoleMappingPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RoleMappingModelArgumentsResolver implements ArgumentsResolver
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
            RoleMappingModelImpl roleMappingModelImpl = (RoleMappingModelImpl) baseModel;
            long columnBitmask = roleMappingModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(roleMappingModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= roleMappingModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(roleMappingModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RoleMappingImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RoleMappingTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RoleMappingModelImpl roleMappingModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = roleMappingModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = roleMappingModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}