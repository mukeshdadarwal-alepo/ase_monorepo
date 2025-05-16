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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException;
import com.alepo.se.crm.subscriber.model.QrCode;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the qr code service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see QrCodeUtil
 * @generated
 */
@ProviderType
public interface QrCodePersistence extends BasePersistence<QrCode>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link QrCodeUtil} to
     * access the qr code persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchQrCodeException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public QrCode findBySubscriberIndex(Long subscriberIndex, long companyId) throws NoSuchQrCodeException;


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public QrCode fetchBySubscriberIndex(Long subscriberIndex, long companyId);


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public QrCode fetchBySubscriberIndex(Long subscriberIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the qr code where subscriberIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the qr code that was removed
     */
    public QrCode removeBySubscriberIndex(Long subscriberIndex, long companyId) throws NoSuchQrCodeException;


    /**
     * Returns the number of qr codes where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching qr codes
     */
    public int countBySubscriberIndex(Long subscriberIndex, long companyId);


    /**
     * Returns all the qr codes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching qr codes
     */
    public java.util.List<QrCode> findByCompanyId(long companyId);


    /**
     * Returns a range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @return the range of matching qr codes
     */
    public java.util.List<QrCode> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr codes
     */
    public java.util.List<QrCode> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator);


    /**
     * Returns an ordered range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr codes
     */
    public java.util.List<QrCode> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public QrCode findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator)
            throws NoSuchQrCodeException;


    /**
     * Returns the first qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code, or <code>null</code> if a matching qr code
     *         could not be found
     */
    public QrCode fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator);


    /**
     * Returns the last qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public QrCode findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator)
            throws NoSuchQrCodeException;


    /**
     * Returns the last qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code, or <code>null</code> if a matching qr code could
     *         not be found
     */
    public QrCode fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator);


    /**
     * Returns the qr codes before and after the current qr code in the ordered set where
     * companyId = &#63;.
     *
     * @param qrCodeIndex the primary key of the current qr code
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    public QrCode[] findByCompanyId_PrevAndNext(long qrCodeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator) throws NoSuchQrCodeException;


    /**
     * Removes all the qr codes where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of qr codes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching qr codes
     */
    public int countByCompanyId(long companyId);


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or throws a <code>NoSuchQrCodeException</code> if it could not
     * be found.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public QrCode findBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex) throws NoSuchQrCodeException;


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public QrCode fetchBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex);


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @param useFinderCache whether to use the finder cache
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public QrCode fetchBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex, boolean useFinderCache);


    /**
     * Removes the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the qr code that was removed
     */
    public QrCode removeBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex) throws NoSuchQrCodeException;


    /**
     * Returns the number of qr codes where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the number of matching qr codes
     */
    public int countBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex);


    /**
     * Caches the qr code in the entity cache if it is enabled.
     *
     * @param qrCode the qr code
     */
    public void cacheResult(QrCode qrCode);


    /**
     * Caches the qr codes in the entity cache if it is enabled.
     *
     * @param qrCodes the qr codes
     */
    public void cacheResult(java.util.List<QrCode> qrCodes);


    /**
     * Creates a new qr code with the primary key. Does not add the qr code to the
     * database.
     *
     * @param qrCodeIndex the primary key for the new qr code
     * @return the new qr code
     */
    public QrCode create(long qrCodeIndex);


    /**
     * Removes the qr code with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code that was removed
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    public QrCode remove(long qrCodeIndex) throws NoSuchQrCodeException;


    public QrCode updateImpl(QrCode qrCode);


    /**
     * Returns the qr code with the primary key or throws a
     * <code>NoSuchQrCodeException</code> if it could not be found.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    public QrCode findByPrimaryKey(long qrCodeIndex) throws NoSuchQrCodeException;


    /**
     * Returns the qr code with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code, or <code>null</code> if a qr code with the primary key could
     *         not be found
     */
    public QrCode fetchByPrimaryKey(long qrCodeIndex);


    /**
     * Returns all the qr codes.
     *
     * @return the qr codes
     */
    public java.util.List<QrCode> findAll();


    /**
     * Returns a range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @return the range of qr codes
     */
    public java.util.List<QrCode> findAll(int start, int end);


    /**
     * Returns an ordered range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of qr codes
     */
    public java.util.List<QrCode> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator);


    /**
     * Returns an ordered range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of qr codes
     */
    public java.util.List<QrCode> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<QrCode> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the qr codes from the database.
     */
    public void removeAll();


    /**
     * Returns the number of qr codes.
     *
     * @return the number of qr codes
     */
    public int countAll();
}