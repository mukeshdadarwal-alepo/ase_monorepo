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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.exception.NoSuchServerNodeException;
import com.alepo.se.administrator.model.ServerNode;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the server node service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServerNodeUtil
 * @generated
 */
@ProviderType
public interface ServerNodePersistence extends BasePersistence<ServerNode>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServerNodeUtil} to access the server node persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the server nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching server nodes
     */
    public java.util.List<ServerNode> findByCompanyId(long companyId);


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
    public java.util.List<ServerNode> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<ServerNode> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator);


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
    public java.util.List<ServerNode> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching server node
     * @throws NoSuchServerNodeException if a matching server node could not be found
     */
    public ServerNode findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator)
            throws NoSuchServerNodeException;


    /**
     * Returns the first server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching server node, or <code>null</code> if a matching server
     *         node could not be found
     */
    public ServerNode fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator);


    /**
     * Returns the last server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching server node
     * @throws NoSuchServerNodeException if a matching server node could not be found
     */
    public ServerNode findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator)
            throws NoSuchServerNodeException;


    /**
     * Returns the last server node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching server node, or <code>null</code> if a matching server
     *         node could not be found
     */
    public ServerNode fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator);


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
    public ServerNode[] findByCompanyId_PrevAndNext(long serverIp, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator) throws NoSuchServerNodeException;


    /**
     * Removes all the server nodes where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of server nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching server nodes
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the server node in the entity cache if it is enabled.
     *
     * @param serverNode the server node
     */
    public void cacheResult(ServerNode serverNode);


    /**
     * Caches the server nodes in the entity cache if it is enabled.
     *
     * @param serverNodes the server nodes
     */
    public void cacheResult(java.util.List<ServerNode> serverNodes);


    /**
     * Creates a new server node with the primary key. Does not add the server node to the
     * database.
     *
     * @param serverIp the primary key for the new server node
     * @return the new server node
     */
    public ServerNode create(long serverIp);


    /**
     * Removes the server node with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param serverIp the primary key of the server node
     * @return the server node that was removed
     * @throws NoSuchServerNodeException if a server node with the primary key could not
     *             be found
     */
    public ServerNode remove(long serverIp) throws NoSuchServerNodeException;


    public ServerNode updateImpl(ServerNode serverNode);


    /**
     * Returns the server node with the primary key or throws a
     * <code>NoSuchServerNodeException</code> if it could not be found.
     *
     * @param serverIp the primary key of the server node
     * @return the server node
     * @throws NoSuchServerNodeException if a server node with the primary key could not
     *             be found
     */
    public ServerNode findByPrimaryKey(long serverIp) throws NoSuchServerNodeException;


    /**
     * Returns the server node with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param serverIp the primary key of the server node
     * @return the server node, or <code>null</code> if a server node with the primary key
     *         could not be found
     */
    public ServerNode fetchByPrimaryKey(long serverIp);


    /**
     * Returns all the server nodes.
     *
     * @return the server nodes
     */
    public java.util.List<ServerNode> findAll();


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
    public java.util.List<ServerNode> findAll(int start, int end);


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
    public java.util.List<ServerNode> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator);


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
    public java.util.List<ServerNode> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServerNode> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the server nodes from the database.
     */
    public void removeAll();


    /**
     * Returns the number of server nodes.
     *
     * @return the number of server nodes
     */
    public int countAll();
}