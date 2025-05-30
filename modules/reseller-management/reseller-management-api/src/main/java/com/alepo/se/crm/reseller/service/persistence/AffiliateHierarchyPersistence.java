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
package com.alepo.se.crm.reseller.service.persistence;

import com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the affiliate hierarchy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateHierarchyUtil
 * @generated
 */
@ProviderType
public interface AffiliateHierarchyPersistence extends BasePersistence<AffiliateHierarchy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AffiliateHierarchyUtil} to access the affiliate hierarchy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId);


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAffiliateIndex_First(Long parentAffiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAffiliateIndex_First(Long parentAffiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAffiliateIndex_Last(Long parentAffiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAffiliateIndex_Last(Long parentAffiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByParentAffiliateIndex_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     */
    public void removeByParentAffiliateIndex(Long parentAffiliateIndex, long companyId);


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public int countByParentAffiliateIndex(Long parentAffiliateIndex, long companyId);


    /**
     * Returns all the affiliate hierarchies where isRoot = &#63; and companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId);


    /**
     * Returns a range of all the affiliate hierarchies where isRoot = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByIsRoot_First(Boolean isRoot, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByIsRoot_First(Boolean isRoot, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByIsRoot_Last(Boolean isRoot, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByIsRoot_Last(Boolean isRoot, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where isRoot = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByIsRoot_PrevAndNext(long affiliateIndex, Boolean isRoot, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where isRoot = &#63; and companyId = &#63;
     * from the database.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     */
    public void removeByIsRoot(Boolean isRoot, long companyId);


    /**
     * Returns the number of affiliate hierarchies where isRoot = &#63; and companyId =
     * &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public int countByIsRoot(Boolean isRoot, long companyId);


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63; and level = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId);


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63; and level
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParentAndLevel_First(Long rootParent, int level, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParentAndLevel_First(Long rootParent, int level, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParentAndLevel_Last(Long rootParent, int level, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParentAndLevel_Last(Long rootParent, int level, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63; and level = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByRootParentAndLevel_PrevAndNext(long affiliateIndex, Long rootParent, int level, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where rootParent = &#63; and level = &#63;
     * and companyId = &#63; from the database.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     */
    public void removeByRootParentAndLevel(Long rootParent, int level, long companyId);


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63; and level =
     * &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public int countByRootParentAndLevel(Long rootParent, int level, long companyId);


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63; and companyId =
     * &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId);


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParent_First(Long rootParent, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParent_First(Long rootParent, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParent_Last(Long rootParent, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParent_Last(Long rootParent, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByRootParent_PrevAndNext(long affiliateIndex, Long rootParent, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where rootParent = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     */
    public void removeByRootParent(Long rootParent, long companyId);


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63; and companyId
     * = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public int countByRootParent(Long rootParent, long companyId);


    /**
     * Returns all the affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId);


    /**
     * Returns a range of all the affiliate hierarchies where noOfChildAllowed &gt; &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByNoOfChildAllowed_First(int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByNoOfChildAllowed_First(int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByNoOfChildAllowed_Last(int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByNoOfChildAllowed_Last(int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByNoOfChildAllowed_PrevAndNext(long affiliateIndex, int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63; from the database.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     */
    public void removeByNoOfChildAllowed(int noOfChildAllowed, long companyId);


    /**
     * Returns the number of affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public int countByNoOfChildAllowed(int noOfChildAllowed, long companyId);


    /**
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId);


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex = &#63;
     * and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63; and noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByParentAndChildAllowed_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex, int noOfChildAllowed,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63; from the database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     */
    public void removeByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId);


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public int countByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId);


    /**
     * Returns all the affiliate hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByCompanyId_PrevAndNext(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of affiliate hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the affiliate hierarchy in the entity cache if it is enabled.
     *
     * @param affiliateHierarchy the affiliate hierarchy
     */
    public void cacheResult(AffiliateHierarchy affiliateHierarchy);


    /**
     * Caches the affiliate hierarchies in the entity cache if it is enabled.
     *
     * @param affiliateHierarchies the affiliate hierarchies
     */
    public void cacheResult(java.util.List<AffiliateHierarchy> affiliateHierarchies);


    /**
     * Creates a new affiliate hierarchy with the primary key. Does not add the affiliate
     * hierarchy to the database.
     *
     * @param affiliateIndex the primary key for the new affiliate hierarchy
     * @return the new affiliate hierarchy
     */
    public AffiliateHierarchy create(long affiliateIndex);


    /**
     * Removes the affiliate hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy that was removed
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy remove(long affiliateIndex) throws NoSuchAffiliateHierarchyException;


    public AffiliateHierarchy updateImpl(AffiliateHierarchy affiliateHierarchy);


    /**
     * Returns the affiliate hierarchy with the primary key or throws a
     * <code>NoSuchAffiliateHierarchyException</code> if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy findByPrimaryKey(long affiliateIndex) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the affiliate hierarchy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy, or <code>null</code> if a affiliate hierarchy with
     *         the primary key could not be found
     */
    public AffiliateHierarchy fetchByPrimaryKey(long affiliateIndex);


    /**
     * Returns all the affiliate hierarchies.
     *
     * @return the affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findAll();


    /**
     * Returns a range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the affiliate hierarchies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of affiliate hierarchies.
     *
     * @return the number of affiliate hierarchies
     */
    public int countAll();
}