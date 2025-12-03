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

import com.alepo.se.crm.reseller.model.Affiliates;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the affiliates service. This utility wraps
 * <code>com.alepo.se.crm.reseller.service.persistence.impl.AffiliatesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatesPersistence
 * @generated
 */
public class AffiliatesUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(Affiliates affiliates)
    {
        getPersistence().clearCache(affiliates);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, Affiliates> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Affiliates> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Affiliates> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Affiliates> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Affiliates update(Affiliates affiliates)
    {
        return getPersistence().update(affiliates);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Affiliates update(Affiliates affiliates, ServiceContext serviceContext)
    {
        return getPersistence().update(affiliates, serviceContext);
    }


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or throws
     * a <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByAffiliateName(String affiliateName, long companyId)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByAffiliateName(affiliateName, companyId);
    }


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public static Affiliates fetchByAffiliateName(String affiliateName, long companyId)
    {
        return getPersistence().fetchByAffiliateName(affiliateName, companyId);
    }


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public static Affiliates fetchByAffiliateName(String affiliateName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByAffiliateName(affiliateName, companyId, useFinderCache);
    }


    /**
     * Removes the affiliates where affiliateName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the affiliates that was removed
     */
    public static Affiliates removeByAffiliateName(String affiliateName, long companyId)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().removeByAffiliateName(affiliateName, companyId);
    }


    /**
     * Returns the number of affiliateses where affiliateName = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public static int countByAffiliateName(String affiliateName, long companyId)
    {
        return getPersistence().countByAffiliateName(affiliateName, companyId);
    }


    /**
     * Returns all the affiliateses where accountStatus = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    public static List<Affiliates> findByAccountStatus(int accountStatus, long companyId)
    {
        return getPersistence().findByAccountStatus(accountStatus, companyId);
    }


    /**
     * Returns a range of all the affiliateses where accountStatus = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    public static List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end)
    {
        return getPersistence().findByAccountStatus(accountStatus, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    public static List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().findByAccountStatus(accountStatus, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    public static List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAccountStatus(accountStatus, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByAccountStatus_First(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByAccountStatus_First(accountStatus, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    public static Affiliates fetchByAccountStatus_First(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().fetchByAccountStatus_First(accountStatus, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByAccountStatus_Last(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByAccountStatus_Last(accountStatus, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public static Affiliates fetchByAccountStatus_Last(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().fetchByAccountStatus_Last(accountStatus, companyId, orderByComparator);
    }


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where accountStatus = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public static Affiliates[] findByAccountStatus_PrevAndNext(long affiliateIndex, int accountStatus, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByAccountStatus_PrevAndNext(affiliateIndex, accountStatus, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliateses where accountStatus = &#63; and companyId = &#63; from
     * the database.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     */
    public static void removeByAccountStatus(int accountStatus, long companyId)
    {
        getPersistence().removeByAccountStatus(accountStatus, companyId);
    }


    /**
     * Returns the number of affiliateses where accountStatus = &#63; and companyId =
     * &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public static int countByAccountStatus(int accountStatus, long companyId)
    {
        return getPersistence().countByAccountStatus(accountStatus, companyId);
    }


    /**
     * Returns all the affiliateses where accountStatus = &#63; and partnerType = &#63;
     * and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    public static List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId)
    {
        return getPersistence().findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId);
    }


    /**
     * Returns a range of all the affiliateses where accountStatus = &#63; and partnerType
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    public static List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end)
    {
        return getPersistence().findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    public static List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    public static List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByAccountStatusAndPartnerType_First(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByAccountStatusAndPartnerType_First(accountStatus, partnerType, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    public static Affiliates fetchByAccountStatusAndPartnerType_First(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().fetchByAccountStatusAndPartnerType_First(accountStatus, partnerType, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByAccountStatusAndPartnerType_Last(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByAccountStatusAndPartnerType_Last(accountStatus, partnerType, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public static Affiliates fetchByAccountStatusAndPartnerType_Last(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().fetchByAccountStatusAndPartnerType_Last(accountStatus, partnerType, companyId, orderByComparator);
    }


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where accountStatus = &#63; and partnerType = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public static Affiliates[] findByAccountStatusAndPartnerType_PrevAndNext(long affiliateIndex, int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByAccountStatusAndPartnerType_PrevAndNext(affiliateIndex, accountStatus, partnerType, companyId,
                orderByComparator);
    }


    /**
     * Removes all the affiliateses where accountStatus = &#63; and partnerType = &#63;
     * and companyId = &#63; from the database.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     */
    public static void removeByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId)
    {
        getPersistence().removeByAccountStatusAndPartnerType(accountStatus, partnerType, companyId);
    }


    /**
     * Returns the number of affiliateses where accountStatus = &#63; and partnerType =
     * &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public static int countByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId)
    {
        return getPersistence().countByAccountStatusAndPartnerType(accountStatus, partnerType, companyId);
    }


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or throws a
     * <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByMobileNumber(String phone, long companyId) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByMobileNumber(phone, companyId);
    }


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public static Affiliates fetchByMobileNumber(String phone, long companyId)
    {
        return getPersistence().fetchByMobileNumber(phone, companyId);
    }


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public static Affiliates fetchByMobileNumber(String phone, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByMobileNumber(phone, companyId, useFinderCache);
    }


    /**
     * Removes the affiliates where phone = &#63; and companyId = &#63; from the database.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the affiliates that was removed
     */
    public static Affiliates removeByMobileNumber(String phone, long companyId) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().removeByMobileNumber(phone, companyId);
    }


    /**
     * Returns the number of affiliateses where phone = &#63; and companyId = &#63;.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public static int countByMobileNumber(String phone, long companyId)
    {
        return getPersistence().countByMobileNumber(phone, companyId);
    }


    /**
     * Returns all the affiliateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    public static List<Affiliates> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    public static List<Affiliates> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    public static List<Affiliates> findByCompanyId(long companyId, int start, int end, OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    public static List<Affiliates> findByCompanyId(long companyId, int start, int end, OrderByComparator<Affiliates> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByCompanyId_First(long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    public static Affiliates fetchByCompanyId_First(long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public static Affiliates findByCompanyId_Last(long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public static Affiliates fetchByCompanyId_Last(long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public static Affiliates[] findByCompanyId_PrevAndNext(long affiliateIndex, long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliateses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of affiliateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the affiliates in the entity cache if it is enabled.
     *
     * @param affiliates the affiliates
     */
    public static void cacheResult(Affiliates affiliates)
    {
        getPersistence().cacheResult(affiliates);
    }


    /**
     * Caches the affiliateses in the entity cache if it is enabled.
     *
     * @param affiliateses the affiliateses
     */
    public static void cacheResult(List<Affiliates> affiliateses)
    {
        getPersistence().cacheResult(affiliateses);
    }


    /**
     * Creates a new affiliates with the primary key. Does not add the affiliates to the
     * database.
     *
     * @param affiliateIndex the primary key for the new affiliates
     * @return the new affiliates
     */
    public static Affiliates create(long affiliateIndex)
    {
        return getPersistence().create(affiliateIndex);
    }


    /**
     * Removes the affiliates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates that was removed
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public static Affiliates remove(long affiliateIndex) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().remove(affiliateIndex);
    }


    public static Affiliates updateImpl(Affiliates affiliates)
    {
        return getPersistence().updateImpl(affiliates);
    }


    /**
     * Returns the affiliates with the primary key or throws a
     * <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public static Affiliates findByPrimaryKey(long affiliateIndex) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException
    {
        return getPersistence().findByPrimaryKey(affiliateIndex);
    }


    /**
     * Returns the affiliates with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates, or <code>null</code> if a affiliates with the primary key
     *         could not be found
     */
    public static Affiliates fetchByPrimaryKey(long affiliateIndex)
    {
        return getPersistence().fetchByPrimaryKey(affiliateIndex);
    }


    /**
     * Returns all the affiliateses.
     *
     * @return the affiliateses
     */
    public static List<Affiliates> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of affiliateses
     */
    public static List<Affiliates> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliateses
     */
    public static List<Affiliates> findAll(int start, int end, OrderByComparator<Affiliates> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliateses
     */
    public static List<Affiliates> findAll(int start, int end, OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the affiliateses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of affiliateses.
     *
     * @return the number of affiliateses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AffiliatesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AffiliatesPersistence, AffiliatesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AffiliatesPersistence.class);
        ServiceTracker<AffiliatesPersistence, AffiliatesPersistence> serviceTracker = new ServiceTracker<AffiliatesPersistence, AffiliatesPersistence>(
                bundle.getBundleContext(), AffiliatesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}