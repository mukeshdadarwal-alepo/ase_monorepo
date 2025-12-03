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
 * Provides a wrapper for {@link BillTestUsersLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillTestUsersLocalService
 * @generated
 */
public class BillTestUsersLocalServiceWrapper implements BillTestUsersLocalService, ServiceWrapper<BillTestUsersLocalService>
{

    public BillTestUsersLocalServiceWrapper(BillTestUsersLocalService billTestUsersLocalService)
    {
        _billTestUsersLocalService = billTestUsersLocalService;
    }


    /**
     * Adds the bill test users to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestUsers the bill test users
     * @return the bill test users that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers addBillTestUsers(com.alepo.se.crm.subscriber.model.BillTestUsers billTestUsers)
    {
        return _billTestUsersLocalService.addBillTestUsers(billTestUsers);
    }


    /**
     * Creates a new bill test users with the primary key. Does not add the bill test
     * users to the database.
     *
     * @param id the primary key for the new bill test users
     * @return the new bill test users
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers createBillTestUsers(long id)
    {
        return _billTestUsersLocalService.createBillTestUsers(id);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestUsersLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the bill test users from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestUsers the bill test users
     * @return the bill test users that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers deleteBillTestUsers(com.alepo.se.crm.subscriber.model.BillTestUsers billTestUsers)
    {
        return _billTestUsersLocalService.deleteBillTestUsers(billTestUsers);
    }


    /**
     * Deletes the bill test users with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param id the primary key of the bill test users
     * @return the bill test users that was removed
     * @throws PortalException if a bill test users with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers deleteBillTestUsers(long id) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestUsersLocalService.deleteBillTestUsers(id);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestUsersLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _billTestUsersLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _billTestUsersLocalService.dynamicQuery();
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
        return _billTestUsersLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestUsersModelImpl</code>.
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
        return _billTestUsersLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestUsersModelImpl</code>.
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
        return _billTestUsersLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _billTestUsersLocalService.dynamicQueryCount(dynamicQuery);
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
        return _billTestUsersLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers fetchBillTestUsers(long id)
    {
        return _billTestUsersLocalService.fetchBillTestUsers(id);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _billTestUsersLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the bill test users with the primary key.
     *
     * @param id the primary key of the bill test users
     * @return the bill test users
     * @throws PortalException if a bill test users with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers getBillTestUsers(long id) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestUsersLocalService.getBillTestUsers(id);
    }


    /**
     * Returns a range of all the bill test userses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @return the range of bill test userses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BillTestUsers> getBillTestUserses(int start, int end)
    {
        return _billTestUsersLocalService.getBillTestUserses(start, end);
    }


    /**
     * Returns the number of bill test userses.
     *
     * @return the number of bill test userses
     */
    @Override
    public int getBillTestUsersesCount()
    {
        return _billTestUsersLocalService.getBillTestUsersesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _billTestUsersLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billTestUsersLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billTestUsersLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a list of BillTestUsers entities associated with the specified
     * targetIndex. This method is typically used to obtain all user relations for a given
     * target. If there is a system error while retrieving the data, a SystemException is
     * thrown.
     *
     * @param targetIndex the index of the target entity for which relations are to be
     *            retrieved
     * @return a list of BillTestUsers entities related to the given targetIndex
     * @throws SystemException if a system-level error occurs during
     *             retrieval @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BillTestUsers> getRelationsByTargetIndex(long targetIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _billTestUsersLocalService.getRelationsByTargetIndex(targetIndex);
    }


    /**
     * Retrieves a BillTestUsers entity based on the provided targetIndex and userId. This
     * method is used to fetch the relationship information for a specific user and
     * target. If the BillTestUsers entity is not found, a NoSuchBillTestUsersException is
     * thrown.
     *
     * @param targetIndex the index of the target entity
     * @param userIIndex the index of the user entity
     * @return the BillTestUsers entity corresponding to the given targetIndex and userId
     * @throws NoSuchBillTestUsersException if the BillTestUsers entity is not found
     * @throws SystemException if a system-level error occurs @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers getRelationsByTargetIndexAndUserId(long targetIndex, long userIIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestUsersException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billTestUsersLocalService.getRelationsByTargetIndexAndUserId(targetIndex, userIIndex);
    }


    /**
     * Updates the bill test users in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillTestUsersLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billTestUsers the bill test users
     * @return the bill test users that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BillTestUsers updateBillTestUsers(com.alepo.se.crm.subscriber.model.BillTestUsers billTestUsers)
    {
        return _billTestUsersLocalService.updateBillTestUsers(billTestUsers);
    }


    @Override
    public BillTestUsersLocalService getWrappedService()
    {
        return _billTestUsersLocalService;
    }


    @Override
    public void setWrappedService(BillTestUsersLocalService billTestUsersLocalService)
    {
        _billTestUsersLocalService = billTestUsersLocalService;
    }

    private BillTestUsersLocalService _billTestUsersLocalService;
}