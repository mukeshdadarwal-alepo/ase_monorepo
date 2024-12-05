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
 * Provides a wrapper for {@link CashRegisterLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLocalService
 * @generated
 */
public class CashRegisterLocalServiceWrapper implements CashRegisterLocalService, ServiceWrapper<CashRegisterLocalService>
{

    public CashRegisterLocalServiceWrapper(CashRegisterLocalService cashRegisterLocalService)
    {
        _cashRegisterLocalService = cashRegisterLocalService;
    }


    /**
     * Adds the cash register to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegister the cash register
     * @return the cash register that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegister addCashRegister(com.alepo.se.crm.billing.model.CashRegister cashRegister)
    {
        return _cashRegisterLocalService.addCashRegister(cashRegister);
    }


    /**
     * Creates a new cash register with the primary key. Does not add the cash register to
     * the database.
     *
     * @param cashRegisterIndex the primary key for the new cash register
     * @return the new cash register
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegister createCashRegister(long cashRegisterIndex)
    {
        return _cashRegisterLocalService.createCashRegister(cashRegisterIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the cash register from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegister the cash register
     * @return the cash register that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegister deleteCashRegister(com.alepo.se.crm.billing.model.CashRegister cashRegister)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _cashRegisterLocalService.deleteCashRegister(cashRegister);
    }


    /**
     * Deletes the cash register with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register that was removed
     * @throws PortalException if a cash register with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegister deleteCashRegister(long cashRegisterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLocalService.deleteCashRegister(cashRegisterIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _cashRegisterLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _cashRegisterLocalService.dynamicQuery();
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
        return _cashRegisterLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterModelImpl</code>.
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
        return _cashRegisterLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterModelImpl</code>.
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
        return _cashRegisterLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _cashRegisterLocalService.dynamicQueryCount(dynamicQuery);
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
        return _cashRegisterLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.CashRegister fetchCashRegister(long cashRegisterIndex)
    {
        return _cashRegisterLocalService.fetchCashRegister(cashRegisterIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _cashRegisterLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the cash register with the primary key.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register
     * @throws PortalException if a cash register with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegister getCashRegister(long cashRegisterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLocalService.getCashRegister(cashRegisterIndex);
    }


    /**
     * Retrieves the CashRegister assigned to the user with the given screen name.
     *
     * @param screenName The screen name of the user whose assigned CashRegister is to be
     *            retrieved.
     * @return The CashRegister assigned to the user, or null if no assignment is found.
     * @throws PortalException if the user cannot be found or if there's a portal-level
     *             issue.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegister getCashRegisterAsignee(String screenName)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _cashRegisterLocalService.getCashRegisterAsignee(screenName);
    }


    /**
     * Returns a range of all the cash registers.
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @return the range of cash registers
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.CashRegister> getCashRegisters(int start, int end)
    {
        return _cashRegisterLocalService.getCashRegisters(start, end);
    }


    /**
     * Returns the number of cash registers.
     *
     * @return the number of cash registers
     */
    @Override
    public int getCashRegistersCount()
    {
        return _cashRegisterLocalService.getCashRegistersCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _cashRegisterLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _cashRegisterLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the cash register in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegister the cash register
     * @return the cash register that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegister updateCashRegister(com.alepo.se.crm.billing.model.CashRegister cashRegister)
    {
        return _cashRegisterLocalService.updateCashRegister(cashRegister);
    }


    @Override
    public CashRegisterLocalService getWrappedService()
    {
        return _cashRegisterLocalService;
    }


    @Override
    public void setWrappedService(CashRegisterLocalService cashRegisterLocalService)
    {
        _cashRegisterLocalService = cashRegisterLocalService;
    }

    private CashRegisterLocalService _cashRegisterLocalService;
}