package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.EmailRule;
import com.alepo.se.notification.service.EmailRuleLocalService;
import com.alepo.se.notification.service.EmailRuleLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class EmailRuleServiceWrapper extends EmailRuleLocalServiceWrapper
{

    public EmailRuleServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(EmailRuleLocalService emailRuleLocalService)
    {
        setWrappedService(emailRuleLocalService);
    }


    // Dynamic Query Methods
    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end);
    }


    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end, orderByComparator);
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), projection);
    }


    // Actionable Query Methods
    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = super.getActionableDynamicQuery();
        actionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = super.getIndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return indexableActionableDynamicQuery;
    }


    // CRUD Operations with Company ID handling
    @Override
    public EmailRule addEmailRule(EmailRule emailRule) throws SystemException
    {
        emailRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addEmailRule(emailRule);
    }


    @Override
    public EmailRule createEmailRule(long ruleIndex)
    {
        EmailRule emailRule = super.createEmailRule(ruleIndex);
        emailRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return emailRule;
    }


    @Override
    public EmailRule fetchEmailRule(long ruleIndex)
    {
        EmailRule emailRule = super.fetchEmailRule(ruleIndex);
        if (emailRule != null && emailRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return emailRule;
    }


    @Override
    public EmailRule getEmailRule(long ruleIndex) throws PortalException
    {
        EmailRule emailRule = super.getEmailRule(ruleIndex);
        if (emailRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("EmailRule does not exist for current company");
        }
        return emailRule;
    }


    @Override
    public List<EmailRule> getEmailRules(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getEmailRulesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public EmailRule updateEmailRule(EmailRule emailRule)
    {
        if (emailRule.getCompanyId() == 0)
        {
            emailRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateEmailRule(emailRule);
    }


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof EmailRule)
        {
            EmailRule emailRule = (EmailRule) persistedModel;
            if (emailRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("EmailRule does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}