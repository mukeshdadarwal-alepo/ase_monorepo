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
package com.alepo.se.crm.provisioning.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CorrelationIdsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CorrelationIdsLocalService
 * @generated
 */
public class CorrelationIdsLocalServiceWrapper implements CorrelationIdsLocalService, ServiceWrapper<CorrelationIdsLocalService>
{

    public CorrelationIdsLocalServiceWrapper(CorrelationIdsLocalService correlationIdsLocalService)
    {
        _correlationIdsLocalService = correlationIdsLocalService;
    }


    /**
     * Adds the correlation IDs to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CorrelationIdsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param correlationIds the correlation IDs
     * @return the correlation IDs that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.CorrelationIds addCorrelationIds(com.alepo.se.crm.provisioning.model.CorrelationIds correlationIds)
    {
        return _correlationIdsLocalService.addCorrelationIds(correlationIds);
    }


    /**
     * Creates a new correlation IDs with the primary key. Does not add the correlation
     * IDs to the database.
     *
     * @param correlationIdsPK the primary key for the new correlation IDs
     * @return the new correlation IDs
     */
    @Override
    public com.alepo.se.crm.provisioning.model.CorrelationIds createCorrelationIds(
            com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK correlationIdsPK)
    {
        return _correlationIdsLocalService.createCorrelationIds(correlationIdsPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _correlationIdsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the correlation IDs from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CorrelationIdsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param correlationIds the correlation IDs
     * @return the correlation IDs that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.CorrelationIds deleteCorrelationIds(com.alepo.se.crm.provisioning.model.CorrelationIds correlationIds)
    {
        return _correlationIdsLocalService.deleteCorrelationIds(correlationIds);
    }


    /**
     * Deletes the correlation IDs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CorrelationIdsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs that was removed
     * @throws PortalException if a correlation IDs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.CorrelationIds deleteCorrelationIds(
            com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK correlationIdsPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _correlationIdsLocalService.deleteCorrelationIds(correlationIdsPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _correlationIdsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _correlationIdsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _correlationIdsLocalService.dynamicQuery();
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
        return _correlationIdsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.CorrelationIdsModelImpl</code>.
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
        return _correlationIdsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.CorrelationIdsModelImpl</code>.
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
        return _correlationIdsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _correlationIdsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _correlationIdsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.CorrelationIds fetchCorrelationIds(
            com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK correlationIdsPK)
    {
        return _correlationIdsLocalService.fetchCorrelationIds(correlationIdsPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _correlationIdsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the correlation IDs with the primary key.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs
     * @throws PortalException if a correlation IDs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.CorrelationIds getCorrelationIds(
            com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK correlationIdsPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _correlationIdsLocalService.getCorrelationIds(correlationIdsPK);
    }


    /**
     * Returns a range of all the correlation IDses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @return the range of correlation IDses
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.CorrelationIds> getCorrelationIdses(int start, int end)
    {
        return _correlationIdsLocalService.getCorrelationIdses(start, end);
    }


    /**
     * Returns the number of correlation IDses.
     *
     * @return the number of correlation IDses
     */
    @Override
    public int getCorrelationIdsesCount()
    {
        return _correlationIdsLocalService.getCorrelationIdsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _correlationIdsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _correlationIdsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _correlationIdsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a unique transaction index for a given subscription. This method is used
     * to generate a transaction index that correlates service usage with a specific
     * subscription. It ensures that each transaction is uniquely identifiable and can be
     * tracked for billing and auditing purposes.
     *
     * @param subscriptionIndex The index of the subscription for which to generate a
     *            transaction index.
     * @return A unique long value representing the transaction index.
     * @throws SystemException If there is a system-level failure during the index
     *             retrieval.
     * @throws AlepoRollBackException If there is a failure that necessitates transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public long getServiceTransactionIndex(long subscriptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _correlationIdsLocalService.getServiceTransactionIndex(subscriptionIndex);
    }


    /**
     * Updates the correlation IDs in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CorrelationIdsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param correlationIds the correlation IDs
     * @return the correlation IDs that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.CorrelationIds updateCorrelationIds(com.alepo.se.crm.provisioning.model.CorrelationIds correlationIds)
    {
        return _correlationIdsLocalService.updateCorrelationIds(correlationIds);
    }


    @Override
    public CorrelationIdsLocalService getWrappedService()
    {
        return _correlationIdsLocalService;
    }


    @Override
    public void setWrappedService(CorrelationIdsLocalService correlationIdsLocalService)
    {
        _correlationIdsLocalService = correlationIdsLocalService;
    }

    private CorrelationIdsLocalService _correlationIdsLocalService;
}