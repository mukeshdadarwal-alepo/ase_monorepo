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

import com.alepo.se.crm.pc.model.BusinessRule;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for BusinessRule. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.BusinessRuleLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BusinessRuleLocalService
 * @generated
 */
public class BusinessRuleLocalServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.BusinessRuleLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */

    /**
     * Adds the business rule to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param businessRule the business rule
     * @return the business rule that was added
     */
    public static BusinessRule addBusinessRule(BusinessRule businessRule)
    {
        return getService().addBusinessRule(businessRule);
    }


    /**
     * Creates a new business rule with the primary key. Does not add the business rule to
     * the database.
     *
     * @param businessRuleIndex the primary key for the new business rule
     * @return the new business rule
     */
    public static BusinessRule createBusinessRule(long businessRuleIndex)
    {
        return getService().createBusinessRule(businessRuleIndex);
    }


    /**
     * Creates a new business rule with the provided details.
     */
    public static BusinessRule createBusinessRule(String ruleId, String ruleName, String ruleDescription, String ruleCategory, String attributeName,
            String operator, String value, String valueType, String ruleStatus, long companyId) throws SystemException
    {
        return getService().createBusinessRule(ruleId, ruleName, ruleDescription, ruleCategory, attributeName, operator, value, valueType, ruleStatus,
                companyId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the business rule from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param businessRule the business rule
     * @return the business rule that was removed
     */
    public static BusinessRule deleteBusinessRule(BusinessRule businessRule)
    {
        return getService().deleteBusinessRule(businessRule);
    }


    /**
     * Deletes the business rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule that was removed
     * @throws PortalException if a business rule with the primary key could not be found
     */
    public static BusinessRule deleteBusinessRule(long businessRuleIndex) throws PortalException
    {
        return getService().deleteBusinessRule(businessRuleIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.BusinessRuleModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.BusinessRuleModelImpl</code>.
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


    public static BusinessRule fetchBusinessRule(long businessRuleIndex)
    {
        return getService().fetchBusinessRule(businessRuleIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Gets all active business rules for a company.
     */
    public static List<BusinessRule> getActiveBusinessRules(long companyId) throws SystemException
    {
        return getService().getActiveBusinessRules(companyId);
    }


    /**
     * Gets all business rules for a company.
     */
    public static List<BusinessRule> getAllBusinessRules(long companyId) throws SystemException
    {
        return getService().getAllBusinessRules(companyId);
    }


    /**
     * Returns the business rule with the primary key.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule
     * @throws PortalException if a business rule with the primary key could not be found
     */
    public static BusinessRule getBusinessRule(long businessRuleIndex) throws PortalException
    {
        return getService().getBusinessRule(businessRuleIndex);
    }


    /**
     * Gets a business rule by its rule ID.
     *
     * @throws NoSuchBusinessRuleException
     */
    public static BusinessRule getBusinessRuleByRuleId(String ruleId, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException, SystemException
    {
        return getService().getBusinessRuleByRuleId(ruleId, companyId);
    }


    /**
     * Returns a range of all the business rules.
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
     * <code>com.alepo.se.crm.pc.model.impl.BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of business rules
     */
    public static List<BusinessRule> getBusinessRules(int start, int end)
    {
        return getService().getBusinessRules(start, end);
    }


    /**
     * Gets business rules by category.
     */
    public static List<BusinessRule> getBusinessRulesByCategory(String category, long companyId) throws SystemException
    {
        return getService().getBusinessRulesByCategory(category, companyId);
    }


    /**
     * Returns the number of business rules.
     *
     * @return the number of business rules
     */
    public static int getBusinessRulesCount()
    {
        return getService().getBusinessRulesCount();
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
     * Updates the business rule in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BusinessRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param businessRule the business rule
     * @return the business rule that was updated
     */
    public static BusinessRule updateBusinessRule(BusinessRule businessRule)
    {
        return getService().updateBusinessRule(businessRule);
    }


    /**
     * Updates an existing business rule.
     */
    public static BusinessRule updateBusinessRule(long businessRuleIndex, String ruleName, String ruleDescription, String ruleCategory,
            String attributeName, String operator, String value, String valueType, String ruleStatus) throws SystemException
    {
        return getService().updateBusinessRule(businessRuleIndex, ruleName, ruleDescription, ruleCategory, attributeName, operator, value, valueType,
                ruleStatus);
    }


    public static BusinessRuleLocalService getService()
    {
        return _service;
    }

    private static volatile BusinessRuleLocalService _service;
}