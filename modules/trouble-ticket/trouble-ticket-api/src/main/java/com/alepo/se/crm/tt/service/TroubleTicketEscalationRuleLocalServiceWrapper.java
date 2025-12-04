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
 * Provides a wrapper for {@link TroubleTicketEscalationRuleLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketEscalationRuleLocalService
 * @generated
 */
public class TroubleTicketEscalationRuleLocalServiceWrapper
        implements
            ServiceWrapper<TroubleTicketEscalationRuleLocalService>,
            TroubleTicketEscalationRuleLocalService
{

    public TroubleTicketEscalationRuleLocalServiceWrapper(TroubleTicketEscalationRuleLocalService troubleTicketEscalationRuleLocalService)
    {
        _troubleTicketEscalationRuleLocalService = troubleTicketEscalationRuleLocalService;
    }


    /**
     * Adds the trouble ticket escalation rule to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketEscalationRule the trouble ticket escalation rule
     * @return the trouble ticket escalation rule that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketEscalationRule addTroubleTicketEscalationRule(
            com.alepo.se.crm.tt.model.TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return _troubleTicketEscalationRuleLocalService.addTroubleTicketEscalationRule(troubleTicketEscalationRule);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketEscalationRuleLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble ticket escalation rule with the primary key. Does not add the
     * trouble ticket escalation rule to the database.
     *
     * @param troubleTicketEscalationRuleIndex the primary key for the new trouble ticket
     *            escalation rule
     * @return the new trouble ticket escalation rule
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketEscalationRule createTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
    {
        return _troubleTicketEscalationRuleLocalService.createTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketEscalationRuleLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the trouble ticket escalation rule with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule that was removed
     * @throws PortalException if a trouble ticket escalation rule with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketEscalationRule deleteTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketEscalationRuleLocalService.deleteTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
    }


    /**
     * Deletes the trouble ticket escalation rule from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketEscalationRule the trouble ticket escalation rule
     * @return the trouble ticket escalation rule that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketEscalationRule deleteTroubleTicketEscalationRule(
            com.alepo.se.crm.tt.model.TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return _troubleTicketEscalationRuleLocalService.deleteTroubleTicketEscalationRule(troubleTicketEscalationRule);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _troubleTicketEscalationRuleLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _troubleTicketEscalationRuleLocalService.dynamicQuery();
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
        return _troubleTicketEscalationRuleLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketEscalationRuleModelImpl</code>.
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
        return _troubleTicketEscalationRuleLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketEscalationRuleModelImpl</code>.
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
        return _troubleTicketEscalationRuleLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _troubleTicketEscalationRuleLocalService.dynamicQueryCount(dynamicQuery);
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
        return _troubleTicketEscalationRuleLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketEscalationRule fetchTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
    {
        return _troubleTicketEscalationRuleLocalService.fetchTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
    }


    /**
     * Finds TroubleTicketEscalationRule objects by category and subcategory indices.
     *
     * @param categoryIndex The category index to search for escalation rules.
     * @param subCategoryIndex The subcategory index to search for escalation rules within
     *            the given category.
     * @return A list of matching TroubleTicketEscalationRule
     *         objects. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex,
            long subCategoryIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketEscalationRuleLocalService.findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _troubleTicketEscalationRuleLocalService.getActionableDynamicQuery();
    }


    /**
     * Determines the appropriate escalation rules for a given trouble ticket based on its
     * category and subcategory indices.
     *
     * @param ticket The TroubleTickets object for which the escalation rules need to be
     *            determined.
     * @param categoryIndex The category index associated with the trouble ticket.
     * @param subCategoryIndex The subcategory index associated with the trouble ticket.
     * @return A list of TroubleTicketEscalationRule objects that are relevant to the
     *         ticket's category and subcategory. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketEscalationRule> getAppropriateEscalationRuleByCategoryAndSubCategory(
            com.alepo.se.crm.tt.model.TroubleTickets ticket, long categoryIndex, long subCategoryIndex)
    {
        return _troubleTicketEscalationRuleLocalService.getAppropriateEscalationRuleByCategoryAndSubCategory(ticket, categoryIndex, subCategoryIndex);
    }


    /**
     * Retrieves a list of TroubleTicketEscalationRule objects based on the specified
     * category and subcategory indices.
     *
     * @param categoryIndex The index of the category used to filter the escalation rules.
     * @param subCategoryIndex The index of the subcategory used to further filter the
     *            escalation rules.
     * @return A list of TroubleTicketEscalationRule objects for the specified category
     *         and subcategory. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategory(long categoryIndex,
            long subCategoryIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketEscalationRuleLocalService.getEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex);
    }


    /**
     * Retrieves a list of TroubleTicketEscalationRule objects for a specific affiliate
     * based on the given category and subcategory indices.
     *
     * @param categoryIndex The index of the category to filter the escalation rules.
     * @param subCategoryIndex The index of the subcategory to further refine the rules.
     * @return A list of TroubleTicketEscalationRule objects matching the specified
     *         category and subcategory for an affiliate. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForAffiliate(
            long categoryIndex, long subCategoryIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketEscalationRuleLocalService.getEscalationRuleByCategoryAndSubCategoryForAffiliate(categoryIndex, subCategoryIndex);
    }


    /**
     * Fetches a list of TroubleTicketEscalationRule objects for a specific department
     * based on the provided category and subcategory indices.
     *
     * @param categoryIndex The index representing the category of interest.
     * @param subCategoryIndex The index representing the subcategory within the specified
     *            category.
     * @return A list of TroubleTicketEscalationRule objects applicable to the department
     *         for the given category and subcategory. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForDepartment(
            long categoryIndex, long subCategoryIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _troubleTicketEscalationRuleLocalService.getEscalationRuleByCategoryAndSubCategoryForDepartment(categoryIndex, subCategoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _troubleTicketEscalationRuleLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _troubleTicketEscalationRuleLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketEscalationRuleLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the trouble ticket escalation rule with the primary key.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule
     * @throws PortalException if a trouble ticket escalation rule with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketEscalationRule getTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _troubleTicketEscalationRuleLocalService.getTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
    }


    /**
     * Returns a range of all the trouble ticket escalation rules.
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
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @return the range of trouble ticket escalation rules
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.TroubleTicketEscalationRule> getTroubleTicketEscalationRules(int start, int end)
    {
        return _troubleTicketEscalationRuleLocalService.getTroubleTicketEscalationRules(start, end);
    }


    /**
     * Returns the number of trouble ticket escalation rules.
     *
     * @return the number of trouble ticket escalation rules
     */
    @Override
    public int getTroubleTicketEscalationRulesCount()
    {
        return _troubleTicketEscalationRuleLocalService.getTroubleTicketEscalationRulesCount();
    }


    /**
     * Updates the trouble ticket escalation rule in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TroubleTicketEscalationRuleLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param troubleTicketEscalationRule the trouble ticket escalation rule
     * @return the trouble ticket escalation rule that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.TroubleTicketEscalationRule updateTroubleTicketEscalationRule(
            com.alepo.se.crm.tt.model.TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return _troubleTicketEscalationRuleLocalService.updateTroubleTicketEscalationRule(troubleTicketEscalationRule);
    }


    @Override
    public TroubleTicketEscalationRuleLocalService getWrappedService()
    {
        return _troubleTicketEscalationRuleLocalService;
    }


    @Override
    public void setWrappedService(TroubleTicketEscalationRuleLocalService troubleTicketEscalationRuleLocalService)
    {
        _troubleTicketEscalationRuleLocalService = troubleTicketEscalationRuleLocalService;
    }

    private TroubleTicketEscalationRuleLocalService _troubleTicketEscalationRuleLocalService;
}