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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.PromotionalOffer;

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
 * The persistence utility for the promotional offer service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PromotionalOfferPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalOfferPersistence
 * @generated
 */
public class PromotionalOfferUtil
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
    public static void clearCache(PromotionalOffer promotionalOffer)
    {
        getPersistence().clearCache(promotionalOffer);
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
    public static Map<Serializable, PromotionalOffer> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PromotionalOffer> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PromotionalOffer> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PromotionalOffer> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PromotionalOffer> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PromotionalOffer update(PromotionalOffer promotionalOffer)
    {
        return getPersistence().update(promotionalOffer);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PromotionalOffer update(PromotionalOffer promotionalOffer, ServiceContext serviceContext)
    {
        return getPersistence().update(promotionalOffer, serviceContext);
    }


    /**
     * Returns all the promotional offers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching promotional offers
     */
    public static List<PromotionalOffer> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @return the range of matching promotional offers
     */
    public static List<PromotionalOffer> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching promotional offers
     */
    public static List<PromotionalOffer> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching promotional offers
     */
    public static List<PromotionalOffer> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalOffer> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional offer
     * @throws NoSuchPromotionalOfferException if a matching promotional offer could not
     *             be found
     */
    public static PromotionalOffer findByCompanyId_First(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPromotionalOfferException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional offer, or <code>null</code> if a matching
     *         promotional offer could not be found
     */
    public static PromotionalOffer fetchByCompanyId_First(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional offer
     * @throws NoSuchPromotionalOfferException if a matching promotional offer could not
     *             be found
     */
    public static PromotionalOffer findByCompanyId_Last(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPromotionalOfferException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional offer, or <code>null</code> if a matching
     *         promotional offer could not be found
     */
    public static PromotionalOffer fetchByCompanyId_Last(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the promotional offers before and after the current promotional offer in
     * the ordered set where companyId = &#63;.
     *
     * @param promotionalOfferIndex the primary key of the current promotional offer
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next promotional offer
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    public static PromotionalOffer[] findByCompanyId_PrevAndNext(long promotionalOfferIndex, long companyId,
            OrderByComparator<PromotionalOffer> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPromotionalOfferException
    {
        return getPersistence().findByCompanyId_PrevAndNext(promotionalOfferIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the promotional offers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of promotional offers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching promotional offers
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the promotional offer in the entity cache if it is enabled.
     *
     * @param promotionalOffer the promotional offer
     */
    public static void cacheResult(PromotionalOffer promotionalOffer)
    {
        getPersistence().cacheResult(promotionalOffer);
    }


    /**
     * Caches the promotional offers in the entity cache if it is enabled.
     *
     * @param promotionalOffers the promotional offers
     */
    public static void cacheResult(List<PromotionalOffer> promotionalOffers)
    {
        getPersistence().cacheResult(promotionalOffers);
    }


    /**
     * Creates a new promotional offer with the primary key. Does not add the promotional
     * offer to the database.
     *
     * @param promotionalOfferIndex the primary key for the new promotional offer
     * @return the new promotional offer
     */
    public static PromotionalOffer create(long promotionalOfferIndex)
    {
        return getPersistence().create(promotionalOfferIndex);
    }


    /**
     * Removes the promotional offer with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer that was removed
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    public static PromotionalOffer remove(long promotionalOfferIndex) throws com.alepo.se.crm.pc.exception.NoSuchPromotionalOfferException
    {
        return getPersistence().remove(promotionalOfferIndex);
    }


    public static PromotionalOffer updateImpl(PromotionalOffer promotionalOffer)
    {
        return getPersistence().updateImpl(promotionalOffer);
    }


    /**
     * Returns the promotional offer with the primary key or throws a
     * <code>NoSuchPromotionalOfferException</code> if it could not be found.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    public static PromotionalOffer findByPrimaryKey(long promotionalOfferIndex) throws com.alepo.se.crm.pc.exception.NoSuchPromotionalOfferException
    {
        return getPersistence().findByPrimaryKey(promotionalOfferIndex);
    }


    /**
     * Returns the promotional offer with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer, or <code>null</code> if a promotional offer with the
     *         primary key could not be found
     */
    public static PromotionalOffer fetchByPrimaryKey(long promotionalOfferIndex)
    {
        return getPersistence().fetchByPrimaryKey(promotionalOfferIndex);
    }


    /**
     * Returns all the promotional offers.
     *
     * @return the promotional offers
     */
    public static List<PromotionalOffer> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @return the range of promotional offers
     */
    public static List<PromotionalOffer> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of promotional offers
     */
    public static List<PromotionalOffer> findAll(int start, int end, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of promotional offers
     */
    public static List<PromotionalOffer> findAll(int start, int end, OrderByComparator<PromotionalOffer> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the promotional offers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of promotional offers.
     *
     * @return the number of promotional offers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PromotionalOfferPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PromotionalOfferPersistence, PromotionalOfferPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PromotionalOfferPersistence.class);
        ServiceTracker<PromotionalOfferPersistence, PromotionalOfferPersistence> serviceTracker = new ServiceTracker<PromotionalOfferPersistence, PromotionalOfferPersistence>(
                bundle.getBundleContext(), PromotionalOfferPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}