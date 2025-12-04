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


    /**
     * Adds a new affiliate hierarchy or updates an existing one. This method is used when
     * an affiliate hierarchy is being added with the intention to perform an update.
     *
     * @param affiliateHierarchy The AffiliateHierarchy to add or update.
     * @return The newly added or updated AffiliateHierarchy object.
     * @throws AlepoRollBackException If the add or update operation fails or needs to be
     *             rolled back. @AIGeneratedComment.
     */
    public static AffiliateHierarchy addAffiliateHierarchyForUpdate(AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().addAffiliateHierarchyForUpdate(affiliateHierarchy);
    }


    /**
     * Checks whether there are any child affiliates with specific account statuses for
     * the given parent affiliate index. The result is stored in a BooleanHolder to
     * indicate the existence of such child affiliates.
     *
     * @param parentAffiliateIndex The index of the parent affiliate to check.
     * @param isExistStatus The BooleanHolder to store the result of the existence check.
     * @param childStatesExist The list of account statuses to check against the child
     *            affiliates. @AIGeneratedComment.
     */
    public static void checkChildAffiliateExistWithAccountStatus(Long parentAffiliateIndex, javax.xml.rpc.holders.BooleanHolder isExistStatus,
            List<Integer> childStatesExist)
    {
        getService().checkChildAffiliateExistWithAccountStatus(parentAffiliateIndex, isExistStatus, childStatesExist);
    }


    /**
     * Determines if any child affiliates with specific account statuses exist for the
     * given parent affiliate index. Returns a boolean indicating the presence of such
     * child affiliates.
     *
     * @param parentAffiliateIndex The index of the parent affiliate to check.
     * @param childStatesExist The list of account statuses to check against the child
     *            affiliates.
     * @return True if child affiliates with the specified statuses exist, false
     *         otherwise. @AIGeneratedComment.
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


    /**
     * Creates a new hierarchy or updates an existing one using the provided child and
     * parent affiliate indices and level.
     *
     * @param childAffiliateIndex The index of the child affiliate in the hierarchy.
     * @param parentAffiliateIndex The index of the parent affiliate in the hierarchy.
     * @param level The hierarchical level at which to place the child
     *            affiliate. @AIGeneratedComment.
     */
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


    /**
     * Deletes the given affiliate hierarchy in preparation for an update operation. This
     * method ensures that the hierarchy is properly removed before a new one is set.
     *
     * @param affiliateHierarchy The AffiliateHierarchy to delete.
     * @return The deleted AffiliateHierarchy object.
     * @throws AlepoRollBackException If deletion fails or if the operation needs to be
     *             rolled back. @AIGeneratedComment.
     */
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


    /**
     * Retrieves the affiliate hierarchy for a specific root parent affiliate index and
     * level. This method is used to obtain a subset of the affiliate hierarchy tree up to
     * a certain depth.
     *
     * @param rootAffiliateIndex The index of the root parent affiliate.
     * @param level The level in the hierarchy to which the retrieval should be limited.
     * @return A list of AffiliateHierarchy representing the affiliates up to the
     *         specified level. @AIGeneratedComment.
     */
    public static List<AffiliateHierarchy> getAffiliateHierarchyByRootParentAndLevel(Long rootAffiliateIndex, int level)
    {
        return getService().getAffiliateHierarchyByRootParentAndLevel(rootAffiliateIndex, level);
    }


    /**
     * Populates a list with all active child affiliates for a given parent affiliate
     * index. This method fetches all active child affiliates without filtering by partner
     * type.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to find
     *            active child affiliates.
     * @param childAffiliateList The list to be populated with the active child
     *            affiliates. @AIGeneratedComment.
     */
    public static void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<com.alepo.se.crm.reseller.model.Affiliates> childAffiliateList)
    {
        getService().getAllActiveChildAffiliates(parentAffiliateIndex, childAffiliateList);
    }


    /**
     * Populates a list with all active child affiliates for a given parent affiliate
     * index and partner type. This method looks for child affiliates that are active and
     * match the specified partner type.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to find
     *            active child affiliates.
     * @param childAffiliateList The list to be populated with the active child
     *            affiliates.
     * @param partnerType The specific partner type to filter the child
     *            affiliates. @AIGeneratedComment.
     */
    public static void getAllActiveChildAffiliates(Long parentAffiliateIndex, List<com.alepo.se.crm.reseller.model.Affiliates> childAffiliateList,
            int partnerType)
    {
        getService().getAllActiveChildAffiliates(parentAffiliateIndex, childAffiliateList, partnerType);
    }


    /**
     * Retrieves all active child affiliates up to a certain point in the affiliate
     * hierarchy. The method populates a list with the child affiliates starting from a
     * parent index up to a specified endpoint.
     *
     * @param parentAffiliateIndex The starting index of the parent affiliate.
     * @param childAffiliateList The list to be populated with the child affiliate
     *            hierarchy.
     * @param endPointAffiliateIndex The endpoint index in the hierarchy to stop
     *            populating the list. @AIGeneratedComment.
     */
    public static void getAllActiveChildAffiliateUptoCurrentAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList,
            Long endPointAffiliateIndex)
    {
        getService().getAllActiveChildAffiliateUptoCurrentAffiliate(parentAffiliateIndex, childAffiliateList, endPointAffiliateIndex);
    }


    /**
     * Retrieves all affiliate hierarchies for active parent affiliates. This method
     * returns a list of AffiliateHierarchy objects representing the structure of active
     * parents.
     *
     * @return A list of AffiliateHierarchy objects for active parent
     *         affiliates. @AIGeneratedComment.
     */
    public static List<AffiliateHierarchy> getAllActiveParentsAffiliateHierarchies()
    {
        return getService().getAllActiveParentsAffiliateHierarchies();
    }


    /**
     * Retrieves the entire hierarchy of child affiliates for a given root parent
     * affiliate. This method returns a list of AffiliateHierarchy objects for all
     * descendants of the specified root parent.
     *
     * @param rootParent The index of the root parent affiliate.
     * @return A list of AffiliateHierarchy objects representing the descendants
     *         hierarchy. @AIGeneratedComment.
     */
    public static List<AffiliateHierarchy> getAllChildByRootParent(long rootParent)
    {
        return getService().getAllChildByRootParent(rootParent);
    }


    /**
     * Retrieves a list of all parent affiliate IDs in the hierarchy for the given
     * affiliate index. The method recursively explores the affiliate hierarchy upwards
     * and accumulates the parent IDs.
     *
     * @param affiliateIndex The index of the affiliate for which to find the parent
     *            hierarchy.
     * @param parents The list to accumulate the parent IDs into.
     * @return A list of parent affiliate IDs. @AIGeneratedComment.
     */
    public static List<Long> getAllParentHierarchyOfAffiliate(Long affiliateIndex, List<Long> parents)
    {
        return getService().getAllParentHierarchyOfAffiliate(affiliateIndex, parents);
    }


    /**
     * Retrieves all affiliate hierarchies for parent affiliates regardless of their
     * active status. This method returns a list of AffiliateHierarchy objects
     * representing the complete structure of parents.
     *
     * @return A list of AffiliateHierarchy objects for all parent
     *         affiliates. @AIGeneratedComment.
     */
    public static List<AffiliateHierarchy> getAllParentsAffiliateHierarchies()
    {
        return getService().getAllParentsAffiliateHierarchies();
    }


    /**
     * Recursively retrieves all active affiliates in the upward hierarchy starting from
     * the given parent affiliate index. The results are accumulated in the provided list
     * of upward affiliates.
     *
     * @param parentAffiliateIndex The index of the parent affiliate from which to start
     *            the upward traversal.
     * @param upwardAffiliateList The list to populate with the active affiliates found
     *            during the upward traversal. @AIGeneratedComment.
     */
    public static void getAllUpwardActiveAffiliates(Long parentAffiliateIndex, List<com.alepo.se.crm.reseller.model.Affiliates> upwardAffiliateList)
    {
        getService().getAllUpwardActiveAffiliates(parentAffiliateIndex, upwardAffiliateList);
    }


    /**
     * Retrieves a list of child affiliates for a given parent affiliate index. This
     * method throws a SystemException if the retrieval process fails.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliates.
     * @return A list of Affiliates that are direct children of the specified parent
     *         affiliate.
     * @throws SystemException If there is an exception during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static List<com.alepo.se.crm.reseller.model.Affiliates> getChildAffiliate(Long parentAffiliateIndex) throws SystemException
    {
        return getService().getChildAffiliate(parentAffiliateIndex);
    }


    /**
     * Retrieves all child affiliates for a given parent affiliate index and populates the
     * provided list. This method throws a SystemException if the retrieval process fails.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliates.
     * @param childAffiliateList The list to populate with the retrieved child affiliates.
     * @throws SystemException If there is an exception during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList) throws SystemException
    {
        getService().getChildAffiliate(parentAffiliateIndex, childAffiliateList);
    }


    /**
     * Retrieves child affiliates for the given parent affiliate index and populates the
     * provided list up to a specified limit. This method is limited by the
     * numberOfAllowedChild parameter to control the number of child affiliates retrieved.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliates.
     * @param childAffiliateList The list to populate with the retrieved child affiliates.
     * @param numberOfAllowedChild The maximum number of child affiliates to
     *            retrieve. @AIGeneratedComment.
     */
    public static void getChildAffiliate(Long parentAffiliateIndex, List<AffiliateHierarchy> childAffiliateList, long numberOfAllowedChild)
            throws SystemException
    {
        getService().getChildAffiliate(parentAffiliateIndex, childAffiliateList, numberOfAllowedChild);
    }


    /**
     * Retrieves the indices of all child affiliates for a given parent affiliate index
     * and populates the provided set. This method is useful for avoiding duplicate
     * entries and throws a SystemException if the retrieval fails.
     *
     * @param parentAffiliateIndex The index of the parent affiliate for which to retrieve
     *            child affiliate indices.
     * @param childAffiliateSet The set to populate with the indices of the retrieved
     *            child affiliates.
     * @throws SystemException If there is an exception during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static void getChildAffiliate(Long parentAffiliateIndex, Set<Long> childAffiliateSet) throws SystemException
    {
        getService().getChildAffiliate(parentAffiliateIndex, childAffiliateSet);
    }


    /**
     * Retrieves the hierarchy data for a child affiliate given its index. This method
     * throws an AlepoRollBackException if there is an error during data retrieval.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve hierarchy
     *            data.
     * @return A string representing the hierarchy data of the specified child affiliate.
     * @throws AlepoRollBackException If there is an error during the retrieval of
     *             hierarchy data. @AIGeneratedComment.
     */
    public static String getChildHierarchyData(Long affiliateIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getChildHierarchyData(affiliateIndex);
    }


    /**
     * Retrieves a list of co-affiliates that share the same parent in the affiliate
     * hierarchy.
     *
     * @param affiliateIndex The index of the affiliate for which to find co-affiliates.
     * @return A list of Affiliates that are on the same level and share the same parent
     *         in the hierarchy. @AIGeneratedComment.
     */
    public static List<com.alepo.se.crm.reseller.model.Affiliates> getCoAffiliateInHierarchy(Long affiliateIndex)
    {
        return getService().getCoAffiliateInHierarchy(affiliateIndex);
    }


    /**
     * Retrieves a list of immediate child affiliates for a given affiliate index. This is
     * used to obtain the next level of children in the affiliate hierarchy.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve immediate
     *            child affiliates.
     * @return A list of AffiliateHierarchy representing the immediate child
     *         affiliates. @AIGeneratedComment.
     */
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


    /**
     * Retrieves the hierarchy of affiliates above the given affiliate index, moving
     * upwards. This method returns a list of Affiliates that are part of the hierarchy
     * above the specified affiliate.
     *
     * @param affiliateIndex The affiliate index from which to start the upward hierarchy
     *            retrieval.
     * @return A list of Affiliates representing the upward
     *         hierarchy. @AIGeneratedComment.
     */
    public static List<com.alepo.se.crm.reseller.model.Affiliates> getUpwardsAffiliateHierarchy(Long affiliateIndex)
    {
        return getService().getUpwardsAffiliateHierarchy(affiliateIndex);
    }


    /**
     * Checks if the affiliate identified by the given index has any child affiliates.
     *
     * @param affiliateIndex The index of the affiliate to check for children.
     * @return True if the affiliate has one or more children, false otherwise.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs. @AIGeneratedComment.
     */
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
     * Updates the root parent status of all child affiliates based on the given
     * hierarchy. If the affiliate was previously a root, the method adjusts the child
     * affiliates accordingly.
     *
     * @param affiliateHierarchy The hierarchy to update.
     * @param wasRoot A boolean indicating if the affiliate was previously considered a
     *            root. @AIGeneratedComment.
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