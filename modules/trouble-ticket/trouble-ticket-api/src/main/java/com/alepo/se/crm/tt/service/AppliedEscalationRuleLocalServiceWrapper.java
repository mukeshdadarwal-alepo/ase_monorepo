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
package com.alepo.se.crm.tt.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AppliedEscalationRuleLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AppliedEscalationRuleLocalService
 * @generated
 */
public class AppliedEscalationRuleLocalServiceWrapper implements AppliedEscalationRuleLocalService, ServiceWrapper<AppliedEscalationRuleLocalService>
{

    public AppliedEscalationRuleLocalServiceWrapper(AppliedEscalationRuleLocalService appliedEscalationRuleLocalService)
    {
        _appliedEscalationRuleLocalService = appliedEscalationRuleLocalService;
    }


    /**
     * Adds the applied escalation rule to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AppliedEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param appliedEscalationRule the applied escalation rule
     * @return the applied escalation rule that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.AppliedEscalationRule addAppliedEscalationRule(
            com.alepo.se.crm.tt.model.AppliedEscalationRule appliedEscalationRule)
    {
        return _appliedEscalationRuleLocalService.addAppliedEscalationRule(appliedEscalationRule);
    }


    /**
     * Creates a new applied escalation rule with the primary key. Does not add the
     * applied escalation rule to the database.
     *
     * @param appliedEscalationRuleIndex the primary key for the new applied escalation
     *            rule
     * @return the new applied escalation rule
     */
    @Override
    public com.alepo.se.crm.tt.model.AppliedEscalationRule createAppliedEscalationRule(long appliedEscalationRuleIndex)
    {
        return _appliedEscalationRuleLocalService.createAppliedEscalationRule(appliedEscalationRuleIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _appliedEscalationRuleLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the applied escalation rule from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AppliedEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param appliedEscalationRule the applied escalation rule
     * @return the applied escalation rule that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.AppliedEscalationRule deleteAppliedEscalationRule(
            com.alepo.se.crm.tt.model.AppliedEscalationRule appliedEscalationRule)
    {
        return _appliedEscalationRuleLocalService.deleteAppliedEscalationRule(appliedEscalationRule);
    }


    /**
     * Deletes the applied escalation rule with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AppliedEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule that was removed
     * @throws PortalException if a applied escalation rule with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.tt.model.AppliedEscalationRule deleteAppliedEscalationRule(long appliedEscalationRuleIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _appliedEscalationRuleLocalService.deleteAppliedEscalationRule(appliedEscalationRuleIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _appliedEscalationRuleLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _appliedEscalationRuleLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _appliedEscalationRuleLocalService.dynamicQuery();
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
        return _appliedEscalationRuleLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.AppliedEscalationRuleModelImpl</code>.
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
        return _appliedEscalationRuleLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.AppliedEscalationRuleModelImpl</code>.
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
        return _appliedEscalationRuleLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _appliedEscalationRuleLocalService.dynamicQueryCount(dynamicQuery);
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
        return _appliedEscalationRuleLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.AppliedEscalationRule fetchAppliedEscalationRule(long appliedEscalationRuleIndex)
    {
        return _appliedEscalationRuleLocalService.fetchAppliedEscalationRule(appliedEscalationRuleIndex);
    }


    /**
     * Finds all applied escalation rules associated with a specific trouble ticket.
     *
     * @param troubleTicketIndex The index of the trouble ticket whose escalation rules
     *            are to be retrieved.
     * @return A list of AppliedEscalationRule objects associated with the trouble ticket.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.AppliedEscalationRule> findByTroubleTicket(long troubleTicketIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _appliedEscalationRuleLocalService.findByTroubleTicket(troubleTicketIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _appliedEscalationRuleLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the applied escalation rule with the primary key.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule
     * @throws PortalException if a applied escalation rule with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.tt.model.AppliedEscalationRule getAppliedEscalationRule(long appliedEscalationRuleIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _appliedEscalationRuleLocalService.getAppliedEscalationRule(appliedEscalationRuleIndex);
    }


    /**
     * Retrieves the count of applied escalation rules for a given trouble ticket.
     *
     * @param troubleTicketIndex The index of the trouble ticket for which to count the
     *            applied escalation rules.
     * @return The number of applied escalation rules associated with the trouble
     *         ticket. @AIGeneratedComment.
     */
    @Override
    public int getAppliedEscalationRuleCount(long troubleTicketIndex)
    {
        return _appliedEscalationRuleLocalService.getAppliedEscalationRuleCount(troubleTicketIndex);
    }


    /**
     * Returns a range of all the applied escalation rules.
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
     * <code>com.alepo.se.crm.tt.model.impl.AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @return the range of applied escalation rules
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.AppliedEscalationRule> getAppliedEscalationRules(int start, int end)
    {
        return _appliedEscalationRuleLocalService.getAppliedEscalationRules(start, end);
    }


    /**
     * Returns the number of applied escalation rules.
     *
     * @return the number of applied escalation rules
     */
    @Override
    public int getAppliedEscalationRulesCount()
    {
        return _appliedEscalationRuleLocalService.getAppliedEscalationRulesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _appliedEscalationRuleLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _appliedEscalationRuleLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _appliedEscalationRuleLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the applied escalation rule in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AppliedEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param appliedEscalationRule the applied escalation rule
     * @return the applied escalation rule that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.AppliedEscalationRule updateAppliedEscalationRule(
            com.alepo.se.crm.tt.model.AppliedEscalationRule appliedEscalationRule)
    {
        return _appliedEscalationRuleLocalService.updateAppliedEscalationRule(appliedEscalationRule);
    }


    @Override
    public AppliedEscalationRuleLocalService getWrappedService()
    {
        return _appliedEscalationRuleLocalService;
    }


    @Override
    public void setWrappedService(AppliedEscalationRuleLocalService appliedEscalationRuleLocalService)
    {
        _appliedEscalationRuleLocalService = appliedEscalationRuleLocalService;
    }

    private AppliedEscalationRuleLocalService _appliedEscalationRuleLocalService;
}