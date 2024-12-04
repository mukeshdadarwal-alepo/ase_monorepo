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

import com.alepo.se.crm.rc.exception.NoSuchMessageAttributesException;
import com.alepo.se.crm.rc.model.MessageAttributes;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the message attributes service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see MessageAttributesUtil
 * @generated
 */
@ProviderType
public interface MessageAttributesPersistence extends BasePersistence<MessageAttributes>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * MessageAttributesUtil} to access the message attributes persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the message attributeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching message attributeses
     */
    public java.util.List<MessageAttributes> findByCompanyId(long companyId);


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
    public java.util.List<MessageAttributes> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<MessageAttributes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator);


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
    public java.util.List<MessageAttributes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator, boolean useFinderCache);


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
    public MessageAttributes findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator) throws NoSuchMessageAttributesException;


    /**
     * Returns the first message attributes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching message attributes, or <code>null</code> if a matching
     *         message attributes could not be found
     */
    public MessageAttributes fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator);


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
    public MessageAttributes findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator) throws NoSuchMessageAttributesException;


    /**
     * Returns the last message attributes in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching message attributes, or <code>null</code> if a matching
     *         message attributes could not be found
     */
    public MessageAttributes fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator);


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
    public MessageAttributes[] findByCompanyId_PrevAndNext(long messageAttributeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator) throws NoSuchMessageAttributesException;


    /**
     * Removes all the message attributeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of message attributeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching message attributeses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the message attributes in the entity cache if it is enabled.
     *
     * @param messageAttributes the message attributes
     */
    public void cacheResult(MessageAttributes messageAttributes);


    /**
     * Caches the message attributeses in the entity cache if it is enabled.
     *
     * @param messageAttributeses the message attributeses
     */
    public void cacheResult(java.util.List<MessageAttributes> messageAttributeses);


    /**
     * Creates a new message attributes with the primary key. Does not add the message
     * attributes to the database.
     *
     * @param messageAttributeIndex the primary key for the new message attributes
     * @return the new message attributes
     */
    public MessageAttributes create(long messageAttributeIndex);


    /**
     * Removes the message attributes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes that was removed
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    public MessageAttributes remove(long messageAttributeIndex) throws NoSuchMessageAttributesException;


    public MessageAttributes updateImpl(MessageAttributes messageAttributes);


    /**
     * Returns the message attributes with the primary key or throws a
     * <code>NoSuchMessageAttributesException</code> if it could not be found.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    public MessageAttributes findByPrimaryKey(long messageAttributeIndex) throws NoSuchMessageAttributesException;


    /**
     * Returns the message attributes with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes, or <code>null</code> if a message attributes with
     *         the primary key could not be found
     */
    public MessageAttributes fetchByPrimaryKey(long messageAttributeIndex);


    /**
     * Returns all the message attributeses.
     *
     * @return the message attributeses
     */
    public java.util.List<MessageAttributes> findAll();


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
    public java.util.List<MessageAttributes> findAll(int start, int end);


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
    public java.util.List<MessageAttributes> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator);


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
    public java.util.List<MessageAttributes> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<MessageAttributes> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the message attributeses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of message attributeses.
     *
     * @return the number of message attributeses
     */
    public int countAll();
}