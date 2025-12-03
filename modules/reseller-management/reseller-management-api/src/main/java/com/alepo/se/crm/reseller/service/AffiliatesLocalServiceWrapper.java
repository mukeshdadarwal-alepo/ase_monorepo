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
 * Provides a wrapper for {@link AffiliatesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatesLocalService
 * @generated
 */
public class AffiliatesLocalServiceWrapper implements AffiliatesLocalService, ServiceWrapper<AffiliatesLocalService>
{

    public AffiliatesLocalServiceWrapper(AffiliatesLocalService affiliatesLocalService)
    {
        _affiliatesLocalService = affiliatesLocalService;
    }


    /**
     * Adds the affiliates to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliates the affiliates
     * @return the affiliates that was added
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates addAffiliates(com.alepo.se.crm.reseller.model.Affiliates affiliates)
    {
        return _affiliatesLocalService.addAffiliates(affiliates);
    }


    /**
     * Creates a new Affiliates instance and associates it with a subscriber and
     * subscriber details.
     *
     * This method persists a new Affiliates record in the database along with its related
     * AffiliateSubscriber and AffiliateSubscriberDetail data. It is used to create a new
     * affiliation record with the necessary associations in place.
     *
     * @param affiliates The Affiliates instance to create.
     * @param subscriber The AffiliateSubscriber associated with the Affiliates instance.
     * @param subscriberDetail The AffiliateSubscriberDetail associated with the
     *            AffiliateSubscriber.
     * @return The newly created Affiliates instance with its
     *         associations. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates createAffiliates(com.alepo.se.crm.reseller.model.Affiliates affiliates,
            com.alepo.se.crm.reseller.vo.AffiliateSubscriber subscriber, com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.createAffiliates(affiliates, subscriber, subscriberDetail);
    }


    /**
     * Creates a new affiliates with the primary key. Does not add the affiliates to the
     * database.
     *
     * @param affiliateIndex the primary key for the new affiliates
     * @return the new affiliates
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates createAffiliates(long affiliateIndex)
    {
        return _affiliatesLocalService.createAffiliates(affiliateIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the affiliates from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliates the affiliates
     * @return the affiliates that was removed
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates deleteAffiliates(com.alepo.se.crm.reseller.model.Affiliates affiliates)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.deleteAffiliates(affiliates);
    }


    /**
     * Deletes the affiliates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates that was removed
     * @throws PortalException if a affiliates with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates deleteAffiliates(long affiliateIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatesLocalService.deleteAffiliates(affiliateIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _affiliatesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _affiliatesLocalService.dynamicQuery();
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
        return _affiliatesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliatesModelImpl</code>.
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
        return _affiliatesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliatesModelImpl</code>.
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
        return _affiliatesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _affiliatesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _affiliatesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Fetches a map of active system users' IDs and names associated with a particular
     * affiliate.
     *
     * @param affiliateIndex The index of the affiliate to filter active system users.
     * @return A map of user IDs to user names.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<Long, String> fetchActiveSystemUsersByAffiliateIndex(long affiliateIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.fetchActiveSystemUsersByAffiliateIndex(affiliateIndex);
    }


    @Override
    public com.alepo.se.crm.reseller.model.Affiliates fetchAffiliates(long affiliateIndex)
    {
        return _affiliatesLocalService.fetchAffiliates(affiliateIndex);
    }


    /**
     * Fetches an Affiliates instance based on the provided mobile number.
     *
     * This method retrieves the Affiliates record that is associated with the given
     * mobile number. If no matching record is found, it may return null.
     *
     * @param mobileNumber The mobile number associated with the Affiliates record to
     *            fetch.
     * @return The Affiliates instance associated with the mobile number, or null if not
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates fetchByMobileNumber(String mobileNumber)
    {
        return _affiliatesLocalService.fetchByMobileNumber(mobileNumber);
    }


    /**
     * Retrieves an extended list of system users associated with a specific affiliate.
     *
     * @param affiliates The affiliate entity to filter system users.
     * @return A list of extended system user entities.
     * @throws SystemException If there is a system-level error.
     * @throws PortalException If there is a portal-level error. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.SystemUserExtended> fetchSystemUserExtendedByAffiliateIndex(
            com.alepo.se.crm.reseller.model.Affiliates affiliates)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.fetchSystemUserExtendedByAffiliateIndex(affiliates);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _affiliatesLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the affiliates with the primary key.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates
     * @throws PortalException if a affiliates with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates getAffiliates(long affiliateIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatesLocalService.getAffiliates(affiliateIndex);
    }


    /**
     * Fetches an affiliate entity by its name.
     *
     * @param affiliateName The name of the affiliate to retrieve.
     * @return The affiliate entity with the given name, or null if it does not exist.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates getAffiliates(String affiliateName) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.getAffiliates(affiliateName);
    }


    /**
     * Retrieves an affiliate entity based on a service identifier.
     *
     * @param serviceIdentifier The service identifier used to locate the affiliate.
     * @return The affiliate entity associated with the given service identifier, or null
     *         if not found.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates getAffiliatesByServiceIdentifier(String serviceIdentifier)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.getAffiliatesByServiceIdentifier(serviceIdentifier);
    }


    /**
     * Returns a range of all the affiliateses.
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of affiliateses
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.Affiliates> getAffiliateses(int start, int end)
    {
        return _affiliatesLocalService.getAffiliateses(start, end);
    }


    /**
     * Returns the number of affiliateses.
     *
     * @return the number of affiliateses
     */
    @Override
    public int getAffiliatesesCount()
    {
        return _affiliatesLocalService.getAffiliatesesCount();
    }


    /**
     * Retrieves a list of all affiliates filtered by partner category and transfer rules.
     *
     * @param affiliateIndex The index of the affiliate to base the search on.
     * @param allowExternalToInternalTransfers Flag indicating if external to internal
     *            transfers are allowed.
     * @param transferFromAffiliateIndex The index of the affiliate from which transfers
     *            are allowed.
     * @param allowTransfersUpwardsInHierarchy Flag indicating if transfers upwards in the
     *            hierarchy are allowed.
     * @return A list of affiliates that meet the filtering criteria.
     * @throws AlepoRollBackException If an error occurs that necessitates a transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.reseller.model.Affiliates> getAllAffiliateListByPartnerCategory(Long affiliateIndex,
            boolean allowExternalToInternalTransfers, Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _affiliatesLocalService.getAllAffiliateListByPartnerCategory(affiliateIndex, allowExternalToInternalTransfers,
                transferFromAffiliateIndex, allowTransfersUpwardsInHierarchy);
    }


    /**
     * Constructs a map of all affiliates by their partner category with consideration for
     * specific transfer rules.
     *
     * @param affiliateIndex The index of the affiliate to base the search on.
     * @param allowExternalToInternalTransfers Flag indicating if external to internal
     *            transfers are allowed.
     * @param transferFromAffiliateIndex The index of the affiliate from which transfers
     *            are allowed.
     * @param allowTransfersUpwardsInHierarchy Flag indicating if transfers upwards in the
     *            hierarchy are allowed.
     * @return A map where the keys are affiliate names and the values are their string
     *         representations.
     * @throws AlepoRollBackException If an error occurs that necessitates a transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, String> getAllAffiliateMapByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _affiliatesLocalService.getAllAffiliateMapByPartnerCategory(affiliateIndex, allowExternalToInternalTransfers,
                transferFromAffiliateIndex, allowTransfersUpwardsInHierarchy);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _affiliatesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _affiliatesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _affiliatesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Checks if the current status of an affiliate matches the provided status code.
     *
     * @param affiliateIndex The index of the affiliate to check the status for.
     * @param status The status code to compare against the affiliate's current status.
     * @return True if the current status matches the provided status code, false
     *         otherwise.
     * @throws PortalException If there is a portal-level error.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public boolean isCurrentStatus(Long affiliateIndex, int status)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.isCurrentStatus(affiliateIndex, status);
    }


    /**
     * Updates the affiliates in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AffiliatesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param affiliates the affiliates
     * @return the affiliates that was updated
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates updateAffiliates(com.alepo.se.crm.reseller.model.Affiliates affiliates)
    {
        return _affiliatesLocalService.updateAffiliates(affiliates);
    }


    /**
     * Updates an existing Affiliates instance and its associated subscriber and
     * subscriber details.
     *
     * This method modifies an existing Affiliates record in the database. It also updates
     * the related AffiliateSubscriber and AffiliateSubscriberDetail records to ensure
     * that all associated data is kept in sync.
     *
     * @param affiliates The Affiliates instance to update.
     * @param subscriber The AffiliateSubscriber associated with the Affiliates instance.
     * @param subscriberDetail The AffiliateSubscriberDetail associated with the
     *            AffiliateSubscriber.
     * @return The updated Affiliates instance with refreshed
     *         associations. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.reseller.model.Affiliates updateAffiliates(com.alepo.se.crm.reseller.model.Affiliates affiliates,
            com.alepo.se.crm.reseller.vo.AffiliateSubscriber subscriber, com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _affiliatesLocalService.updateAffiliates(affiliates, subscriber, subscriberDetail);
    }


    /**
     * Validates the existence of an affiliate by its name and returns its identifier.
     *
     * @param affiliateName The name of the affiliate to validate.
     * @return The identifier of the validated affiliate.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    @Override
    public long validateAffiliate(String affiliateName) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _affiliatesLocalService.validateAffiliate(affiliateName);
    }


    @Override
    public AffiliatesLocalService getWrappedService()
    {
        return _affiliatesLocalService;
    }


    @Override
    public void setWrappedService(AffiliatesLocalService affiliatesLocalService)
    {
        _affiliatesLocalService = affiliatesLocalService;
    }

    private AffiliatesLocalService _affiliatesLocalService;
}