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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CashRegisterAuditLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterAuditLocalService
 * @generated
 */
public class CashRegisterAuditLocalServiceWrapper implements CashRegisterAuditLocalService, ServiceWrapper<CashRegisterAuditLocalService>
{

    public CashRegisterAuditLocalServiceWrapper(CashRegisterAuditLocalService cashRegisterAuditLocalService)
    {
        _cashRegisterAuditLocalService = cashRegisterAuditLocalService;
    }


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
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit addCashRegisterAudit(com.alepo.se.crm.billing.model.CashRegisterAudit cashRegisterAudit)
    {
        return _cashRegisterAuditLocalService.addCashRegisterAudit(cashRegisterAudit);
    }


    /**
     * Creates a new cash register audit with the primary key. Does not add the cash
     * register audit to the database.
     *
     * @param auditIndex the primary key for the new cash register audit
     * @return the new cash register audit
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit createCashRegisterAudit(long auditIndex)
    {
        return _cashRegisterAuditLocalService.createCashRegisterAudit(auditIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterAuditLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit deleteCashRegisterAudit(
            com.alepo.se.crm.billing.model.CashRegisterAudit cashRegisterAudit)
    {
        return _cashRegisterAuditLocalService.deleteCashRegisterAudit(cashRegisterAudit);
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
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit deleteCashRegisterAudit(long auditIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterAuditLocalService.deleteCashRegisterAudit(auditIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterAuditLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _cashRegisterAuditLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _cashRegisterAuditLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _cashRegisterAuditLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _cashRegisterAuditLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _cashRegisterAuditLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _cashRegisterAuditLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _cashRegisterAuditLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit fetchCashRegisterAudit(long auditIndex)
    {
        return _cashRegisterAuditLocalService.fetchCashRegisterAudit(auditIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _cashRegisterAuditLocalService.getActionableDynamicQuery();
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
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit getByCashRegisterIdAndStatus(String cashRegisterId, int status)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _cashRegisterAuditLocalService.getByCashRegisterIdAndStatus(cashRegisterId, status);
    }


    /**
     * Returns the cash register audit with the primary key.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit
     * @throws PortalException if a cash register audit with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit getCashRegisterAudit(long auditIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterAuditLocalService.getCashRegisterAudit(auditIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.CashRegisterAudit> getCashRegisterAudits(int start, int end)
    {
        return _cashRegisterAuditLocalService.getCashRegisterAudits(start, end);
    }


    /**
     * Returns the number of cash register audits.
     *
     * @return the number of cash register audits
     */
    @Override
    public int getCashRegisterAuditsCount()
    {
        return _cashRegisterAuditLocalService.getCashRegisterAuditsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _cashRegisterAuditLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _cashRegisterAuditLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterAuditLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterAudit updateCashRegisterAudit(
            com.alepo.se.crm.billing.model.CashRegisterAudit cashRegisterAudit)
    {
        return _cashRegisterAuditLocalService.updateCashRegisterAudit(cashRegisterAudit);
    }


    @Override
    public CashRegisterAuditLocalService getWrappedService()
    {
        return _cashRegisterAuditLocalService;
    }


    @Override
    public void setWrappedService(CashRegisterAuditLocalService cashRegisterAuditLocalService)
    {
        _cashRegisterAuditLocalService = cashRegisterAuditLocalService;
    }

    private CashRegisterAuditLocalService _cashRegisterAuditLocalService;
}