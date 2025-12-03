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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AccountsSwitchFeesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFeesLocalService
 * @generated
 */
public class AccountsSwitchFeesLocalServiceWrapper implements AccountsSwitchFeesLocalService, ServiceWrapper<AccountsSwitchFeesLocalService>
{

    public AccountsSwitchFeesLocalServiceWrapper(AccountsSwitchFeesLocalService accountsSwitchFeesLocalService)
    {
        _accountsSwitchFeesLocalService = accountsSwitchFeesLocalService;
    }


    /**
     * Adds the accounts switch fees to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees addAccountsSwitchFees(com.alepo.se.crm.pc.model.AccountsSwitchFees accountsSwitchFees)
    {
        return _accountsSwitchFeesLocalService.addAccountsSwitchFees(accountsSwitchFees);
    }


    /**
     * Creates a new accounts switch fees with the primary key. Does not add the accounts
     * switch fees to the database.
     *
     * @param accountsSwitchFeesIndex the primary key for the new accounts switch fees
     * @return the new accounts switch fees
     */
    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees createAccountsSwitchFees(long accountsSwitchFeesIndex)
    {
        return _accountsSwitchFeesLocalService.createAccountsSwitchFees(accountsSwitchFeesIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _accountsSwitchFeesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the accounts switch fees from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees deleteAccountsSwitchFees(com.alepo.se.crm.pc.model.AccountsSwitchFees accountsSwitchFees)
    {
        return _accountsSwitchFeesLocalService.deleteAccountsSwitchFees(accountsSwitchFees);
    }


    /**
     * Deletes the accounts switch fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees that was removed
     * @throws PortalException if a accounts switch fees with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees deleteAccountsSwitchFees(long accountsSwitchFeesIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _accountsSwitchFeesLocalService.deleteAccountsSwitchFees(accountsSwitchFeesIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _accountsSwitchFeesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _accountsSwitchFeesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _accountsSwitchFeesLocalService.dynamicQuery();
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
        return _accountsSwitchFeesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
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
        return _accountsSwitchFeesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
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
        return _accountsSwitchFeesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _accountsSwitchFeesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _accountsSwitchFeesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees fetchAccountsSwitchFees(long accountsSwitchFeesIndex)
    {
        return _accountsSwitchFeesLocalService.fetchAccountsSwitchFees(accountsSwitchFeesIndex);
    }


    /**
     * Returns the accounts switch fees with the primary key.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees
     * @throws PortalException if a accounts switch fees with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees getAccountsSwitchFees(long accountsSwitchFeesIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _accountsSwitchFeesLocalService.getAccountsSwitchFees(accountsSwitchFeesIndex);
    }


    /**
     * Returns a range of all the accounts switch feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of accounts switch feeses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.AccountsSwitchFees> getAccountsSwitchFeeses(int start, int end)
    {
        return _accountsSwitchFeesLocalService.getAccountsSwitchFeeses(start, end);
    }


    /**
     * Returns the number of accounts switch feeses.
     *
     * @return the number of accounts switch feeses
     */
    @Override
    public int getAccountsSwitchFeesesCount()
    {
        return _accountsSwitchFeesLocalService.getAccountsSwitchFeesesCount();
    }


    /**
     * Retrieves a list of fees associated with account switching for multiple scenarios.
     * This method compiles fees for different operation codes or conditions based on the
     * provided context, source and destination product indices.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param operationCode The operation code that may affect the fee calculation.
     * @return A list of AccountsSwitchFees objects, each representing fees for a
     *         potential account switch scenario. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.AccountsSwitchFees> getAccountsSwitchFeess(java.util.Map<String, Object> ctxMap, int productIndex,
            int destProductIndex, String operationCode) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _accountsSwitchFeesLocalService.getAccountsSwitchFeess(ctxMap, productIndex, destProductIndex, operationCode);
    }


    /**
     * Retrieves the fee associated with switching accounts from one product to another.
     * The method uses context information, source and destination product indices, and an
     * operation code to determine the appropriate switching fee.
     *
     * @param ctxMap The context map containing additional information required for fee
     *            calculation.
     * @param productIndex The index of the source product.
     * @param destProductIndex The index of the destination product.
     * @param OperationCode The operation code representing the type of account switch.
     * @return AccountsSwitchFees object representing the calculated fee for the account
     *         switch. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees getAccountSwithingFee(java.util.Map<String, Object> ctxMap, int productIndex,
            int destProductIndex, String OperationCode)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _accountsSwitchFeesLocalService.getAccountSwithingFee(ctxMap, productIndex, destProductIndex, OperationCode);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _accountsSwitchFeesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _accountsSwitchFeesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _accountsSwitchFeesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _accountsSwitchFeesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the accounts switch fees in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AccountsSwitchFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountsSwitchFees the accounts switch fees
     * @return the accounts switch fees that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.AccountsSwitchFees updateAccountsSwitchFees(com.alepo.se.crm.pc.model.AccountsSwitchFees accountsSwitchFees)
    {
        return _accountsSwitchFeesLocalService.updateAccountsSwitchFees(accountsSwitchFees);
    }


    @Override
    public AccountsSwitchFeesLocalService getWrappedService()
    {
        return _accountsSwitchFeesLocalService;
    }


    @Override
    public void setWrappedService(AccountsSwitchFeesLocalService accountsSwitchFeesLocalService)
    {
        _accountsSwitchFeesLocalService = accountsSwitchFeesLocalService;
    }

    private AccountsSwitchFeesLocalService _accountsSwitchFeesLocalService;
}