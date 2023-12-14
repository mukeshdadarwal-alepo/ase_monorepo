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
 * Provides a wrapper for {@link PromotionalPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalPolicyLocalService
 * @generated
 */
public class PromotionalPolicyLocalServiceWrapper implements PromotionalPolicyLocalService, ServiceWrapper<PromotionalPolicyLocalService>
{

    public PromotionalPolicyLocalServiceWrapper(PromotionalPolicyLocalService promotionalPolicyLocalService)
    {
        _promotionalPolicyLocalService = promotionalPolicyLocalService;
    }


    /**
     * Adds the promotional policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalPolicy the promotional policy
     * @return the promotional policy that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalPolicy addPromotionalPolicy(com.alepo.se.crm.pc.model.PromotionalPolicy promotionalPolicy)
    {
        return _promotionalPolicyLocalService.addPromotionalPolicy(promotionalPolicy);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new promotional policy with the primary key. Does not add the promotional
     * policy to the database.
     *
     * @param promotionalPolicyIndex the primary key for the new promotional policy
     * @return the new promotional policy
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalPolicy createPromotionalPolicy(long promotionalPolicyIndex)
    {
        return _promotionalPolicyLocalService.createPromotionalPolicy(promotionalPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalPolicyLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the promotional policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy that was removed
     * @throws PortalException if a promotional policy with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalPolicy deletePromotionalPolicy(long promotionalPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalPolicyLocalService.deletePromotionalPolicy(promotionalPolicyIndex);
    }


    /**
     * Deletes the promotional policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalPolicy the promotional policy
     * @return the promotional policy that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalPolicy deletePromotionalPolicy(com.alepo.se.crm.pc.model.PromotionalPolicy promotionalPolicy)
    {
        return _promotionalPolicyLocalService.deletePromotionalPolicy(promotionalPolicy);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _promotionalPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _promotionalPolicyLocalService.dynamicQuery();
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
        return _promotionalPolicyLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PromotionalPolicyModelImpl</code>.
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
        return _promotionalPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PromotionalPolicyModelImpl</code>.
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
        return _promotionalPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _promotionalPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _promotionalPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PromotionalPolicy fetchPromotionalPolicy(long promotionalPolicyIndex)
    {
        return _promotionalPolicyLocalService.fetchPromotionalPolicy(promotionalPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _promotionalPolicyLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _promotionalPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _promotionalPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalPolicyLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the promotional policies.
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
     * <code>com.alepo.se.crm.pc.model.impl.PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @return the range of promotional policies
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PromotionalPolicy> getPromotionalPolicies(int start, int end)
    {
        return _promotionalPolicyLocalService.getPromotionalPolicies(start, end);
    }


    /**
     * Returns the number of promotional policies.
     *
     * @return the number of promotional policies
     */
    @Override
    public int getPromotionalPoliciesCount()
    {
        return _promotionalPolicyLocalService.getPromotionalPoliciesCount();
    }


    /**
     * Returns the promotional policy with the primary key.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy
     * @throws PortalException if a promotional policy with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalPolicy getPromotionalPolicy(long promotionalPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _promotionalPolicyLocalService.getPromotionalPolicy(promotionalPolicyIndex);
    }


    /**
     * Updates the promotional policy in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PromotionalPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionalPolicy the promotional policy
     * @return the promotional policy that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PromotionalPolicy updatePromotionalPolicy(com.alepo.se.crm.pc.model.PromotionalPolicy promotionalPolicy)
    {
        return _promotionalPolicyLocalService.updatePromotionalPolicy(promotionalPolicy);
    }


    @Override
    public PromotionalPolicyLocalService getWrappedService()
    {
        return _promotionalPolicyLocalService;
    }


    @Override
    public void setWrappedService(PromotionalPolicyLocalService promotionalPolicyLocalService)
    {
        _promotionalPolicyLocalService = promotionalPolicyLocalService;
    }

    private PromotionalPolicyLocalService _promotionalPolicyLocalService;
}