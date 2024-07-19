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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AffiliateHierarchyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateHierarchyLocalService
 * @generated
 */
public class AffiliateHierarchyLocalServiceWrapper implements AffiliateHierarchyLocalService, ServiceWrapper<AffiliateHierarchyLocalService>
{

    public AffiliateHierarchyLocalServiceWrapper(AffiliateHierarchyLocalService affiliateHierarchyLocalService)
    {
        _affiliateHierarchyLocalService = affiliateHierarchyLocalService;
    }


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
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy addAffiliateHierarchy(
            com.alepo.se.crm.reseller.model.AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _affiliateHierarchyLocalService.addAffiliateHierarchy(affiliateHierarchy);
    }


    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy addAffiliateHierarchyForUpdate(
            com.alepo.se.crm.reseller.model.AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _affiliateHierarchyLocalService.addAffiliateHierarchyForUpdate(affiliateHierarchy);
    }


    /**
     * fetches list of child affiliates with account status
     *
     * @param parentAffiliateIndex
     * @param accountStatus
     * @param isExistStatus
     * @param childStatesExist
     */
    @Override
    public void checkChildAffiliateExistWithAccountStatus(Long parentAffiliateIndex, javax.xml.rpc.holders.BooleanHolder isExistStatus,
            java.util.List<Integer> childStatesExist)
    {
        _affiliateHierarchyLocalService.checkChildAffiliateExistWithAccountStatus(parentAffiliateIndex, isExistStatus, childStatesExist);
    }


    /**
     * check child affiliates with input status exists or not
     *
     * @param parentAffiliateIndex
     */
    @Override
    public boolean checkChildAffiliateExistWithStatus(Long parentAffiliateIndex, java.util.List<Integer> childStatesExist)
    {
        return _affiliateHierarchyLocalService.checkChildAffiliateExistWithStatus(parentAffiliateIndex, childStatesExist);
    }


    /**
     * Creates a new affiliate hierarchy with the primary key. Does not add the affiliate
     * hierarchy to the database.
     *
     * @param affiliateIndex the primary key for the new affiliate hierarchy
     * @return the new affiliate hierarchy
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy createAffiliateHierarchy(long affiliateIndex)
    {
        return _affiliateHierarchyLocalService.createAffiliateHierarchy(affiliateIndex);
    }


    @Override
    public void createOrUpdateHierarchy(long childAffiliateIndex, long parentAffiliateIndex, long level)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, Exception
    {
        _affiliateHierarchyLocalService.createOrUpdateHierarchy(childAffiliateIndex, parentAffiliateIndex, level);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateHierarchyLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy deleteAffiliateHierarchy(
            com.alepo.se.crm.reseller.model.AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _affiliateHierarchyLocalService.deleteAffiliateHierarchy(affiliateHierarchy);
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
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy deleteAffiliateHierarchy(long affiliateIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateHierarchyLocalService.deleteAffiliateHierarchy(affiliateIndex);
    }


    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy deleteAffiliateHierarchyForUpdate(
            com.alepo.se.crm.reseller.model.AffiliateHierarchy affiliateHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _affiliateHierarchyLocalService.deleteAffiliateHierarchyForUpdate(affiliateHierarchy);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateHierarchyLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _affiliateHierarchyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _affiliateHierarchyLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _affiliateHierarchyLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _affiliateHierarchyLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _affiliateHierarchyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _affiliateHierarchyLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _affiliateHierarchyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy fetchAffiliateHierarchy(long affiliateIndex)
    {
        return _affiliateHierarchyLocalService.fetchAffiliateHierarchy(affiliateIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _affiliateHierarchyLocalService.getActionableDynamicQuery();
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
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> getAffiliateHierarchies(int start, int end)
    {
        return _affiliateHierarchyLocalService.getAffiliateHierarchies(start, end);
    }


    /**
     * Returns the number of affiliate hierarchies.
     *
     * @return the number of affiliate hierarchies
     */
    @Override
    public int getAffiliateHierarchiesCount()
    {
        return _affiliateHierarchyLocalService.getAffiliateHierarchiesCount();
    }


    /**
     * Returns the affiliate hierarchy with the primary key.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy
     * @throws PortalException if a affiliate hierarchy with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy getAffiliateHierarchy(long affiliateIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateHierarchyLocalService.getAffiliateHierarchy(affiliateIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> getAffiliateHierarchyByRootParentAndLevel(Long rootAffiliateIndex,
            int level)
    {
        return _affiliateHierarchyLocalService.getAffiliateHierarchyByRootParentAndLevel(rootAffiliateIndex, level);
    }


    /**
     * fetches list of active affiliates records of the given parent affiliate
     *
     * @param parentAffiliateIndex
     * @param childAffiliateList
     */
    @Override
    public void getAllActiveChildAffiliates(Long parentAffiliateIndex, java.util.List<com.alepo.se.crm.reseller.model.Affiliates> childAffiliateList)
    {
        _affiliateHierarchyLocalService.getAllActiveChildAffiliates(parentAffiliateIndex, childAffiliateList);
    }


    /**
     * fetches list of active affiliates records of the given parent affiliate
     *
     * @param parentAffiliateIndex
     * @param childAffiliateList
     */
    @Override
    public void getAllActiveChildAffiliates(Long parentAffiliateIndex, java.util.List<com.alepo.se.crm.reseller.model.Affiliates> childAffiliateList,
            int partnerType)
    {
        _affiliateHierarchyLocalService.getAllActiveChildAffiliates(parentAffiliateIndex, childAffiliateList, partnerType);
    }


    /**
     * fetches list of active affiliates hierarchy records starting from parent affiliate
     * to the end point affiliate passed
     *
     * @param parentAffiliateIndex
     * @param childAffiliateList
     * @param endPointAffiliateIndex
     */
    @Override
    public void getAllActiveChildAffiliateUptoCurrentAffiliate(Long parentAffiliateIndex,
            java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> childAffiliateList, Long endPointAffiliateIndex)
    {
        _affiliateHierarchyLocalService.getAllActiveChildAffiliateUptoCurrentAffiliate(parentAffiliateIndex, childAffiliateList,
                endPointAffiliateIndex);
    }


    /**
     * Fetch all active records having number of child Allowed are more than zero.
     *
     * @return List<AffiliateHierarchy>
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> getAllActiveParentsAffiliateHierarchies()
    {
        return _affiliateHierarchyLocalService.getAllActiveParentsAffiliateHierarchies();
    }


    /**
     * Fetch all records having number of child Allowed are more than zero.
     *
     * @return
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> getAllChildByRootParent(long rootParent)
    {
        return _affiliateHierarchyLocalService.getAllChildByRootParent(rootParent);
    }


    @Override
    public java.util.List<Long> getAllParentHierarchyOfAffiliate(Long affiliateIndex, java.util.List<Long> parents)
    {
        return _affiliateHierarchyLocalService.getAllParentHierarchyOfAffiliate(affiliateIndex, parents);
    }


    /**
     * Fetch all records having number of child Allowed are more than zero.
     *
     * @return
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> getAllParentsAffiliateHierarchies()
    {
        return _affiliateHierarchyLocalService.getAllParentsAffiliateHierarchies();
    }


    /**
     * @param parentAffiliateIndex
     * @param upwardAffiliateList
     */
    @Override
    public void getAllUpwardActiveAffiliates(Long parentAffiliateIndex,
            java.util.List<com.alepo.se.crm.reseller.model.Affiliates> upwardAffiliateList)
    {
        _affiliateHierarchyLocalService.getAllUpwardActiveAffiliates(parentAffiliateIndex, upwardAffiliateList);
    }


    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.Affiliates> getChildAffiliate(Long parentAffiliateIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliateHierarchyLocalService.getChildAffiliate(parentAffiliateIndex);
    }


    @Override
    public void getChildAffiliate(Long parentAffiliateIndex, java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> childAffiliateList)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        _affiliateHierarchyLocalService.getChildAffiliate(parentAffiliateIndex, childAffiliateList);
    }


    @Override
    public void getChildAffiliate(Long parentAffiliateIndex, java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> childAffiliateList,
            long numberOfAllowedChild) throws com.liferay.portal.kernel.exception.SystemException
    {
        _affiliateHierarchyLocalService.getChildAffiliate(parentAffiliateIndex, childAffiliateList, numberOfAllowedChild);
    }


    @Override
    public void getChildAffiliate(Long parentAffiliateIndex, java.util.Set<Long> childAffiliateSet)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        _affiliateHierarchyLocalService.getChildAffiliate(parentAffiliateIndex, childAffiliateSet);
    }


    @Override
    public String getChildHierarchyData(Long affiliateIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _affiliateHierarchyLocalService.getChildHierarchyData(affiliateIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.Affiliates> getCoAffiliateInHierarchy(Long affiliateIndex)
    {
        return _affiliateHierarchyLocalService.getCoAffiliateInHierarchy(affiliateIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.AffiliateHierarchy> getImmediateChildAffiliate(Long affiliateIndex)
    {
        return _affiliateHierarchyLocalService.getImmediateChildAffiliate(affiliateIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _affiliateHierarchyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _affiliateHierarchyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliateHierarchyLocalService.getPersistedModel(primaryKeyObj);
    }


    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.Affiliates> getUpwardsAffiliateHierarchy(Long affiliateIndex)
    {
        return _affiliateHierarchyLocalService.getUpwardsAffiliateHierarchy(affiliateIndex);
    }


    @Override
    public boolean hasChild(Long affiliateIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliateHierarchyLocalService.hasChild(affiliateIndex);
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
    @Override
    public com.alepo.se.crm.reseller.model.AffiliateHierarchy updateAffiliateHierarchy(
            com.alepo.se.crm.reseller.model.AffiliateHierarchy affiliateHierarchy)
    {
        return _affiliateHierarchyLocalService.updateAffiliateHierarchy(affiliateHierarchy);
    }


    /**
     * Updates RootParent affiliate for all children.
     *
     * @param affiliateHierarchy
     * @throws Exception
     */
    @Override
    public void updateRootParentOfAllChildren(com.alepo.se.crm.reseller.model.AffiliateHierarchy affiliateHierarchy, boolean wasRoot)
    {
        _affiliateHierarchyLocalService.updateRootParentOfAllChildren(affiliateHierarchy, wasRoot);
    }


    @Override
    public AffiliateHierarchyLocalService getWrappedService()
    {
        return _affiliateHierarchyLocalService;
    }


    @Override
    public void setWrappedService(AffiliateHierarchyLocalService affiliateHierarchyLocalService)
    {
        _affiliateHierarchyLocalService = affiliateHierarchyLocalService;
    }

    private AffiliateHierarchyLocalService _affiliateHierarchyLocalService;
}