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
package com.alepo.se.crm.billing.service;

import com.alepo.se.crm.billing.model.CashRegisterAudit;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CashRegisterAudit. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.CashRegisterAuditLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterAuditLocalService
 * @generated
 */
public class CashRegisterAuditLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.CashRegisterAuditLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the cash register audit to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterAuditLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterAudit the cash register audit
     * @return the cash register audit that was added
     */
    public static CashRegisterAudit addCashRegisterAudit(CashRegisterAudit cashRegisterAudit)
    {
        return getService().addCashRegisterAudit(cashRegisterAudit);
    }


    /**
     * Creates a new cash register audit with the primary key. Does not add the cash
     * register audit to the database.
     *
     * @param auditIndex the primary key for the new cash register audit
     * @return the new cash register audit
     */
    public static CashRegisterAudit createCashRegisterAudit(long auditIndex)
    {
        return getService().createCashRegisterAudit(auditIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the cash register audit from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterAuditLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterAudit the cash register audit
     * @return the cash register audit that was removed
     */
    public static CashRegisterAudit deleteCashRegisterAudit(CashRegisterAudit cashRegisterAudit)
    {
        return getService().deleteCashRegisterAudit(cashRegisterAudit);
    }


    /**
     * Deletes the cash register audit with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterAuditLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit that was removed
     * @throws PortalException if a cash register audit with the primary key could not be
     *             found
     */
    public static CashRegisterAudit deleteCashRegisterAudit(long auditIndex) throws PortalException
    {
        return getService().deleteCashRegisterAudit(auditIndex);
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterAuditModelImpl</code>.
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterAuditModelImpl</code>.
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


    public static CashRegisterAudit fetchCashRegisterAudit(long auditIndex)
    {
        return getService().fetchCashRegisterAudit(auditIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a CashRegisterAudit object by its cash register ID and status. This
     * method is used to find a specific audit entry in the system based on the unique
     * identifier of the cash register and its processing status.
     *
     * @param cashRegisterId The unique identifier of the cash register.
     * @param status The processing status of the cash register audit.
     * @return The CashRegisterAudit object if found, otherwise null.
     * @throws SystemException if there is a problem accessing the system
     *             resources. @AIGeneratedComment.
     */
    public static CashRegisterAudit getByCashRegisterIdAndStatus(String cashRegisterId, int status) throws SystemException
    {
        return getService().getByCashRegisterIdAndStatus(cashRegisterId, status);
    }


    /**
     * Returns the cash register audit with the primary key.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit
     * @throws PortalException if a cash register audit with the primary key could not be
     *             found
     */
    public static CashRegisterAudit getCashRegisterAudit(long auditIndex) throws PortalException
    {
        return getService().getCashRegisterAudit(auditIndex);
    }


    /**
     * Returns a range of all the cash register audits.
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @return the range of cash register audits
     */
    public static List<CashRegisterAudit> getCashRegisterAudits(int start, int end)
    {
        return getService().getCashRegisterAudits(start, end);
    }


    /**
     * Returns the number of cash register audits.
     *
     * @return the number of cash register audits
     */
    public static int getCashRegisterAuditsCount()
    {
        return getService().getCashRegisterAuditsCount();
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


    /**
     * Updates the cash register audit in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterAuditLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterAudit the cash register audit
     * @return the cash register audit that was updated
     */
    public static CashRegisterAudit updateCashRegisterAudit(CashRegisterAudit cashRegisterAudit)
    {
        return getService().updateCashRegisterAudit(cashRegisterAudit);
    }


    public static CashRegisterAuditLocalService getService()
    {
        return _service;
    }

    private static volatile CashRegisterAuditLocalService _service;
}