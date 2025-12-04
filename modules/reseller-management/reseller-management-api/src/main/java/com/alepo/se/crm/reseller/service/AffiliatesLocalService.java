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
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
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
     * Adds a new affiliate.
     *
     * @param affiliates the affiliates
     * @param subscriber the subscriber
     * @param subscriberDetail the subscriber detail
     * @return Return refresh object of affiliates
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * fetches the active system users from the affiliate Index.
     *
     * @param affiliateIndex the affiliateIndex
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Long, String> fetchActiveSystemUsersByAffiliateIndex(long affiliateIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates fetchAffiliates(long affiliateIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates fetchByMobileNumber(String mobileNumber);


    /**
     * fetches the SystemUserExtended from affiliate Index.
     *
     * @param affiliates the affiliates
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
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
     * Returns the affiliate name.
     *
     * @param affiliateName the affiliate name
     * @return affiliate Object
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Affiliates getAffiliates(String affiliateName) throws SystemException;


    /**
     * Returns the affiliate by serviceIdentifier.
     *
     * @param phoneNumber the affiliate phone
     * @return affiliate Object
     * @throws SystemException the system exception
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


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Affiliates> getAllAffiliateListByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy) throws AlepoRollBackException;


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


    public Affiliates updateAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Validates the affiliate name. Throws exception if affiliate name is not a valid
     * affiliate but if the affiliate name is valid, sets affiliate index in the users
     * details.
     *
     * @param affiliateName the affiliate name
     * @return the long
     * @throws NoSuchAffiliatesException the no such affiliates exception
     * @throws SystemException the system exception
     */
    public long validateAffiliate(String affiliateName) throws SystemException;
}