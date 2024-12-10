package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.PlanLocalService;
import com.alepo.se.crm.pc.service.PlanLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class PlanServiceWrapper extends PlanLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PlanServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "Plan entity does not belong to the current company";


    public PlanServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PlanLocalService planLocalService)
    {
        setWrappedService(planLocalService);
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


    // Plan-specific Methods from LocalServiceImpl
    @Override
    public Plan deletePlan(Plan plan) throws SystemException, AlepoRollBackException
    {
        if (plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePlan(plan);
    }


    @Override
    public Plan getPlan(String planName) throws SystemException
    {
        return super.getPlan(planName);
    }


    @Override
    public List<Plan> getAllNonConfigRewordPolicyPlans() throws SystemException, NoSuchPlanException
    {
        DynamicQuery baseQuery = super.dynamicQuery();
        baseQuery = DynamicQueryUtil.addCompanyIdRestriction(baseQuery);
        return super.getAllNonConfigRewordPolicyPlans();
    }


    @Override
    public List<Plan> getPlansByBillingPolicy(long billingIndex) throws SystemException, NoSuchPlanException
    {
        return super.getPlansByBillingPolicy(billingIndex);
    }


    @Override
    public String getPlanName(Long planIndex) throws PortalException, SystemException
    {
        Plan plan = getPlan(planIndex);
        if (plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return plan.getPlanName();
    }


    @Override
    public boolean isPlanAutoApprove(Long planIndex) throws SystemException, PortalException
    {
        Plan plan = getPlan(planIndex);
        if (plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.isPlanAutoApprove(planIndex);
    }


    @Override
    public void clearCache() throws SystemException, NoSuchPlanException
    {
        super.clearCache();
    }


    // CRUD Operations from LocalServiceBaseImpl
    @Override
    public Plan addPlan(Plan plan) throws SystemException
    {
        plan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPlan(plan);
    }


    @Override
    public Plan createPlan(long planIndex)
    {
        Plan plan = super.createPlan(planIndex);
        plan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return plan;
    }


    @Override
    public Plan deletePlan(long planIndex) throws PortalException
    {
        Plan plan = getPlan(planIndex);
        if (plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePlan(planIndex);
    }


    @Override
    public Plan fetchPlan(long planIndex)
    {
        Plan plan = super.fetchPlan(planIndex);
        if (plan != null && plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return plan;
    }


    @Override
    public Plan getPlan(long planIndex) throws PortalException
    {
        Plan plan = super.getPlan(planIndex);
        if (plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return plan;
    }


    @Override
    public Plan updatePlan(Plan plan)
    {
        if (plan.getCompanyId() == 0)
        {
            plan.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePlan(plan);
    }


    // List and Count Methods
    @Override
    public List<Plan> getPlans(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPlansCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Plan)
        {
            Plan plan = (Plan) persistedModel;
            if (plan.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Plan)
        {
            ((Plan) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}