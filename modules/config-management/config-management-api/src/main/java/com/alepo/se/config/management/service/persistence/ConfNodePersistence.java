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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.exception.NoSuchConfNodeException;
import com.alepo.se.config.management.model.ConfNode;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the conf node service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfNodeUtil
 * @generated
 */
@ProviderType
public interface ConfNodePersistence extends BasePersistence<ConfNode>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link ConfNodeUtil}
     * to access the conf node persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the conf nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching conf nodes
     */
    public java.util.List<ConfNode> findByCompanyId(long companyId);


    /**
     * Returns a range of all the conf nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @return the range of matching conf nodes
     */
    public java.util.List<ConfNode> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the conf nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching conf nodes
     */
    public java.util.List<ConfNode> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator);


    /**
     * Returns an ordered range of all the conf nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching conf nodes
     */
    public java.util.List<ConfNode> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf node
     * @throws NoSuchConfNodeException if a matching conf node could not be found
     */
    public ConfNode findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator)
            throws NoSuchConfNodeException;


    /**
     * Returns the first conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf node, or <code>null</code> if a matching conf node
     *         could not be found
     */
    public ConfNode fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator);


    /**
     * Returns the last conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf node
     * @throws NoSuchConfNodeException if a matching conf node could not be found
     */
    public ConfNode findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator)
            throws NoSuchConfNodeException;


    /**
     * Returns the last conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf node, or <code>null</code> if a matching conf node
     *         could not be found
     */
    public ConfNode fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator);


    /**
     * Returns the conf nodes before and after the current conf node in the ordered set
     * where companyId = &#63;.
     *
     * @param recId the primary key of the current conf node
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next conf node
     * @throws NoSuchConfNodeException if a conf node with the primary key could not be
     *             found
     */
    public ConfNode[] findByCompanyId_PrevAndNext(long recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator) throws NoSuchConfNodeException;


    /**
     * Removes all the conf nodes where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of conf nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching conf nodes
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the conf node in the entity cache if it is enabled.
     *
     * @param confNode the conf node
     */
    public void cacheResult(ConfNode confNode);


    /**
     * Caches the conf nodes in the entity cache if it is enabled.
     *
     * @param confNodes the conf nodes
     */
    public void cacheResult(java.util.List<ConfNode> confNodes);


    /**
     * Creates a new conf node with the primary key. Does not add the conf node to the
     * database.
     *
     * @param recId the primary key for the new conf node
     * @return the new conf node
     */
    public ConfNode create(long recId);


    /**
     * Removes the conf node with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param recId the primary key of the conf node
     * @return the conf node that was removed
     * @throws NoSuchConfNodeException if a conf node with the primary key could not be
     *             found
     */
    public ConfNode remove(long recId) throws NoSuchConfNodeException;


    public ConfNode updateImpl(ConfNode confNode);


    /**
     * Returns the conf node with the primary key or throws a
     * <code>NoSuchConfNodeException</code> if it could not be found.
     *
     * @param recId the primary key of the conf node
     * @return the conf node
     * @throws NoSuchConfNodeException if a conf node with the primary key could not be
     *             found
     */
    public ConfNode findByPrimaryKey(long recId) throws NoSuchConfNodeException;


    /**
     * Returns the conf node with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param recId the primary key of the conf node
     * @return the conf node, or <code>null</code> if a conf node with the primary key
     *         could not be found
     */
    public ConfNode fetchByPrimaryKey(long recId);


    /**
     * Returns all the conf nodes.
     *
     * @return the conf nodes
     */
    public java.util.List<ConfNode> findAll();


    /**
     * Returns a range of all the conf nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @return the range of conf nodes
     */
    public java.util.List<ConfNode> findAll(int start, int end);


    /**
     * Returns an ordered range of all the conf nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of conf nodes
     */
    public java.util.List<ConfNode> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator);


    /**
     * Returns an ordered range of all the conf nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of conf nodes
     */
    public java.util.List<ConfNode> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ConfNode> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the conf nodes from the database.
     */
    public void removeAll();


    /**
     * Returns the number of conf nodes.
     *
     * @return the number of conf nodes
     */
    public int countAll();
}