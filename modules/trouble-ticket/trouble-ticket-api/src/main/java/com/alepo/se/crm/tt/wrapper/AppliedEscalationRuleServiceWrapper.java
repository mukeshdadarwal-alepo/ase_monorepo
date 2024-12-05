package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.AppliedEscalationRule;
import com.alepo.se.crm.tt.service.AppliedEscalationRuleLocalService;
import com.alepo.se.crm.tt.service.AppliedEscalationRuleLocalServiceWrapper;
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
public class AppliedEscalationRuleServiceWrapper extends AppliedEscalationRuleLocalServiceWrapper
{

    public AppliedEscalationRuleServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AppliedEscalationRuleLocalService appliedEscalationRuleLocalService)
    {
        setWrappedService(appliedEscalationRuleLocalService);
    }


    // Dynamic Query Methods
    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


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


    // Custom finder methods
    @Override
    public List<AppliedEscalationRule> findByTroubleTicket(long troubleTicketIndex) throws SystemException
    {
        return super.findByTroubleTicket(troubleTicketIndex);
    }


    @Override
    public int getAppliedEscalationRuleCount(long troubleTicketIndex)
    {
        return super.getAppliedEscalationRuleCount(troubleTicketIndex);
    }


    // Actionable Dynamic Query methods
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


    // CRUD Operations
    @Override
    public AppliedEscalationRule addAppliedEscalationRule(AppliedEscalationRule appliedEscalationRule) throws SystemException
    {
        appliedEscalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAppliedEscalationRule(appliedEscalationRule);
    }


    @Override
    public AppliedEscalationRule createAppliedEscalationRule(long appliedEscalationRuleIndex)
    {
        AppliedEscalationRule appliedEscalationRule = super.createAppliedEscalationRule(appliedEscalationRuleIndex);
        appliedEscalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return appliedEscalationRule;
    }


    @Override
    public AppliedEscalationRule updateAppliedEscalationRule(AppliedEscalationRule appliedEscalationRule)
    {
        if (appliedEscalationRule.getCompanyId() == 0)
        {
            appliedEscalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateAppliedEscalationRule(appliedEscalationRule);
    }


    @Override
    public AppliedEscalationRule fetchAppliedEscalationRule(long appliedEscalationRuleIndex)
    {
        AppliedEscalationRule appliedEscalationRule = super.fetchAppliedEscalationRule(appliedEscalationRuleIndex);
        if (appliedEscalationRule != null && appliedEscalationRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return appliedEscalationRule;
    }


    @Override
    public AppliedEscalationRule getAppliedEscalationRule(long appliedEscalationRuleIndex) throws PortalException
    {
        AppliedEscalationRule appliedEscalationRule = super.getAppliedEscalationRule(appliedEscalationRuleIndex);
        if (appliedEscalationRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("AppliedEscalationRule does not exist for current company");
        }
        return appliedEscalationRule;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AppliedEscalationRule)
        {
            AppliedEscalationRule appliedEscalationRule = (AppliedEscalationRule) persistedModel;
            if (appliedEscalationRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("AppliedEscalationRule does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<AppliedEscalationRule> getAppliedEscalationRules(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAppliedEscalationRulesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }
}