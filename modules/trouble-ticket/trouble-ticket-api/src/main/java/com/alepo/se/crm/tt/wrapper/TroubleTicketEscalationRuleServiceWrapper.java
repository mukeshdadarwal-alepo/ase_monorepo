package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalService;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalServiceWrapper;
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
public class TroubleTicketEscalationRuleServiceWrapper extends TroubleTicketEscalationRuleLocalServiceWrapper
{

    public TroubleTicketEscalationRuleServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TroubleTicketEscalationRuleLocalService troubleTicketEscalationRuleLocalService)
    {
        setWrappedService(troubleTicketEscalationRuleLocalService);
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


    // Actionable Dynamic Query Methods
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
    public TroubleTicketEscalationRule addTroubleTicketEscalationRule(TroubleTicketEscalationRule escalationRule) throws SystemException
    {
        escalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTroubleTicketEscalationRule(escalationRule);
    }


    @Override
    public TroubleTicketEscalationRule createTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
    {
        TroubleTicketEscalationRule escalationRule = super.createTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
        escalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return escalationRule;
    }


    @Override
    public TroubleTicketEscalationRule fetchTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex)
    {
        TroubleTicketEscalationRule escalationRule = super.fetchTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
        if (escalationRule != null && escalationRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return escalationRule;
    }


    @Override
    public TroubleTicketEscalationRule getTroubleTicketEscalationRule(long troubleTicketEscalationRuleIndex) throws PortalException
    {
        TroubleTicketEscalationRule escalationRule = super.getTroubleTicketEscalationRule(troubleTicketEscalationRuleIndex);
        if (escalationRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TroubleTicketEscalationRule does not exist for current company");
        }
        return escalationRule;
    }


    @Override
    public List<TroubleTicketEscalationRule> getTroubleTicketEscalationRules(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTroubleTicketEscalationRulesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Custom finder methods with company ID handling
    @Override
    public List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return super.findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex);
    }


    @Override
    public List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return super.getEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex);
    }


    @Override
    public List<TroubleTicketEscalationRule> getAppropriateEscalationRuleByCategoryAndSubCategory(TroubleTickets ticket, long categoryIndex,
            long subCategoryIndex)
    {
        return super.getAppropriateEscalationRuleByCategoryAndSubCategory(ticket, categoryIndex, subCategoryIndex);
    }


    // PersistedModel methods with company ID handling
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TroubleTicketEscalationRule)
        {
            TroubleTicketEscalationRule escalationRule = (TroubleTicketEscalationRule) persistedModel;
            if (escalationRule.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TroubleTicketEscalationRule does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public TroubleTicketEscalationRule updateTroubleTicketEscalationRule(TroubleTicketEscalationRule escalationRule)
    {
        if (escalationRule.getCompanyId() == 0)
        {
            escalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTroubleTicketEscalationRule(escalationRule);
    }
}