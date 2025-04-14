package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalService;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceWrapper;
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
public class PlanServiceOptionsWrapper extends PlanServiceOptionsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PlanServiceOptionsWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PlanServiceOptions entity does not belong to the current company";


    public PlanServiceOptionsWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PlanServiceOptionsLocalService planServiceOptionsLocalService)
    {
        setWrappedService(planServiceOptionsLocalService);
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


    // Custom Methods from LocalServiceImpl
    @Override
    public boolean isServiceAssociated(long serviceIndex) throws SystemException
    {
        DynamicQuery query = super.dynamicQuery();
        query = DynamicQueryUtil.addCompanyIdRestriction(query);
        return super.isServiceAssociated(serviceIndex);
    }


    @Override
    public PlanServiceOptions deletePlanServiceOptions(PlanServiceOptions planServiceOptions) throws SystemException, AlepoRollBackException
    {
        if (planServiceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePlanServiceOptions(planServiceOptions);
    }


    @Override
    public PlanServiceOptions createServiceOptionAssociationWithPlan(long planIndex, ServiceOptions serviceOption)
            throws SystemException, AlepoRollBackException
    {
        PlanServiceOptions planServiceOptions = super.createServiceOptionAssociationWithPlan(planIndex, serviceOption);
        planServiceOptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return planServiceOptions;
    }


    @Override
    public PlanServiceOptions addPlanServiceOptions(PlanServiceOptions planServiceOptions) throws SystemException, AlepoRollBackException
    {
        planServiceOptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPlanServiceOptions(planServiceOptions);
    }


    @Override
    public PlanServiceOptions getPlanServiceOptions(long planIndex, long serviceIndex, long serviceOptionIndex)
            throws SystemException, NoSuchPlanServiceOptionsException
    {
        return super.getPlanServiceOptions(planIndex, serviceIndex, serviceOptionIndex);
    }


    @Override
    public List<PlanServiceOptions> getPlanServiceOptionsByServiceOption(long serviceOptionIndex)
            throws SystemException, NoSuchPlanServiceOptionsException
    {
        return super.getPlanServiceOptionsByServiceOption(serviceOptionIndex);
    }


    @Override
    public List<PlanServiceOptions> getPlanServiceOptionsListByPlan(long planIndex) throws SystemException, NoSuchPlanServiceOptionsException
    {
        return super.getPlanServiceOptionsListByPlan(planIndex);
    }


    @Override
    public void clonePlanServiceOption(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException, AlepoRollBackException
    {
        super.clonePlanServiceOption(oldServiceOptionIndex, newServiceOptionIndex);
    }


    // CRUD Operations
    @Override
    public PlanServiceOptions createPlanServiceOptions(long planServiceOptionIndex)
    {
        PlanServiceOptions planServiceOptions = super.createPlanServiceOptions(planServiceOptionIndex);
        planServiceOptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return planServiceOptions;
    }


    @Override
    public PlanServiceOptions deletePlanServiceOptions(long planServiceOptionIndex) throws PortalException
    {
        PlanServiceOptions planServiceOptions = getPlanServiceOptions(planServiceOptionIndex);
        if (planServiceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePlanServiceOptions(planServiceOptionIndex);
    }


    @Override
    public PlanServiceOptions fetchPlanServiceOptions(long planServiceOptionIndex)
    {
        PlanServiceOptions planServiceOptions = super.fetchPlanServiceOptions(planServiceOptionIndex);
        if (planServiceOptions != null && planServiceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return planServiceOptions;
    }


    @Override
    public PlanServiceOptions getPlanServiceOptions(long planServiceOptionIndex) throws PortalException
    {
        PlanServiceOptions planServiceOptions = super.getPlanServiceOptions(planServiceOptionIndex);
        if (planServiceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return planServiceOptions;
    }


    @Override
    public PlanServiceOptions updatePlanServiceOptions(PlanServiceOptions planServiceOptions)
    {
        if (planServiceOptions.getCompanyId() == 0)
        {
            planServiceOptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (planServiceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePlanServiceOptions(planServiceOptions);
    }


    // List and Count Methods
    @Override
    public List<PlanServiceOptions> getPlanServiceOptionses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPlanServiceOptionsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PlanServiceOptions)
        {
            PlanServiceOptions planServiceOptions = (PlanServiceOptions) persistedModel;
            if (planServiceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PlanServiceOptions)
        {
            ((PlanServiceOptions) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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