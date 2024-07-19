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
package com.alepo.se.crm.reseller.service;

import com.alepo.se.crm.reseller.model.AffiliateHierarchy;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Set;


/**
 * Provides the local service utility for AffiliateHierarchy. This utility wraps
 * <code>com.alepo.se.crm.reseller.service.impl.AffiliateHierarchyLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateHierarchyLocalService
 * @generated
 */
public class AffiliateHierarchyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.reseller.service.impl.AffiliateHierarchyLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the affiliate hierarchy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateHierarchy the affiliate hierarchy
     * @return the affiliate hierarchy that was added
     * @throws AlepoRollBackException
     */
    public static AffiliateHierarchy addAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().addAffiliateHierarchy(affiliateHierarchy);
    }


    public static AffiliateHierarchy addAffiliateHierarchyForUpdate(AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().addAffiliateHierarchyForUpdate(affiliateHierarchy);
    }


    /**
     * fetches list of child affiliates with account status
     *
     * @param parentAffiliateIndex
     * @param accountStatus
     * @param isExistStatus
     * @param childStatesExist
     */
    public static void checkChildAffiliateExistWithAccountStatus(Long parentAffiliateIndex, javax.xml.rpc.holders.BooleanHolder isExistStatus,
            List<Integer> childStatesExist)
    {
        getService().checkChildAffiliateExistWithAccountStatus(parentAffiliateIndex, isExistStatus, childStatesExist);
    }


    /**
     * check child affiliates with input status exists or not
     *
     * @param parentAffiliateIndex
     */
    public static boolean checkChildAffiliateExistWithStatus(Long parentAffiliateIndex, List<Integer> childStatesExist)
    {
        return getService().checkChildAffiliateExistWithStatus(parentAffiliateIndex, childStatesExist);
    }


    /**
     * Creates a new affiliate hierarchy with the primary key. Does not add the affiliate
     * hierarchy to the database.
     *
     * @param affiliateIndex the primary key for the new affiliate hierarchy
     * @return the new affiliate hierarchy
     */
    public static AffiliateHierarchy createAffiliateHierarchy(long affiliateIndex)
    {
        return getService().createAffiliateHierarchy(affiliateIndex);
    }


    public static void createOrUpdateHierarchy(long childAffiliateIndex, long parentAffiliateIndex, long level)
            throws Exception, PortalException, SystemException
    {
        getService().createOrUpdateHierarchy(childAffiliateIndex, parentAffiliateIndex, level);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the affiliate hierarchy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateHierarchy the affiliate hierarchy
     * @return the affiliate hierarchy that was removed
     * @throws AlepoRollBackException
     */
    public static AffiliateHierarchy deleteAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().deleteAffiliateHierarchy(affiliateHierarchy);
    }


    /**
     * Deletes the affiliate hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy that was removed
     * @throws PortalException if a affiliate hierarchy with the primary key could not be
     *             found
     */
    public static AffiliateHierarchy deleteAffiliateHierarchy(long affiliateIndex) throws PortalException
    {
        return getService().deleteAffiliateHierarchy(affiliateIndex);
    }


    public static AffiliateHierarchy deleteAffiliateHierarchyForUpdate(AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().deleteAffiliateHierarchyForUpdate(affiliateHierarchy);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static AffiliateHierarchy fetchAffiliateHierarchy(long affiliateIndex)
    {
        return getService().fetchAffiliateHierarchy(affiliateIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of affiliate hierarchies
     */
    public static List<AffiliateHierarchy> getAffiliateHierarchies(int start, int end)
    {
        return getService().getAffiliateHierarchies(start, end);
    }


    /**
     * Returns the number of affiliate hierarchies.
     *
     * @return the number of affiliate hierarchies
     */
    public static int getAffiliateHierarchiesCount()
    {
        return getService().getAffiliateHierarchiesCount();
    }


    /**
     * Returns the affiliate hierarchy with the primary key.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy
     * @throws PortalException if a affiliate hierarchy with the primary key could not be
     *             found
     */
    public static AffiliateHierarchy getAffiliateHierarchy(long affiliateIndex) throws PortalException
    {
        return getService().getAffiliateHierarchy(affiliateIndex);
    }


    public static List<AffiliateHierarchy> getAffiliateHierarchyByRootParentAndLevel(Long rootAffiliateIndex, int level)
    {
        return getService().getAffiliateHierarchyByRootParentAndLevel(rootAffiliateIndex, level);
    }


    /**
     * fetches list of active affiliates records of the given parent affiliate
     *
     * @param parentAffiliateIndex
     * @param childAffiliateList
     */
    public static void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<com.alepo.se.crm.reseller.model.Affiliates> childAffiliateList)
    {
        getService().getAllActiveChildAffiliates(parentAffiliateIndex, childAffiliateList);
    }


    /**
     * fetches list of active affiliates records of the given parent affiliate
     *
     * @param parentAffiliateIndex
     * @param childAffiliateList
     */
    public static void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<com.alepo.se.crm.reseller.model.Affiliates> childAffiliateList,
            int partnerType)
    {
        getService().getAllActiveChildAffiliates(parentAffiliateIndex, childAffiliateList, partnerType);
    }


    /**
     * fetches list of active affiliates hierarchy records starting from parent affiliate
     * to the end point affiliate passed
     *
     * @param parentAffiliateIndex
     * @param childAffiliateList
     * @param endPointAffiliateIndex
     */
    public static void getAllActiveChildAffiliateUptoCurrentAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList,
            Long endPointAffiliateIndex)
    {
        getService().getAllActiveChildAffiliateUptoCurrentAffiliate(parentAffiliateIndex, childAffiliateList, endPointAffiliateIndex);
    }


    /**
     * Fetch all active records having number of child Allowed are more than zero.
     *
     * @return List<AffiliateHierarchy>
     */
    public static List<AffiliateHierarchy> getAllActiveParentsAffiliateHierarchies()
    {
        return getService().getAllActiveParentsAffiliateHierarchies();
    }


    /**
     * Fetch all records having number of child Allowed are more than zero.
     *
     * @return
     */
    public static List<AffiliateHierarchy> getAllChildByRootParent(long rootParent)
    {
        return getService().getAllChildByRootParent(rootParent);
    }


    public static List<Long> getAllParentHierarchyOfAffiliate(Long affiliateIndex, List<Long> parents)
    {
        return getService().getAllParentHierarchyOfAffiliate(affiliateIndex, parents);
    }


    /**
     * Fetch all records having number of child Allowed are more than zero.
     *
     * @return
     */
    public static List<AffiliateHierarchy> getAllParentsAffiliateHierarchies()
    {
        return getService().getAllParentsAffiliateHierarchies();
    }


    /**
     * @param parentAffiliateIndex
     * @param upwardAffiliateList
     */
    public static void getAllUpwardActiveAffiliates(Long parentAffiliateIndex, List<com.alepo.se.crm.reseller.model.Affiliates> upwardAffiliateList)
    {
        getService().getAllUpwardActiveAffiliates(parentAffiliateIndex, upwardAffiliateList);
    }


    public static List<com.alepo.se.crm.reseller.model.Affiliates> getChildAffiliate(Long parentAffiliateIndex) throws SystemException
    {
        return getService().getChildAffiliate(parentAffiliateIndex);
    }


    public static void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList) throws SystemException
    {
        getService().getChildAffiliate(parentAffiliateIndex, childAffiliateList);
    }


    public static void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList, long numberOfAllowedChild)
            throws SystemException
    {
        getService().getChildAffiliate(parentAffiliateIndex, childAffiliateList, numberOfAllowedChild);
    }


    public static void getChildAffiliate(Long parentAffiliateIndex, Set<Long> childAffiliateSet) throws SystemException
    {
        getService().getChildAffiliate(parentAffiliateIndex, childAffiliateSet);
    }


    public static String getChildHierarchyData(Long affiliateIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getChildHierarchyData(affiliateIndex);
    }


    public static List<com.alepo.se.crm.reseller.model.Affiliates> getCoAffiliateInHierarchy(Long affiliateIndex)
    {
        return getService().getCoAffiliateInHierarchy(affiliateIndex);
    }


    public static List<AffiliateHierarchy> getImmediateChildAffiliate(Long affiliateIndex)
    {
        return getService().getImmediateChildAffiliate(affiliateIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    public static List<com.alepo.se.crm.reseller.model.Affiliates> getUpwardsAffiliateHierarchy(Long affiliateIndex)
    {
        return getService().getUpwardsAffiliateHierarchy(affiliateIndex);
    }


    public static boolean hasChild(Long affiliateIndex) throws PortalException, SystemException
    {
        return getService().hasChild(affiliateIndex);
    }


    /**
     * Updates the affiliate hierarchy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliateHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateHierarchy the affiliate hierarchy
     * @return the affiliate hierarchy that was updated
     */
    public static AffiliateHierarchy updateAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy)
    {
        return getService().updateAffiliateHierarchy(affiliateHierarchy);
    }


    /**
     * Updates RootParent affiliate for all children.
     *
     * @param affiliateHierarchy
     * @throws Exception
     */
    public static void updateRootParentOfAllChildren(AffiliateHierarchy affiliateHierarchy, boolean wasRoot)
    {
        getService().updateRootParentOfAllChildren(affiliateHierarchy, wasRoot);
    }


    public static AffiliateHierarchyLocalService getService()
    {
        return _service;
    }

    private static volatile AffiliateHierarchyLocalService _service;
}