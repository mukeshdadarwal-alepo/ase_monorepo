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
package com.alepo.se.notification.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link EmailRuleLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleLocalService
 * @generated
 */
public class EmailRuleLocalServiceWrapper implements EmailRuleLocalService, ServiceWrapper<EmailRuleLocalService>
{

    public EmailRuleLocalServiceWrapper(EmailRuleLocalService emailRuleLocalService)
    {
        _emailRuleLocalService = emailRuleLocalService;
    }


    /**
     * Adds the email rule to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRule the email rule
     * @return the email rule that was added
     */
    @Override
    public com.alepo.se.notification.model.EmailRule addEmailRule(com.alepo.se.notification.model.EmailRule emailRule)
    {
        return _emailRuleLocalService.addEmailRule(emailRule);
    }


    /**
     * Creates a new email rule with the primary key. Does not add the email rule to the
     * database.
     *
     * @param ruleIndex the primary key for the new email rule
     * @return the new email rule
     */
    @Override
    public com.alepo.se.notification.model.EmailRule createEmailRule(long ruleIndex)
    {
        return _emailRuleLocalService.createEmailRule(ruleIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the email rule from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRule the email rule
     * @return the email rule that was removed
     */
    @Override
    public com.alepo.se.notification.model.EmailRule deleteEmailRule(com.alepo.se.notification.model.EmailRule emailRule)
    {
        return _emailRuleLocalService.deleteEmailRule(emailRule);
    }


    /**
     * Deletes the email rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule that was removed
     * @throws PortalException if a email rule with the primary key could not be found
     */
    @Override
    public com.alepo.se.notification.model.EmailRule deleteEmailRule(long ruleIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLocalService.deleteEmailRule(ruleIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _emailRuleLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _emailRuleLocalService.dynamicQuery();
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
        return _emailRuleLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleModelImpl</code>.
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
        return _emailRuleLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleModelImpl</code>.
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
        return _emailRuleLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _emailRuleLocalService.dynamicQueryCount(dynamicQuery);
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
        return _emailRuleLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.EmailRule fetchEmailRule(long ruleIndex)
    {
        return _emailRuleLocalService.fetchEmailRule(ruleIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _emailRuleLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the email rule with the primary key.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule
     * @throws PortalException if a email rule with the primary key could not be found
     */
    @Override
    public com.alepo.se.notification.model.EmailRule getEmailRule(long ruleIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLocalService.getEmailRule(ruleIndex);
    }


    /**
     * Returns a range of all the email rules.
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
     * <code>com.alepo.se.notification.model.impl.EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @return the range of email rules
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.EmailRule> getEmailRules(int start, int end)
    {
        return _emailRuleLocalService.getEmailRules(start, end);
    }


    /**
     * Returns the number of email rules.
     *
     * @return the number of email rules
     */
    @Override
    public int getEmailRulesCount()
    {
        return _emailRuleLocalService.getEmailRulesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _emailRuleLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _emailRuleLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _emailRuleLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the email rule in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EmailRuleLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param emailRule the email rule
     * @return the email rule that was updated
     */
    @Override
    public com.alepo.se.notification.model.EmailRule updateEmailRule(com.alepo.se.notification.model.EmailRule emailRule)
    {
        return _emailRuleLocalService.updateEmailRule(emailRule);
    }


    @Override
    public EmailRuleLocalService getWrappedService()
    {
        return _emailRuleLocalService;
    }


    @Override
    public void setWrappedService(EmailRuleLocalService emailRuleLocalService)
    {
        _emailRuleLocalService = emailRuleLocalService;
    }

    private EmailRuleLocalService _emailRuleLocalService;
}