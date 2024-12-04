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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.model.MessageAttributes;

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
 * The persistence utility for the message attributes service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.MessageAttributesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see MessageAttributesPersistence
 * @generated
 */
public class MessageAttributesUtil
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
    public static void clearCache(MessageAttributes messageAttributes)
    {
        getPersistence().clearCache(messageAttributes);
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
    public static Map<Serializable, MessageAttributes> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<MessageAttributes> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<MessageAttributes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<MessageAttributes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<MessageAttributes> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static MessageAttributes update(MessageAttributes messageAttributes)
    {
        return getPersistence().update(messageAttributes);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static MessageAttributes update(MessageAttributes messageAttributes, ServiceContext serviceContext)
    {
        return getPersistence().update(messageAttributes, serviceContext);
    }


    /**
     * Returns all the message attributeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching message attributeses
     */
    public static List<MessageAttributes> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the message attributeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @return the range of matching message attributeses
     */
    public static List<MessageAttributes> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the message attributeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching message attributeses
     */
    public static List<MessageAttributes> findByCompanyId(long companyId, int start, int end, OrderByComparator<MessageAttributes> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the message attributeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching message attributeses
     */
    public static List<MessageAttributes> findByCompanyId(long companyId, int start, int end, OrderByComparator<MessageAttributes> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first message attributes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching message attributes
     * @throws NoSuchMessageAttributesException if a matching message attributes could not
     *             be found
     */
    public static MessageAttributes findByCompanyId_First(long companyId, OrderByComparator<MessageAttributes> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchMessageAttributesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first message attributes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching message attributes, or <code>null</code> if a matching
     *         message attributes could not be found
     */
    public static MessageAttributes fetchByCompanyId_First(long companyId, OrderByComparator<MessageAttributes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last message attributes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching message attributes
     * @throws NoSuchMessageAttributesException if a matching message attributes could not
     *             be found
     */
    public static MessageAttributes findByCompanyId_Last(long companyId, OrderByComparator<MessageAttributes> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchMessageAttributesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last message attributes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching message attributes, or <code>null</code> if a matching
     *         message attributes could not be found
     */
    public static MessageAttributes fetchByCompanyId_Last(long companyId, OrderByComparator<MessageAttributes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the message attributeses before and after the current message attributes in
     * the ordered set where companyId = &#63;.
     *
     * @param messageAttributeIndex the primary key of the current message attributes
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next message attributes
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    public static MessageAttributes[] findByCompanyId_PrevAndNext(long messageAttributeIndex, long companyId,
            OrderByComparator<MessageAttributes> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchMessageAttributesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(messageAttributeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the message attributeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of message attributeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching message attributeses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the message attributes in the entity cache if it is enabled.
     *
     * @param messageAttributes the message attributes
     */
    public static void cacheResult(MessageAttributes messageAttributes)
    {
        getPersistence().cacheResult(messageAttributes);
    }


    /**
     * Caches the message attributeses in the entity cache if it is enabled.
     *
     * @param messageAttributeses the message attributeses
     */
    public static void cacheResult(List<MessageAttributes> messageAttributeses)
    {
        getPersistence().cacheResult(messageAttributeses);
    }


    /**
     * Creates a new message attributes with the primary key. Does not add the message
     * attributes to the database.
     *
     * @param messageAttributeIndex the primary key for the new message attributes
     * @return the new message attributes
     */
    public static MessageAttributes create(long messageAttributeIndex)
    {
        return getPersistence().create(messageAttributeIndex);
    }


    /**
     * Removes the message attributes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes that was removed
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    public static MessageAttributes remove(long messageAttributeIndex) throws com.alepo.se.crm.rc.exception.NoSuchMessageAttributesException
    {
        return getPersistence().remove(messageAttributeIndex);
    }


    public static MessageAttributes updateImpl(MessageAttributes messageAttributes)
    {
        return getPersistence().updateImpl(messageAttributes);
    }


    /**
     * Returns the message attributes with the primary key or throws a
     * <code>NoSuchMessageAttributesException</code> if it could not be found.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    public static MessageAttributes findByPrimaryKey(long messageAttributeIndex) throws com.alepo.se.crm.rc.exception.NoSuchMessageAttributesException
    {
        return getPersistence().findByPrimaryKey(messageAttributeIndex);
    }


    /**
     * Returns the message attributes with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes, or <code>null</code> if a message attributes with
     *         the primary key could not be found
     */
    public static MessageAttributes fetchByPrimaryKey(long messageAttributeIndex)
    {
        return getPersistence().fetchByPrimaryKey(messageAttributeIndex);
    }


    /**
     * Returns all the message attributeses.
     *
     * @return the message attributeses
     */
    public static List<MessageAttributes> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the message attributeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @return the range of message attributeses
     */
    public static List<MessageAttributes> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the message attributeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of message attributeses
     */
    public static List<MessageAttributes> findAll(int start, int end, OrderByComparator<MessageAttributes> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the message attributeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of message attributeses
     */
    public static List<MessageAttributes> findAll(int start, int end, OrderByComparator<MessageAttributes> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the message attributeses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of message attributeses.
     *
     * @return the number of message attributeses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static MessageAttributesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<MessageAttributesPersistence, MessageAttributesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(MessageAttributesPersistence.class);
        ServiceTracker<MessageAttributesPersistence, MessageAttributesPersistence> serviceTracker = new ServiceTracker<MessageAttributesPersistence, MessageAttributesPersistence>(
                bundle.getBundleContext(), MessageAttributesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}