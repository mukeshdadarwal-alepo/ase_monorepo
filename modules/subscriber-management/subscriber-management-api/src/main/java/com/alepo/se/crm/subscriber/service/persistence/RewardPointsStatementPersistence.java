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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchRewardPointsStatementException;
import com.alepo.se.crm.subscriber.model.RewardPointsStatement;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the reward points statement service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointsStatementUtil
 * @generated
 */
@ProviderType
public interface RewardPointsStatementPersistence extends BasePersistence<RewardPointsStatement>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RewardPointsStatementUtil} to access the reward points statement persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the reward points statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching reward points statements
     */
    public java.util.List<RewardPointsStatement> findByCompanyId(long companyId);


    /**
     * Returns a range of all the reward points statements where companyId = &#63;.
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @return the range of matching reward points statements
     */
    public java.util.List<RewardPointsStatement> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the reward points statements where companyId =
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching reward points statements
     */
    public java.util.List<RewardPointsStatement> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator);


    /**
     * Returns an ordered range of all the reward points statements where companyId =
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching reward points statements
     */
    public java.util.List<RewardPointsStatement> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first reward points statement in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward points statement
     * @throws NoSuchRewardPointsStatementException if a matching reward points statement
     *             could not be found
     */
    public RewardPointsStatement findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator) throws NoSuchRewardPointsStatementException;


    /**
     * Returns the first reward points statement in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward points statement, or <code>null</code> if a
     *         matching reward points statement could not be found
     */
    public RewardPointsStatement fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator);


    /**
     * Returns the last reward points statement in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward points statement
     * @throws NoSuchRewardPointsStatementException if a matching reward points statement
     *             could not be found
     */
    public RewardPointsStatement findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator) throws NoSuchRewardPointsStatementException;


    /**
     * Returns the last reward points statement in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward points statement, or <code>null</code> if a
     *         matching reward points statement could not be found
     */
    public RewardPointsStatement fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator);


    /**
     * Returns the reward points statements before and after the current reward points
     * statement in the ordered set where companyId = &#63;.
     *
     * @param historyIndex the primary key of the current reward points statement
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next reward points statement
     * @throws NoSuchRewardPointsStatementException if a reward points statement with the
     *             primary key could not be found
     */
    public RewardPointsStatement[] findByCompanyId_PrevAndNext(long historyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator) throws NoSuchRewardPointsStatementException;


    /**
     * Removes all the reward points statements where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of reward points statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching reward points statements
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the reward points statement in the entity cache if it is enabled.
     *
     * @param rewardPointsStatement the reward points statement
     */
    public void cacheResult(RewardPointsStatement rewardPointsStatement);


    /**
     * Caches the reward points statements in the entity cache if it is enabled.
     *
     * @param rewardPointsStatements the reward points statements
     */
    public void cacheResult(java.util.List<RewardPointsStatement> rewardPointsStatements);


    /**
     * Creates a new reward points statement with the primary key. Does not add the reward
     * points statement to the database.
     *
     * @param historyIndex the primary key for the new reward points statement
     * @return the new reward points statement
     */
    public RewardPointsStatement create(long historyIndex);


    /**
     * Removes the reward points statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement that was removed
     * @throws NoSuchRewardPointsStatementException if a reward points statement with the
     *             primary key could not be found
     */
    public RewardPointsStatement remove(long historyIndex) throws NoSuchRewardPointsStatementException;


    public RewardPointsStatement updateImpl(RewardPointsStatement rewardPointsStatement);


    /**
     * Returns the reward points statement with the primary key or throws a
     * <code>NoSuchRewardPointsStatementException</code> if it could not be found.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement
     * @throws NoSuchRewardPointsStatementException if a reward points statement with the
     *             primary key could not be found
     */
    public RewardPointsStatement findByPrimaryKey(long historyIndex) throws NoSuchRewardPointsStatementException;


    /**
     * Returns the reward points statement with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement, or <code>null</code> if a reward points
     *         statement with the primary key could not be found
     */
    public RewardPointsStatement fetchByPrimaryKey(long historyIndex);


    /**
     * Returns all the reward points statements.
     *
     * @return the reward points statements
     */
    public java.util.List<RewardPointsStatement> findAll();


    /**
     * Returns a range of all the reward points statements.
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @return the range of reward points statements
     */
    public java.util.List<RewardPointsStatement> findAll(int start, int end);


    /**
     * Returns an ordered range of all the reward points statements.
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of reward points statements
     */
    public java.util.List<RewardPointsStatement> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator);


    /**
     * Returns an ordered range of all the reward points statements.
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
     * <code>RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of reward points statements
     */
    public java.util.List<RewardPointsStatement> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointsStatement> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the reward points statements from the database.
     */
    public void removeAll();


    /**
     * Returns the number of reward points statements.
     *
     * @return the number of reward points statements
     */
    public int countAll();
}