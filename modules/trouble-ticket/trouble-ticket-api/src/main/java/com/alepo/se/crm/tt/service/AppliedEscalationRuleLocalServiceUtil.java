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

import com.alepo.se.crm.tt.model.AppliedEscalationRule;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for AppliedEscalationRule. This utility wraps
 * <code>com.alepo.se.crm.tt.service.impl.AppliedEscalationRuleLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see AppliedEscalationRuleLocalService
 * @generated
 */
public class AppliedEscalationRuleLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.tt.service.impl.AppliedEscalationRuleLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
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
    public static AppliedEscalationRule addAppliedEscalationRule(AppliedEscalationRule appliedEscalationRule)
    {
        return getService().addAppliedEscalationRule(appliedEscalationRule);
    }


    /**
     * Creates a new applied escalation rule with the primary key. Does not add the
     * applied escalation rule to the database.
     *
     * @param appliedEscalationRuleIndex the primary key for the new applied escalation
     *            rule
     * @return the new applied escalation rule
     */
    public static AppliedEscalationRule createAppliedEscalationRule(long appliedEscalationRuleIndex)
    {
        return getService().createAppliedEscalationRule(appliedEscalationRuleIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static AppliedEscalationRule deleteAppliedEscalationRule(AppliedEscalationRule appliedEscalationRule)
    {
        return getService().deleteAppliedEscalationRule(appliedEscalationRule);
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
    public static AppliedEscalationRule deleteAppliedEscalationRule(long appliedEscalationRuleIndex) throws PortalException
    {
        return getService().deleteAppliedEscalationRule(appliedEscalationRuleIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
     * <code>com.alepo.se.crm.tt.model.impl.AppliedEscalationRuleModelImpl</code>.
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


    public static AppliedEscalationRule fetchAppliedEscalationRule(long appliedEscalationRuleIndex)
    {
        return getService().fetchAppliedEscalationRule(appliedEscalationRuleIndex);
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
    public static List<AppliedEscalationRule> findByTroubleTicket(long troubleTicketIndex) throws SystemException
    {
        return getService().findByTroubleTicket(troubleTicketIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the applied escalation rule with the primary key.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule
     * @throws PortalException if a applied escalation rule with the primary key could not
     *             be found
     */
    public static AppliedEscalationRule getAppliedEscalationRule(long appliedEscalationRuleIndex) throws PortalException
    {
        return getService().getAppliedEscalationRule(appliedEscalationRuleIndex);
    }


    /**
     * Retrieves the count of applied escalation rules for a given trouble ticket.
     *
     * @param troubleTicketIndex The index of the trouble ticket for which to count the
     *            applied escalation rules.
     * @return The number of applied escalation rules associated with the trouble
     *         ticket. @AIGeneratedComment.
     */
    public static int getAppliedEscalationRuleCount(long troubleTicketIndex)
    {
        return getService().getAppliedEscalationRuleCount(troubleTicketIndex);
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
    public static List<AppliedEscalationRule> getAppliedEscalationRules(int start, int end)
    {
        return getService().getAppliedEscalationRules(start, end);
    }


    /**
     * Returns the number of applied escalation rules.
     *
     * @return the number of applied escalation rules
     */
    public static int getAppliedEscalationRulesCount()
    {
        return getService().getAppliedEscalationRulesCount();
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
    public static AppliedEscalationRule updateAppliedEscalationRule(AppliedEscalationRule appliedEscalationRule)
    {
        return getService().updateAppliedEscalationRule(appliedEscalationRule);
    }


    public static AppliedEscalationRuleLocalService getService()
    {
        return _service;
    }

    private static volatile AppliedEscalationRuleLocalService _service;
}