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
package com.alepo.se.crm.pg.service.persistence;

import com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the payment gateway parameters service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayParametersUtil
 * @generated
 */
@ProviderType
public interface PaymentGatewayParametersPersistence extends BasePersistence<PaymentGatewayParameters>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PaymentGatewayParametersUtil} to access the payment gateway parameters persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @return the matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId);


    /**
     * Returns a range of all the payment gateway parameterses where gatewayIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment gateway parameterses where gatewayIndex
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
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator);


    /**
     * Returns an ordered range of all the payment gateway parameterses where gatewayIndex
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
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment gateway parameters in the ordered set where gatewayIndex
     * = &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public PaymentGatewayParameters findByfetchByGatewayIndex_First(long gatewayIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException;


    /**
     * Returns the first payment gateway parameters in the ordered set where gatewayIndex
     * = &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public PaymentGatewayParameters fetchByfetchByGatewayIndex_First(long gatewayIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator);


    /**
     * Returns the last payment gateway parameters in the ordered set where gatewayIndex =
     * &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public PaymentGatewayParameters findByfetchByGatewayIndex_Last(long gatewayIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException;


    /**
     * Returns the last payment gateway parameters in the ordered set where gatewayIndex =
     * &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public PaymentGatewayParameters fetchByfetchByGatewayIndex_Last(long gatewayIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator);


    /**
     * Returns the payment gateway parameterses before and after the current payment
     * gateway parameters in the ordered set where gatewayIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parameterIndex the primary key of the current payment gateway parameters
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public PaymentGatewayParameters[] findByfetchByGatewayIndex_PrevAndNext(long parameterIndex, long gatewayIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException;


    /**
     * Removes all the payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     */
    public void removeByfetchByGatewayIndex(long gatewayIndex, long companyId);


    /**
     * Returns the number of payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @return the number of matching payment gateway parameterses
     */
    public int countByfetchByGatewayIndex(long gatewayIndex, long companyId);


    /**
     * Returns all the payment gateway parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByCompanyId(long companyId);


    /**
     * Returns a range of all the payment gateway parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment gateway parameterses where companyId =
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
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator);


    /**
     * Returns an ordered range of all the payment gateway parameterses where companyId =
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
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public PaymentGatewayParameters findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException;


    /**
     * Returns the first payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public PaymentGatewayParameters fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator);


    /**
     * Returns the last payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    public PaymentGatewayParameters findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException;


    /**
     * Returns the last payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    public PaymentGatewayParameters fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator);


    /**
     * Returns the payment gateway parameterses before and after the current payment
     * gateway parameters in the ordered set where companyId = &#63;.
     *
     * @param parameterIndex the primary key of the current payment gateway parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public PaymentGatewayParameters[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException;


    /**
     * Removes all the payment gateway parameterses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of payment gateway parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment gateway parameterses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the payment gateway parameters in the entity cache if it is enabled.
     *
     * @param paymentGatewayParameters the payment gateway parameters
     */
    public void cacheResult(PaymentGatewayParameters paymentGatewayParameters);


    /**
     * Caches the payment gateway parameterses in the entity cache if it is enabled.
     *
     * @param paymentGatewayParameterses the payment gateway parameterses
     */
    public void cacheResult(java.util.List<PaymentGatewayParameters> paymentGatewayParameterses);


    /**
     * Creates a new payment gateway parameters with the primary key. Does not add the
     * payment gateway parameters to the database.
     *
     * @param parameterIndex the primary key for the new payment gateway parameters
     * @return the new payment gateway parameters
     */
    public PaymentGatewayParameters create(long parameterIndex);


    /**
     * Removes the payment gateway parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters that was removed
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public PaymentGatewayParameters remove(long parameterIndex) throws NoSuchPaymentGatewayParametersException;


    public PaymentGatewayParameters updateImpl(PaymentGatewayParameters paymentGatewayParameters);


    /**
     * Returns the payment gateway parameters with the primary key or throws a
     * <code>NoSuchPaymentGatewayParametersException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    public PaymentGatewayParameters findByPrimaryKey(long parameterIndex) throws NoSuchPaymentGatewayParametersException;


    /**
     * Returns the payment gateway parameters with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters, or <code>null</code> if a payment gateway
     *         parameters with the primary key could not be found
     */
    public PaymentGatewayParameters fetchByPrimaryKey(long parameterIndex);


    /**
     * Returns all the payment gateway parameterses.
     *
     * @return the payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findAll();


    /**
     * Returns a range of all the payment gateway parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findAll(int start, int end);


    /**
     * Returns an ordered range of all the payment gateway parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator);


    /**
     * Returns an ordered range of all the payment gateway parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment gateway parameterses
     */
    public java.util.List<PaymentGatewayParameters> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the payment gateway parameterses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of payment gateway parameterses.
     *
     * @return the number of payment gateway parameterses
     */
    public int countAll();
}