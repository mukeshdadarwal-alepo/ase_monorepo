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

import com.alepo.se.crm.reseller.model.Affiliates;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for Affiliates. This utility wraps
 * <code>com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatesLocalService
 * @generated
 */
public class AffiliatesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.reseller.service.impl.AffiliatesLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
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
    public static Affiliates addAffiliates(Affiliates affiliates)
    {
        return getService().addAffiliates(affiliates);
    }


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
    public static Affiliates createAffiliates(Affiliates affiliates, com.alepo.se.crm.reseller.vo.AffiliateSubscriber subscriber,
            com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().createAffiliates(affiliates, subscriber, subscriberDetail);
    }


    /**
     * Creates a new affiliates with the primary key. Does not add the affiliates to the
     * database.
     *
     * @param affiliateIndex the primary key for the new affiliates
     * @return the new affiliates
     */
    public static Affiliates createAffiliates(long affiliateIndex)
    {
        return getService().createAffiliates(affiliateIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static Affiliates deleteAffiliates(Affiliates affiliates)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().deleteAffiliates(affiliates);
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
    public static Affiliates deleteAffiliates(long affiliateIndex) throws PortalException
    {
        return getService().deleteAffiliates(affiliateIndex);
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
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliatesModelImpl</code>.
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


    /**
     * fetches the active system users from the affiliate Index.
     *
     * @param affiliateIndex the affiliateIndex
     * @throws SystemException the system exception
     */
    public static Map<Long, String> fetchActiveSystemUsersByAffiliateIndex(long affiliateIndex) throws SystemException
    {
        return getService().fetchActiveSystemUsersByAffiliateIndex(affiliateIndex);
    }


    public static Affiliates fetchAffiliates(long affiliateIndex)
    {
        return getService().fetchAffiliates(affiliateIndex);
    }


    public static Affiliates fetchByMobileNumber(String mobileNumber)
    {
        return getService().fetchByMobileNumber(mobileNumber);
    }


    /**
     * fetches the SystemUserExtended from affiliate Index.
     *
     * @param affiliates the affiliates
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public static List<com.alepo.se.extension.model.SystemUserExtended> fetchSystemUserExtendedByAffiliateIndex(Affiliates affiliates)
            throws PortalException, SystemException
    {
        return getService().fetchSystemUserExtendedByAffiliateIndex(affiliates);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the affiliates with the primary key.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates
     * @throws PortalException if a affiliates with the primary key could not be found
     */
    public static Affiliates getAffiliates(long affiliateIndex) throws PortalException
    {
        return getService().getAffiliates(affiliateIndex);
    }


    /**
     * Returns the affiliate name.
     *
     * @param affiliateName the affiliate name
     * @return affiliate Object
     * @throws SystemException the system exception
     */
    public static Affiliates getAffiliates(String affiliateName) throws SystemException
    {
        return getService().getAffiliates(affiliateName);
    }


    /**
     * Returns the affiliate by serviceIdentifier.
     *
     * @param phoneNumber the affiliate phone
     * @return affiliate Object
     * @throws SystemException the system exception
     */
    public static Affiliates getAffiliatesByServiceIdentifier(String serviceIdentifier) throws SystemException
    {
        return getService().getAffiliatesByServiceIdentifier(serviceIdentifier);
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
    public static List<Affiliates> getAffiliateses(int start, int end)
    {
        return getService().getAffiliateses(start, end);
    }


    /**
     * Returns the number of affiliateses.
     *
     * @return the number of affiliateses
     */
    public static int getAffiliatesesCount()
    {
        return getService().getAffiliatesesCount();
    }


    public static List<Affiliates> getAllAffiliateListByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getAllAffiliateListByPartnerCategory(affiliateIndex, allowExternalToInternalTransfers, transferFromAffiliateIndex,
                allowTransfersUpwardsInHierarchy);
    }


    public static Map<String, String> getAllAffiliateMapByPartnerCategory(Long affiliateIndex, boolean allowExternalToInternalTransfers,
            Long transferFromAffiliateIndex, boolean allowTransfersUpwardsInHierarchy)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getAllAffiliateMapByPartnerCategory(affiliateIndex, allowExternalToInternalTransfers, transferFromAffiliateIndex,
                allowTransfersUpwardsInHierarchy);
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


    public static boolean isCurrentStatus(Long affiliateIndex, int status) throws PortalException, SystemException
    {
        return getService().isCurrentStatus(affiliateIndex, status);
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
    public static Affiliates updateAffiliates(Affiliates affiliates)
    {
        return getService().updateAffiliates(affiliates);
    }


    public static Affiliates updateAffiliates(Affiliates affiliates, com.alepo.se.crm.reseller.vo.AffiliateSubscriber subscriber,
            com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        return getService().updateAffiliates(affiliates, subscriber, subscriberDetail);
    }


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
    public static long validateAffiliate(String affiliateName) throws SystemException
    {
        return getService().validateAffiliate(affiliateName);
    }


    public static AffiliatesLocalService getService()
    {
        return _service;
    }

    private static volatile AffiliatesLocalService _service;
}