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

import com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayConfigException;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the payment gateway config service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayConfigUtil
 * @generated
 */
@ProviderType
public interface PaymentGatewayConfigPersistence extends BasePersistence<PaymentGatewayConfig>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PaymentGatewayConfigUtil} to access the payment gateway config persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchPaymentGatewayConfigException</code> if it could not be
     * found.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the matching payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a matching payment gateway config
     *             could not be found
     */
    public PaymentGatewayConfig findByName(String gatewayName, long companyId) throws NoSuchPaymentGatewayConfigException;


    /**
     * Returns the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the matching payment gateway config, or <code>null</code> if a matching
     *         payment gateway config could not be found
     */
    public PaymentGatewayConfig fetchByName(String gatewayName, long companyId);


    /**
     * Returns the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment gateway config, or <code>null</code> if a matching
     *         payment gateway config could not be found
     */
    public PaymentGatewayConfig fetchByName(String gatewayName, long companyId, boolean useFinderCache);


    /**
     * Removes the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the payment gateway config that was removed
     */
    public PaymentGatewayConfig removeByName(String gatewayName, long companyId) throws NoSuchPaymentGatewayConfigException;


    /**
     * Returns the number of payment gateway configs where gatewayName = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the number of matching payment gateway configs
     */
    public int countByName(String gatewayName, long companyId);


    /**
     * Returns all the payment gateway configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findByCompanyId(long companyId);


    /**
     * Returns a range of all the payment gateway configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @return the range of matching payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment gateway configs where companyId =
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
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator);


    /**
     * Returns an ordered range of all the payment gateway configs where companyId =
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
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment gateway config in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a matching payment gateway config
     *             could not be found
     */
    public PaymentGatewayConfig findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator) throws NoSuchPaymentGatewayConfigException;


    /**
     * Returns the first payment gateway config in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway config, or <code>null</code> if a
     *         matching payment gateway config could not be found
     */
    public PaymentGatewayConfig fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator);


    /**
     * Returns the last payment gateway config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a matching payment gateway config
     *             could not be found
     */
    public PaymentGatewayConfig findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator) throws NoSuchPaymentGatewayConfigException;


    /**
     * Returns the last payment gateway config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway config, or <code>null</code> if a
     *         matching payment gateway config could not be found
     */
    public PaymentGatewayConfig fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator);


    /**
     * Returns the payment gateway configs before and after the current payment gateway
     * config in the ordered set where companyId = &#63;.
     *
     * @param gatewayIndex the primary key of the current payment gateway config
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    public PaymentGatewayConfig[] findByCompanyId_PrevAndNext(long gatewayIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator) throws NoSuchPaymentGatewayConfigException;


    /**
     * Removes all the payment gateway configs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of payment gateway configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment gateway configs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the payment gateway config in the entity cache if it is enabled.
     *
     * @param paymentGatewayConfig the payment gateway config
     */
    public void cacheResult(PaymentGatewayConfig paymentGatewayConfig);


    /**
     * Caches the payment gateway configs in the entity cache if it is enabled.
     *
     * @param paymentGatewayConfigs the payment gateway configs
     */
    public void cacheResult(java.util.List<PaymentGatewayConfig> paymentGatewayConfigs);


    /**
     * Creates a new payment gateway config with the primary key. Does not add the payment
     * gateway config to the database.
     *
     * @param gatewayIndex the primary key for the new payment gateway config
     * @return the new payment gateway config
     */
    public PaymentGatewayConfig create(long gatewayIndex);


    /**
     * Removes the payment gateway config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config that was removed
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    public PaymentGatewayConfig remove(long gatewayIndex) throws NoSuchPaymentGatewayConfigException;


    public PaymentGatewayConfig updateImpl(PaymentGatewayConfig paymentGatewayConfig);


    /**
     * Returns the payment gateway config with the primary key or throws a
     * <code>NoSuchPaymentGatewayConfigException</code> if it could not be found.
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    public PaymentGatewayConfig findByPrimaryKey(long gatewayIndex) throws NoSuchPaymentGatewayConfigException;


    /**
     * Returns the payment gateway config with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config, or <code>null</code> if a payment gateway
     *         config with the primary key could not be found
     */
    public PaymentGatewayConfig fetchByPrimaryKey(long gatewayIndex);


    /**
     * Returns all the payment gateway configs.
     *
     * @return the payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findAll();


    /**
     * Returns a range of all the payment gateway configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @return the range of payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findAll(int start, int end);


    /**
     * Returns an ordered range of all the payment gateway configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator);


    /**
     * Returns an ordered range of all the payment gateway configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment gateway configs
     */
    public java.util.List<PaymentGatewayConfig> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentGatewayConfig> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the payment gateway configs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of payment gateway configs.
     *
     * @return the number of payment gateway configs
     */
    public int countAll();
}