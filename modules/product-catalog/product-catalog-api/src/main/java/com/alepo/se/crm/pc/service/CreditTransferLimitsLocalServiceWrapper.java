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
 * Provides a wrapper for {@link CreditTransferLimitsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferLimitsLocalService
 * @generated
 */
public class CreditTransferLimitsLocalServiceWrapper implements CreditTransferLimitsLocalService, ServiceWrapper<CreditTransferLimitsLocalService>
{

    public CreditTransferLimitsLocalServiceWrapper(CreditTransferLimitsLocalService creditTransferLimitsLocalService)
    {
        _creditTransferLimitsLocalService = creditTransferLimitsLocalService;
    }


    /**
     * Adds the credit transfer limits to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimits the credit transfer limits
     * @return the credit transfer limits that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits addCreditTransferLimits(com.alepo.se.crm.pc.model.CreditTransferLimits creditTransferLimits)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferLimitsLocalService.addCreditTransferLimits(creditTransferLimits);
    }


    /**
     * Creates a new credit transfer limits with the primary key. Does not add the credit
     * transfer limits to the database.
     *
     * @param creditTransferLimitIndex the primary key for the new credit transfer limits
     * @return the new credit transfer limits
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits createCreditTransferLimits(long creditTransferLimitIndex)
    {
        return _creditTransferLimitsLocalService.createCreditTransferLimits(creditTransferLimitIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferLimitsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the credit transfer limits from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimits the credit transfer limits
     * @return the credit transfer limits that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits deleteCreditTransferLimits(
            com.alepo.se.crm.pc.model.CreditTransferLimits creditTransferLimits)
    {
        return _creditTransferLimitsLocalService.deleteCreditTransferLimits(creditTransferLimits);
    }


    /**
     * Deletes the credit transfer limits with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits that was removed
     * @throws PortalException if a credit transfer limits with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits deleteCreditTransferLimits(long creditTransferLimitIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferLimitsLocalService.deleteCreditTransferLimits(creditTransferLimitIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferLimitsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _creditTransferLimitsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _creditTransferLimitsLocalService.dynamicQuery();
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
        return _creditTransferLimitsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferLimitsModelImpl</code>.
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
        return _creditTransferLimitsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferLimitsModelImpl</code>.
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
        return _creditTransferLimitsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _creditTransferLimitsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _creditTransferLimitsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits fetchCreditTransferLimits(long creditTransferLimitIndex)
    {
        return _creditTransferLimitsLocalService.fetchCreditTransferLimits(creditTransferLimitIndex);
    }


    /**
     * Finds all CreditTransferLimits entities associated with a particular credit
     * transfer policy index. This method is used to retrieve all limit configurations for
     * a given policy.
     *
     * @param creditTransferPolicyIndex The credit transfer policy index to search for.
     * @return A list of CreditTransferLimits entities.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.CreditTransferLimits> findByCreditTransferPolicyIndex(long creditTransferPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferLimitsLocalService.findByCreditTransferPolicyIndex(creditTransferPolicyIndex);
    }


    /**
     * Retrieves a CreditTransferLimits entity based on a combination of credit transfer
     * policy index, limit type, and bank type index. This method is useful for obtaining
     * specific limit settings that apply to a particular policy at a given bank.
     *
     * @param creditTransferPolicyIndex The index of the credit transfer policy.
     * @param limitType The type of limit to retrieve (e.g., daily, monthly).
     * @param bankTypeIndex The index of the bank type.
     * @return The CreditTransferLimits entity matching the criteria, or null if not
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits findByPolicyLimitypeAndBank(long creditTransferPolicyIndex, int limitType,
            long bankTypeIndex)
    {
        return _creditTransferLimitsLocalService.findByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _creditTransferLimitsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the credit transfer limits with the primary key.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits
     * @throws PortalException if a credit transfer limits with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits getCreditTransferLimits(long creditTransferLimitIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferLimitsLocalService.getCreditTransferLimits(creditTransferLimitIndex);
    }


    /**
     * Returns a range of all the credit transfer limitses.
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
     * <code>com.alepo.se.crm.pc.model.impl.CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of credit transfer limitses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.CreditTransferLimits> getCreditTransferLimitses(int start, int end)
    {
        return _creditTransferLimitsLocalService.getCreditTransferLimitses(start, end);
    }


    /**
     * Returns the number of credit transfer limitses.
     *
     * @return the number of credit transfer limitses
     */
    @Override
    public int getCreditTransferLimitsesCount()
    {
        return _creditTransferLimitsLocalService.getCreditTransferLimitsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _creditTransferLimitsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _creditTransferLimitsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferLimitsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the credit transfer limits in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferLimitsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferLimits the credit transfer limits
     * @return the credit transfer limits that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.CreditTransferLimits updateCreditTransferLimits(
            com.alepo.se.crm.pc.model.CreditTransferLimits creditTransferLimits)
    {
        return _creditTransferLimitsLocalService.updateCreditTransferLimits(creditTransferLimits);
    }


    @Override
    public CreditTransferLimitsLocalService getWrappedService()
    {
        return _creditTransferLimitsLocalService;
    }


    @Override
    public void setWrappedService(CreditTransferLimitsLocalService creditTransferLimitsLocalService)
    {
        _creditTransferLimitsLocalService = creditTransferLimitsLocalService;
    }

    private CreditTransferLimitsLocalService _creditTransferLimitsLocalService;
}