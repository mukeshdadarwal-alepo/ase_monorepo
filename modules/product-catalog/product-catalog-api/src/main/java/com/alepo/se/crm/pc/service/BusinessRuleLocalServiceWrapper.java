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
 * Provides a wrapper for {@link BusinessRuleLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BusinessRuleLocalService
 * @generated
 */
public class BusinessRuleLocalServiceWrapper implements BusinessRuleLocalService, ServiceWrapper<BusinessRuleLocalService>
{

    public BusinessRuleLocalServiceWrapper(BusinessRuleLocalService businessRuleLocalService)
    {
        _businessRuleLocalService = businessRuleLocalService;
    }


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
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule addBusinessRule(com.alepo.se.crm.pc.model.BusinessRule businessRule)
    {
        return _businessRuleLocalService.addBusinessRule(businessRule);
    }


    /**
     * Creates a new business rule with the primary key. Does not add the business rule to
     * the database.
     *
     * @param businessRuleIndex the primary key for the new business rule
     * @return the new business rule
     */
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule createBusinessRule(long businessRuleIndex)
    {
        return _businessRuleLocalService.createBusinessRule(businessRuleIndex);
    }


    /**
     * Creates a new business rule with the provided details.
     */
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule createBusinessRule(String ruleId, String ruleName, String ruleDescription, String ruleCategory,
            String attributeName, String operator, String value, String valueType, String ruleStatus, long companyId)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _businessRuleLocalService.createBusinessRule(ruleId, ruleName, ruleDescription, ruleCategory, attributeName, operator, value,
                valueType, ruleStatus, companyId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessRuleLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule deleteBusinessRule(com.alepo.se.crm.pc.model.BusinessRule businessRule)
    {
        return _businessRuleLocalService.deleteBusinessRule(businessRule);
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
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule deleteBusinessRule(long businessRuleIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessRuleLocalService.deleteBusinessRule(businessRuleIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessRuleLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _businessRuleLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _businessRuleLocalService.dynamicQuery();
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
        return _businessRuleLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _businessRuleLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _businessRuleLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _businessRuleLocalService.dynamicQueryCount(dynamicQuery);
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
        return _businessRuleLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.BusinessRule fetchBusinessRule(long businessRuleIndex)
    {
        return _businessRuleLocalService.fetchBusinessRule(businessRuleIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _businessRuleLocalService.getActionableDynamicQuery();
    }


    /**
     * Gets all active business rules for a company.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.BusinessRule> getActiveBusinessRules(long companyId)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _businessRuleLocalService.getActiveBusinessRules(companyId);
    }


    /**
     * Gets all business rules for a company.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.BusinessRule> getAllBusinessRules(long companyId)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _businessRuleLocalService.getAllBusinessRules(companyId);
    }


    /**
     * Returns the business rule with the primary key.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule
     * @throws PortalException if a business rule with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule getBusinessRule(long businessRuleIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessRuleLocalService.getBusinessRule(businessRuleIndex);
    }


    /**
     * Gets a business rule by its rule ID.
     *
     * @throws NoSuchBusinessRuleException
     */
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule getBusinessRuleByRuleId(String ruleId, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException, com.liferay.portal.kernel.exception.SystemException
    {
        return _businessRuleLocalService.getBusinessRuleByRuleId(ruleId, companyId);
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.BusinessRule> getBusinessRules(int start, int end)
    {
        return _businessRuleLocalService.getBusinessRules(start, end);
    }


    /**
     * Gets business rules by category.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.BusinessRule> getBusinessRulesByCategory(String category, long companyId)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _businessRuleLocalService.getBusinessRulesByCategory(category, companyId);
    }


    /**
     * Returns the number of business rules.
     *
     * @return the number of business rules
     */
    @Override
    public int getBusinessRulesCount()
    {
        return _businessRuleLocalService.getBusinessRulesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _businessRuleLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _businessRuleLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _businessRuleLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule updateBusinessRule(com.alepo.se.crm.pc.model.BusinessRule businessRule)
    {
        return _businessRuleLocalService.updateBusinessRule(businessRule);
    }


    /**
     * Updates an existing business rule.
     */
    @Override
    public com.alepo.se.crm.pc.model.BusinessRule updateBusinessRule(long businessRuleIndex, String ruleName, String ruleDescription,
            String ruleCategory, String attributeName, String operator, String value, String valueType, String ruleStatus)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _businessRuleLocalService.updateBusinessRule(businessRuleIndex, ruleName, ruleDescription, ruleCategory, attributeName, operator,
                value, valueType, ruleStatus);
    }


    @Override
    public BusinessRuleLocalService getWrappedService()
    {
        return _businessRuleLocalService;
    }


    @Override
    public void setWrappedService(BusinessRuleLocalService businessRuleLocalService)
    {
        _businessRuleLocalService = businessRuleLocalService;
    }

    private BusinessRuleLocalService _businessRuleLocalService;
}