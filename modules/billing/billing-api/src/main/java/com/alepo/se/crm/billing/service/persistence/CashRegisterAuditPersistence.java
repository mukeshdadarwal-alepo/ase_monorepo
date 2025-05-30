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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchCashRegisterAuditException;
import com.alepo.se.crm.billing.model.CashRegisterAudit;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the cash register audit service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterAuditUtil
 * @generated
 */
@ProviderType
public interface CashRegisterAuditPersistence extends BasePersistence<CashRegisterAudit>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CashRegisterAuditUtil} to access the cash register audit persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; or throws a <code>NoSuchCashRegisterAuditException</code> if it
     * could not be found.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the matching cash register audit
     * @throws NoSuchCashRegisterAuditException if a matching cash register audit could
     *             not be found
     */
    public CashRegisterAudit findByCashRegisterAudit(String cashRegisterId, int status, long companyId) throws NoSuchCashRegisterAuditException;


    /**
     * Returns the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the matching cash register audit, or <code>null</code> if a matching cash
     *         register audit could not be found
     */
    public CashRegisterAudit fetchByCashRegisterAudit(String cashRegisterId, int status, long companyId);


    /**
     * Returns the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching cash register audit, or <code>null</code> if a matching cash
     *         register audit could not be found
     */
    public CashRegisterAudit fetchByCashRegisterAudit(String cashRegisterId, int status, long companyId, boolean useFinderCache);


    /**
     * Removes the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; from the database.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the cash register audit that was removed
     */
    public CashRegisterAudit removeByCashRegisterAudit(String cashRegisterId, int status, long companyId) throws NoSuchCashRegisterAuditException;


    /**
     * Returns the number of cash register audits where cashRegisterId = &#63; and status
     * = &#63; and companyId = &#63;.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching cash register audits
     */
    public int countByCashRegisterAudit(String cashRegisterId, int status, long companyId);


    /**
     * Returns all the cash register audits where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cash register audits
     */
    public java.util.List<CashRegisterAudit> findByCompanyId(long companyId);


    /**
     * Returns a range of all the cash register audits where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @return the range of matching cash register audits
     */
    public java.util.List<CashRegisterAudit> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the cash register audits where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cash register audits
     */
    public java.util.List<CashRegisterAudit> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator);


    /**
     * Returns an ordered range of all the cash register audits where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cash register audits
     */
    public java.util.List<CashRegisterAudit> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register audit
     * @throws NoSuchCashRegisterAuditException if a matching cash register audit could
     *             not be found
     */
    public CashRegisterAudit findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator) throws NoSuchCashRegisterAuditException;


    /**
     * Returns the first cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register audit, or <code>null</code> if a matching
     *         cash register audit could not be found
     */
    public CashRegisterAudit fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator);


    /**
     * Returns the last cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register audit
     * @throws NoSuchCashRegisterAuditException if a matching cash register audit could
     *             not be found
     */
    public CashRegisterAudit findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator) throws NoSuchCashRegisterAuditException;


    /**
     * Returns the last cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register audit, or <code>null</code> if a matching
     *         cash register audit could not be found
     */
    public CashRegisterAudit fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator);


    /**
     * Returns the cash register audits before and after the current cash register audit
     * in the ordered set where companyId = &#63;.
     *
     * @param auditIndex the primary key of the current cash register audit
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cash register audit
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    public CashRegisterAudit[] findByCompanyId_PrevAndNext(long auditIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator) throws NoSuchCashRegisterAuditException;


    /**
     * Removes all the cash register audits where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of cash register audits where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cash register audits
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the cash register audit in the entity cache if it is enabled.
     *
     * @param cashRegisterAudit the cash register audit
     */
    public void cacheResult(CashRegisterAudit cashRegisterAudit);


    /**
     * Caches the cash register audits in the entity cache if it is enabled.
     *
     * @param cashRegisterAudits the cash register audits
     */
    public void cacheResult(java.util.List<CashRegisterAudit> cashRegisterAudits);


    /**
     * Creates a new cash register audit with the primary key. Does not add the cash
     * register audit to the database.
     *
     * @param auditIndex the primary key for the new cash register audit
     * @return the new cash register audit
     */
    public CashRegisterAudit create(long auditIndex);


    /**
     * Removes the cash register audit with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit that was removed
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    public CashRegisterAudit remove(long auditIndex) throws NoSuchCashRegisterAuditException;


    public CashRegisterAudit updateImpl(CashRegisterAudit cashRegisterAudit);


    /**
     * Returns the cash register audit with the primary key or throws a
     * <code>NoSuchCashRegisterAuditException</code> if it could not be found.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    public CashRegisterAudit findByPrimaryKey(long auditIndex) throws NoSuchCashRegisterAuditException;


    /**
     * Returns the cash register audit with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit, or <code>null</code> if a cash register audit with
     *         the primary key could not be found
     */
    public CashRegisterAudit fetchByPrimaryKey(long auditIndex);


    /**
     * Returns all the cash register audits.
     *
     * @return the cash register audits
     */
    public java.util.List<CashRegisterAudit> findAll();


    /**
     * Returns a range of all the cash register audits.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @return the range of cash register audits
     */
    public java.util.List<CashRegisterAudit> findAll(int start, int end);


    /**
     * Returns an ordered range of all the cash register audits.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cash register audits
     */
    public java.util.List<CashRegisterAudit> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator);


    /**
     * Returns an ordered range of all the cash register audits.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cash register audits
     */
    public java.util.List<CashRegisterAudit> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegisterAudit> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the cash register audits from the database.
     */
    public void removeAll();


    /**
     * Returns the number of cash register audits.
     *
     * @return the number of cash register audits
     */
    public int countAll();
}