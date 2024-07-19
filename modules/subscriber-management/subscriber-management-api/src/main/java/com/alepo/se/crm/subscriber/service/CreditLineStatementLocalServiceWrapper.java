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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CreditLineStatementLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatementLocalService
 * @generated
 */
public class CreditLineStatementLocalServiceWrapper implements CreditLineStatementLocalService, ServiceWrapper<CreditLineStatementLocalService>
{

    public CreditLineStatementLocalServiceWrapper(CreditLineStatementLocalService creditLineStatementLocalService)
    {
        _creditLineStatementLocalService = creditLineStatementLocalService;
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement addCreditLineStatement(
            com.alepo.se.crm.subscriber.model.BankInstances subscriberBank, java.util.Date expiryDate, double creditLine, double charge,
            long transactionID) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.addCreditLineStatement(subscriberBank, expiryDate, creditLine, charge, transactionID);
    }


    /**
     * Adds the credit line statement to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditLineStatement the credit line statement
     * @return the credit line statement that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement addCreditLineStatement(
            com.alepo.se.crm.subscriber.model.CreditLineStatement creditLineStatement)
    {
        return _creditLineStatementLocalService.addCreditLineStatement(creditLineStatement);
    }


    /**
     * Creates a new credit line statement with the primary key. Does not add the credit
     * line statement to the database.
     *
     * @param statementIndex the primary key for the new credit line statement
     * @return the new credit line statement
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement createCreditLineStatement(long statementIndex)
    {
        return _creditLineStatementLocalService.createCreditLineStatement(statementIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the credit line statement from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditLineStatement the credit line statement
     * @return the credit line statement that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement deleteCreditLineStatement(
            com.alepo.se.crm.subscriber.model.CreditLineStatement creditLineStatement)
    {
        return _creditLineStatementLocalService.deleteCreditLineStatement(creditLineStatement);
    }


    /**
     * Deletes the credit line statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement that was removed
     * @throws PortalException if a credit line statement with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement deleteCreditLineStatement(long statementIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.deleteCreditLineStatement(statementIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _creditLineStatementLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _creditLineStatementLocalService.dynamicQuery();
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
        return _creditLineStatementLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditLineStatementModelImpl</code>.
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
        return _creditLineStatementLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditLineStatementModelImpl</code>.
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
        return _creditLineStatementLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _creditLineStatementLocalService.dynamicQueryCount(dynamicQuery);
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
        return _creditLineStatementLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement fetchCreditLineStatement(long statementIndex)
    {
        return _creditLineStatementLocalService.fetchCreditLineStatement(statementIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _creditLineStatementLocalService.getActionableDynamicQuery();
    }


    @Override
    public java.util.List<Object> getActiveCreditLines(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoCustomException,
            com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getActiveCreditLines(subscriberIndex);
    }


    /**
     * Return active creditLineStatement for subscriber bank
     *
     * @param bankInstanceIndex
     * @return
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getCreditLine(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getCreditLine(bankInstanceIndex);
    }


    /**
     * Returns the credit line statement with the primary key.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement
     * @throws PortalException if a credit line statement with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getCreditLineStatement(long statementIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.getCreditLineStatement(statementIndex);
    }


    /**
     * Returns a range of all the credit line statements.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @return the range of credit line statements
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.CreditLineStatement> getCreditLineStatements(int start, int end)
    {
        return _creditLineStatementLocalService.getCreditLineStatements(start, end);
    }


    /**
     * Returns the number of credit line statements.
     *
     * @return the number of credit line statements
     */
    @Override
    public int getCreditLineStatementsCount()
    {
        return _creditLineStatementLocalService.getCreditLineStatementsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _creditLineStatementLocalService.getIndexableActionableDynamicQuery();
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getNotExpiredRecoveredCreditLine(long subscriberIndex, boolean isRecovered,
            java.util.Date expiryDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getNotExpiredRecoveredCreditLine(subscriberIndex, isRecovered, expiryDate);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _creditLineStatementLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.getPersistedModel(primaryKeyObj);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getSubscribersCreditLineByTransactionId(long subscriberIndex, boolean isRecovered,
            String transactionId)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getSubscribersCreditLineByTransactionId(subscriberIndex, isRecovered, transactionId);
    }


    /**
     * Return Non-recovered creditLineStatement for subscriber
     *
     * @param subscriberIndex
     * @param isRecovered
     * @return CreditLineStatement
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getUnrecoveredCreditLine(long subscriberIndex, boolean isRecovered)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getUnrecoveredCreditLine(subscriberIndex, isRecovered);
    }


    @Override
    public void isActiveCreditLineExist(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoCustomException,
            com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _creditLineStatementLocalService.isActiveCreditLineExist(subscriberIndex);
    }


    @Override
    public void resetCreditLine(com.alepo.se.crm.subscriber.model.CreditLineStatement creditLine, String resetBy)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _creditLineStatementLocalService.resetCreditLine(creditLine, resetBy);
    }


    /**
     * Updates the credit line statement in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditLineStatement the credit line statement
     * @return the credit line statement that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement updateCreditLineStatement(
            com.alepo.se.crm.subscriber.model.CreditLineStatement creditLineStatement)
    {
        return _creditLineStatementLocalService.updateCreditLineStatement(creditLineStatement);
    }


    @Override
    public CreditLineStatementLocalService getWrappedService()
    {
        return _creditLineStatementLocalService;
    }


    @Override
    public void setWrappedService(CreditLineStatementLocalService creditLineStatementLocalService)
    {
        _creditLineStatementLocalService = creditLineStatementLocalService;
    }

    private CreditLineStatementLocalService _creditLineStatementLocalService;
}