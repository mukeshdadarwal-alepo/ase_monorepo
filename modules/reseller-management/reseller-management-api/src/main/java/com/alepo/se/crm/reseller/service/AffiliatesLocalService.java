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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;
import com.alepo.se.extension.model.SystemUserExtended;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for Affiliates. Methods of this service will not
 * have security checks based on the propagated JAAS credentials because this service can
 * only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface AffiliatesLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the affiliates local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * AffiliatesLocalServiceUtil} if injection and service tracking are not available.
     */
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
    @Indexable(type = IndexableType.REINDEX)
    public Affiliates addAffiliates(Affiliates affiliates);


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
    public Affiliates createAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Creates a new affiliates with the primary key. Does not add the affiliates to the
     * database.
     *
     * @param affiliateIndex the primary key for the new affiliates
     * @return the new affiliates
     */
    @Transactional(enabled = false)
    public Affiliates createAffiliates(long affiliateIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public Affiliates deleteAffiliates(Affiliates affiliates) throws AlepoRollBackException, PortalException, SystemException;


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
    @Indexable(type = IndexableType.DELETE)
    public Affiliates deleteAffiliates(long affiliateIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    /**
     * Fetches a map of active system users' IDs and names associated with a particular
     * affiliate.
     *
     * @param affiliateIndex The index of the affiliate to filter active system users.
     * @return A map of user IDs to user names.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Long, String> fetchActiveSystemUsersByAffiliateIndex(long affiliateIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates fetchAffiliates(long affiliateIndex);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates fetchByMobileNumber(String mobileNumber);


    /**
     * Retrieves an extended list of system users associated with a specific affiliate.
     *
     * @param affiliates The affiliate entity to filter system users.
     * @return A list of extended system user entities.
     * @throws SystemException If there is a system-level error.
     * @throws PortalException If there is a portal-level error. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SystemUserExtended> fetchSystemUserExtendedByAffiliateIndex(Affiliates affiliates) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns the affiliates with the primary key.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates
     * @throws PortalException if a affiliates with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates getAffiliates(long affiliateIndex) throws PortalException;


    /**
     * Fetches an affiliate entity by its name.
     *
     * @param affiliateName The name of the affiliate to retrieve.
     * @return The affiliate entity with the given name, or null if it does not exist.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates getAffiliates(String affiliateName) throws SystemException;


    /**
     * Retrieves an affiliate entity based on a service identifier.
     *
     * @param serviceIdentifier The service identifier used to locate the affiliate.
     * @return The affiliate entity associated with the given service identifier, or null
     *         if not found.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates getAffiliatesByServiceIdentifier(String serviceIdentifier) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Affiliates> getAffiliateses(int start, int end);


    /**
     * Returns the number of affiliateses.
     *
     * @return the number of affiliateses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getAffiliatesesCount();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Affiliates> getAllAffiliateListByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy) throws AlepoRollBackException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, String> getAllAffiliateMapByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy) throws AlepoRollBackException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isCurrentStatus(Long affiliateIndex, int status) throws PortalException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public Affiliates updateAffiliates(Affiliates affiliates);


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
    public Affiliates updateAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Validates the existence of an affiliate by its name and returns its identifier.
     *
     * @param affiliateName The name of the affiliate to validate.
     * @return The identifier of the validated affiliate.
     * @throws SystemException If there is an issue accessing the system
     *             data. @AIGeneratedComment.
     */
    public long validateAffiliate(String affiliateName) throws SystemException;
}