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

import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for TroubleTicketEscalationRule. This utility wraps
 * <code>com.alepo.se.crm.tt.service.impl.TroubleTicketEscalationRuleLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketEscalationRuleLocalService
 * @generated
 */
public class TroubleTicketEscalationRuleLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.TroubleTicketEscalationRuleLocalServiceImpl<
     * /code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static TroubleTicketEscalationRule addTroubleTicketEscalationRule(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return getService().addTroubleTicketEscalationRule(troubleTicketEscalationRule);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trouble ticket escalation rule with the primary key. Does not add the
     * trouble ticket escalation rule to the database.
     *
     * @param troubleTicketEscalationRuleIndex the primary key for the new trouble ticket
     *            escalation rule
     * @return the new trouble ticket escalation rule
     */
    public static TroubleTicketEscalationRule createTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
    {
        return getService().createTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static TroubleTicketEscalationRule deleteTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex) throws PortalException
    {
        return getService().deleteTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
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
    public static TroubleTicketEscalationRule deleteTroubleTicketEscalationRule(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return getService().deleteTroubleTicketEscalationRule(troubleTicketEscalationRule);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static TroubleTicketEscalationRule fetchTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
    {
        return getService().fetchTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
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
    public static List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return getService().findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static List<TroubleTicketEscalationRule> getAppropriateEscalationRuleByCategoryAndSubCategory(
            com.alepo.se.crm.tt.model.TroubleTickets ticket, long categoryIndex, long subCategoryIndex)
    {
        return getService().getAppropriateEscalationRuleByCategoryAndSubCategory(ticket, categoryIndex, subCategoryIndex);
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
    public static List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return getService().getEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex);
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
    public static List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForAffiliate(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return getService().getEscalationRuleByCategoryAndSubCategoryForAffiliate(categoryIndex, subCategoryIndex);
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
    public static List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForDepartment(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return getService().getEscalationRuleByCategoryAndSubCategoryForDepartment(categoryIndex, subCategoryIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static TroubleTicketEscalationRule getTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex) throws PortalException
    {
        return getService().getTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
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
    public static List<TroubleTicketEscalationRule> getTroubleTicketEscalationRules(int start, int end)
    {
        return getService().getTroubleTicketEscalationRules(start, end);
    }


    /**
     * Returns the number of trouble ticket escalation rules.
     *
     * @return the number of trouble ticket escalation rules
     */
    public static int getTroubleTicketEscalationRulesCount()
    {
        return getService().getTroubleTicketEscalationRulesCount();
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
    public static TroubleTicketEscalationRule updateTroubleTicketEscalationRule(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return getService().updateTroubleTicketEscalationRule(troubleTicketEscalationRule);
    }


    public static TroubleTicketEscalationRuleLocalService getService()
    {
        return _service;
    }

    private static volatile TroubleTicketEscalationRuleLocalService _service;
}