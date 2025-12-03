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

import com.alepo.se.administrator.exception.NoSuchServerNodeException;
import com.alepo.se.administrator.model.ServerNode;
import com.alepo.se.administrator.model.ServerNodeTable;
import com.alepo.se.administrator.model.impl.ServerNodeImpl;
import com.alepo.se.administrator.model.impl.ServerNodeModelImpl;
import com.alepo.se.administrator.service.persistence.ServerNodePersistence;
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
 * The persistence implementation for the server node service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServerNodePersistence.class, BasePersistence.class})
public class ServerNodePersistenceImpl extends BasePersistenceImpl<ServerNode> implements ServerNodePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServerNodeUtil</code> to access the server node persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServerNodeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the server nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching server nodes
     */
    @Override
    public List<ServerNode> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the server nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServerNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of server nodes
     * @param end the upper bound of the range of server nodes (not inclusive)
     * @return the range of matching server nodes
     */
    @Override
    public List<ServerNode> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the server nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServerNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of server nodes
     * @param end the upper bound of the range of server nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching server nodes
     */
    @Override
    public List<ServerNode> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServerNode> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the server nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServerNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of server nodes
     * @param end the upper bound of the range of server nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching server nodes
     */
    @Override
    public List<ServerNode> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServerNode> orderByComparator,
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
        List<ServerNode> list = null;
        if (useFinderCache)
        {
            list = (List<ServerNode>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServerNode serverNode : list)
                {
                    if (companyId != serverNode.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVERNODE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServerNodeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServerNode>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching server node
     * @throws NoSuchServerNodeException if a matching server node could not be found
     */
    @Override
    public ServerNode findByCompanyId_First(long companyId, OrderByComparator<ServerNode> orderByComparator) throws NoSuchServerNodeException
    {
        ServerNode serverNode = fetchByCompanyId_First(companyId, orderByComparator);
        if (serverNode != null)
        {
            return serverNode;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServerNodeException(sb.toString());
    }


    /**
     * Returns the first server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching server node, or <code>null</code> if a matching server
     *         node could not be found
     */
    @Override
    public ServerNode fetchByCompanyId_First(long companyId, OrderByComparator<ServerNode> orderByComparator)
    {
        List<ServerNode> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching server node
     * @throws NoSuchServerNodeException if a matching server node could not be found
     */
    @Override
    public ServerNode findByCompanyId_Last(long companyId, OrderByComparator<ServerNode> orderByComparator) throws NoSuchServerNodeException
    {
        ServerNode serverNode = fetchByCompanyId_Last(companyId, orderByComparator);
        if (serverNode != null)
        {
            return serverNode;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServerNodeException(sb.toString());
    }


    /**
     * Returns the last server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching server node, or <code>null</code> if a matching server
     *         node could not be found
     */
    @Override
    public ServerNode fetchByCompanyId_Last(long companyId, OrderByComparator<ServerNode> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServerNode> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the server nodes before and after the current server node in the ordered
     * set where companyId = &#63;.
     *
     * @param serverIp the primary key of the current server node
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next server node
     * @throws NoSuchServerNodeException if a server node with the primary key could not
     *             be found
     */
    @Override
    public ServerNode[] findByCompanyId_PrevAndNext(long serverIp, long companyId, OrderByComparator<ServerNode> orderByComparator)
            throws NoSuchServerNodeException
    {
        ServerNode serverNode = findByPrimaryKey(serverIp);
        Session session = null;
        try
        {
            session = openSession();
            ServerNode[] array = new ServerNodeImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, serverNode, companyId, orderByComparator, true);
            array[1] = serverNode;
            array[2] = getByCompanyId_PrevAndNext(session, serverNode, companyId, orderByComparator, false);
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


    protected ServerNode getByCompanyId_PrevAndNext(Session session, ServerNode serverNode, long companyId,
            OrderByComparator<ServerNode> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVERNODE_WHERE);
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
            sb.append(ServerNodeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serverNode))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServerNode> list = query.list();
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
     * Removes all the server nodes where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServerNode serverNode : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serverNode);
        }
    }


    /**
     * Returns the number of server nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching server nodes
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
            sb.append(_SQL_COUNT_SERVERNODE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "serverNode.companyId = ?";


    public ServerNodePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serverIp", "ip");
        dbColumnNames.put("serverName", "servername");
        setDBColumnNames(dbColumnNames);
        setModelClass(ServerNode.class);
        setModelImplClass(ServerNodeImpl.class);
        setModelPKClass(long.class);
        setTable(ServerNodeTable.INSTANCE);
    }


    /**
     * Caches the server node in the entity cache if it is enabled.
     *
     * @param serverNode the server node
     */
    @Override
    public void cacheResult(ServerNode serverNode)
    {
        entityCache.putResult(ServerNodeImpl.class, serverNode.getPrimaryKey(), serverNode);
    }


    /**
     * Caches the server nodes in the entity cache if it is enabled.
     *
     * @param serverNodes the server nodes
     */
    @Override
    public void cacheResult(List<ServerNode> serverNodes)
    {
        for (ServerNode serverNode : serverNodes)
        {
            if (entityCache.getResult(ServerNodeImpl.class, serverNode.getPrimaryKey()) == null)
            {
                cacheResult(serverNode);
            }
        }
    }


    /**
     * Clears the cache for all server nodes.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ServerNodeImpl.class);
        finderCache.clearCache(ServerNodeImpl.class);
    }


    /**
     * Clears the cache for the server node.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServerNode serverNode)
    {
        entityCache.removeResult(ServerNodeImpl.class, serverNode);
    }


    @Override
    public void clearCache(List<ServerNode> serverNodes)
    {
        for (ServerNode serverNode : serverNodes)
        {
            entityCache.removeResult(ServerNodeImpl.class, serverNode);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ServerNodeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ServerNodeImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new server node with the primary key. Does not add the server node to the
     * database.
     *
     * @param serverIp the primary key for the new server node
     * @return the new server node
     */
    @Override
    public ServerNode create(long serverIp)
    {
        ServerNode serverNode = new ServerNodeImpl();
        serverNode.setNew(true);
        serverNode.setPrimaryKey(serverIp);
        serverNode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serverNode;
    }


    /**
     * Removes the server node with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param serverIp the primary key of the server node
     * @return the server node that was removed
     * @throws NoSuchServerNodeException if a server node with the primary key could not
     *             be found
     */
    @Override
    public ServerNode remove(long serverIp) throws NoSuchServerNodeException
    {
        return remove((Serializable) serverIp);
    }


    /**
     * Removes the server node with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the server node
     * @return the server node that was removed
     * @throws NoSuchServerNodeException if a server node with the primary key could not
     *             be found
     */
    @Override
    public ServerNode remove(Serializable primaryKey) throws NoSuchServerNodeException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServerNode serverNode = (ServerNode) session.get(ServerNodeImpl.class, primaryKey);
            if (serverNode == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServerNodeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(serverNode);
        }
        catch (NoSuchServerNodeException noSuchEntityException)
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
    protected ServerNode removeImpl(ServerNode serverNode)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(serverNode))
            {
                serverNode = (ServerNode) session.get(ServerNodeImpl.class, serverNode.getPrimaryKeyObj());
            }
            if (serverNode != null)
            {
                session.delete(serverNode);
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
        if (serverNode != null)
        {
            clearCache(serverNode);
        }
        return serverNode;
    }


    @Override
    public ServerNode updateImpl(ServerNode serverNode)
    {
        boolean isNew = serverNode.isNew();
        if (!(serverNode instanceof ServerNodeModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(serverNode.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(serverNode);
                throw new IllegalArgumentException("Implement ModelWrapper in serverNode proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ServerNode implementation " + serverNode.getClass());
        }
        ServerNodeModelImpl serverNodeModelImpl = (ServerNodeModelImpl) serverNode;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(serverNode);
            }
            else
            {
                serverNode = (ServerNode) session.merge(serverNode);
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
        entityCache.putResult(ServerNodeImpl.class, serverNodeModelImpl, false, true);
        if (isNew)
        {
            serverNode.setNew(false);
        }
        serverNode.resetOriginalValues();
        return serverNode;
    }


    /**
     * Returns the server node with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the server node
     * @return the server node
     * @throws NoSuchServerNodeException if a server node with the primary key could not
     *             be found
     */
    @Override
    public ServerNode findByPrimaryKey(Serializable primaryKey) throws NoSuchServerNodeException
    {
        ServerNode serverNode = fetchByPrimaryKey(primaryKey);
        if (serverNode == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServerNodeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return serverNode;
    }


    /**
     * Returns the server node with the primary key or throws a
     * <code>NoSuchServerNodeException</code> if it could not be found.
     *
     * @param serverIp the primary key of the server node
     * @return the server node
     * @throws NoSuchServerNodeException if a server node with the primary key could not
     *             be found
     */
    @Override
    public ServerNode findByPrimaryKey(long serverIp) throws NoSuchServerNodeException
    {
        return findByPrimaryKey((Serializable) serverIp);
    }


    /**
     * Returns the server node with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param serverIp the primary key of the server node
     * @return the server node, or <code>null</code> if a server node with the primary key
     *         could not be found
     */
    @Override
    public ServerNode fetchByPrimaryKey(long serverIp)
    {
        return fetchByPrimaryKey((Serializable) serverIp);
    }


    /**
     * Returns all the server nodes.
     *
     * @return the server nodes
     */
    @Override
    public List<ServerNode> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the server nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServerNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of server nodes
     * @param end the upper bound of the range of server nodes (not inclusive)
     * @return the range of server nodes
     */
    @Override
    public List<ServerNode> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the server nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServerNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of server nodes
     * @param end the upper bound of the range of server nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of server nodes
     */
    @Override
    public List<ServerNode> findAll(int start, int end, OrderByComparator<ServerNode> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the server nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServerNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of server nodes
     * @param end the upper bound of the range of server nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of server nodes
     */
    @Override
    public List<ServerNode> findAll(int start, int end, OrderByComparator<ServerNode> orderByComparator, boolean useFinderCache)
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
        List<ServerNode> list = null;
        if (useFinderCache)
        {
            list = (List<ServerNode>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVERNODE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVERNODE;
                sql = sql.concat(ServerNodeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServerNode>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the server nodes from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServerNode serverNode : findAll())
        {
            remove(serverNode);
        }
    }


    /**
     * Returns the number of server nodes.
     *
     * @return the number of server nodes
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
                Query query = session.createQuery(_SQL_COUNT_SERVERNODE);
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
        return "ip";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVERNODE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServerNodeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the server node persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ServerNodeModelArgumentsResolver(),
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
        entityCache.removeCache(ServerNodeImpl.class.getName());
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
    private static final String _SQL_SELECT_SERVERNODE = "SELECT serverNode FROM ServerNode serverNode";
    private static final String _SQL_SELECT_SERVERNODE_WHERE = "SELECT serverNode FROM ServerNode serverNode WHERE ";
    private static final String _SQL_COUNT_SERVERNODE = "SELECT COUNT(serverNode) FROM ServerNode serverNode";
    private static final String _SQL_COUNT_SERVERNODE_WHERE = "SELECT COUNT(serverNode) FROM ServerNode serverNode WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "serverNode.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServerNode exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServerNode exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServerNodePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serverIp", "serverName"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServerNodeModelArgumentsResolver implements ArgumentsResolver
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
            ServerNodeModelImpl serverNodeModelImpl = (ServerNodeModelImpl) baseModel;
            long columnBitmask = serverNodeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(serverNodeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= serverNodeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(serverNodeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServerNodeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServerNodeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServerNodeModelImpl serverNodeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = serverNodeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = serverNodeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}