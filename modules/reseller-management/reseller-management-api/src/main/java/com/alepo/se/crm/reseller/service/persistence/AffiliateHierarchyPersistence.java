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
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex);


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex =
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
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAffiliateIndex_First(Long parentAffiliateIndex,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAffiliateIndex_First(Long parentAffiliateIndex,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAffiliateIndex_Last(Long parentAffiliateIndex,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAffiliateIndex_Last(Long parentAffiliateIndex,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByParentAffiliateIndex_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; from the
     * database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     */
    public void removeByParentAffiliateIndex(Long parentAffiliateIndex);


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @return the number of matching affiliate hierarchies
     */
    public int countByParentAffiliateIndex(Long parentAffiliateIndex);


    /**
     * Returns all the affiliate hierarchies where isRoot = &#63;.
     *
     * @param isRoot the is root
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot);


    /**
     * Returns a range of all the affiliate hierarchies where isRoot = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63;.
     *
     * @param isRoot the is root
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByIsRoot_First(Boolean isRoot,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63;.
     *
     * @param isRoot the is root
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByIsRoot_First(Boolean isRoot,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63;.
     *
     * @param isRoot the is root
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByIsRoot_Last(Boolean isRoot,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63;.
     *
     * @param isRoot the is root
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByIsRoot_Last(Boolean isRoot,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where isRoot = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param isRoot the is root
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByIsRoot_PrevAndNext(long affiliateIndex, Boolean isRoot,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where isRoot = &#63; from the database.
     *
     * @param isRoot the is root
     */
    public void removeByIsRoot(Boolean isRoot);


    /**
     * Returns the number of affiliate hierarchies where isRoot = &#63;.
     *
     * @param isRoot the is root
     * @return the number of matching affiliate hierarchies
     */
    public int countByIsRoot(Boolean isRoot);


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63; and level = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level);


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63; and level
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
     * @param rootParent the root parent
     * @param level the level
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParentAndLevel_First(Long rootParent, int level,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParentAndLevel_First(Long rootParent, int level,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParentAndLevel_Last(Long rootParent, int level,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParentAndLevel_Last(Long rootParent, int level,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63; and level = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param level the level
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByRootParentAndLevel_PrevAndNext(long affiliateIndex, Long rootParent, int level,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where rootParent = &#63; and level = &#63;
     * from the database.
     *
     * @param rootParent the root parent
     * @param level the level
     */
    public void removeByRootParentAndLevel(Long rootParent, int level);


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63; and level =
     * &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @return the number of matching affiliate hierarchies
     */
    public int countByRootParentAndLevel(Long rootParent, int level);


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63;.
     *
     * @param rootParent the root parent
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent);


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByRootParent(Long rootParent, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;.
     *
     * @param rootParent the root parent
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParent_First(Long rootParent,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;.
     *
     * @param rootParent the root parent
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParent_First(Long rootParent,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;.
     *
     * @param rootParent the root parent
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByRootParent_Last(Long rootParent,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;.
     *
     * @param rootParent the root parent
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByRootParent_Last(Long rootParent,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByRootParent_PrevAndNext(long affiliateIndex, Long rootParent,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where rootParent = &#63; from the database.
     *
     * @param rootParent the root parent
     */
    public void removeByRootParent(Long rootParent);


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63;.
     *
     * @param rootParent the root parent
     * @return the number of matching affiliate hierarchies
     */
    public int countByRootParent(Long rootParent);


    /**
     * Returns all the affiliate hierarchies where noOfChildAllowed &gt; &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed);


    /**
     * Returns a range of all the affiliate hierarchies where noOfChildAllowed &gt; &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByNoOfChildAllowed_First(int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByNoOfChildAllowed_First(int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByNoOfChildAllowed_Last(int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByNoOfChildAllowed_Last(int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where noOfChildAllowed &gt; &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByNoOfChildAllowed_PrevAndNext(long affiliateIndex, int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where noOfChildAllowed &gt; &#63; from the
     * database.
     *
     * @param noOfChildAllowed the no of child allowed
     */
    public void removeByNoOfChildAllowed(int noOfChildAllowed);


    /**
     * Returns the number of affiliate hierarchies where noOfChildAllowed &gt; &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @return the number of matching affiliate hierarchies
     */
    public int countByNoOfChildAllowed(int noOfChildAllowed);


    /**
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @return the matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed);


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex = &#63;
     * and noOfChildAllowed &gt; &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, int start, int end);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63;.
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
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public java.util.List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public AffiliateHierarchy findByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public AffiliateHierarchy fetchByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator);


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63; and noOfChildAllowed &gt;
     * &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public AffiliateHierarchy[] findByParentAndChildAllowed_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex, int noOfChildAllowed,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException;


    /**
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; from the database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     */
    public void removeByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed);


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @return the number of matching affiliate hierarchies
     */
    public int countByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed);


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