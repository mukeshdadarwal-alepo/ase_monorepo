package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.RewardPointPolicies;
import com.alepo.se.crm.pc.service.RewardPointPoliciesLocalService;
import com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceWrapper;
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
public class RewardPointPoliciesWrapper extends RewardPointPoliciesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(RewardPointPoliciesWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "RewardPointPolicies entity does not belong to the current company";


    public RewardPointPoliciesWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RewardPointPoliciesLocalService rewardPointPoliciesLocalService)
    {
        setWrappedService(rewardPointPoliciesLocalService);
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
    public RewardPointPolicies getRedemptionPoliciesByPlan(long planIndex) throws SystemException
    {
        return super.getRedemptionPoliciesByPlan(planIndex);
    }


    @Override
    public boolean isRewardPointPolicyDefine(long planIndex) throws SystemException
    {
        return super.isRewardPointPolicyDefine(planIndex);
    }


    @Override
    public Integer getRewardPointCost(double offerCost, long planIndex) throws SystemException
    {
        return super.getRewardPointCost(offerCost, planIndex);
    }


    // CRUD Operations
    @Override
    public RewardPointPolicies addRewardPointPolicies(RewardPointPolicies rewardPointPolicies)
    {
        rewardPointPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRewardPointPolicies(rewardPointPolicies);
    }


    @Override
    public RewardPointPolicies createRewardPointPolicies(long rewardPointPolicyIndex)
    {
        RewardPointPolicies rewardPointPolicies = super.createRewardPointPolicies(rewardPointPolicyIndex);
        rewardPointPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return rewardPointPolicies;
    }


    @Override
    public RewardPointPolicies deleteRewardPointPolicies(long rewardPointPolicyIndex) throws PortalException
    {
        RewardPointPolicies rewardPointPolicies = getRewardPointPolicies(rewardPointPolicyIndex);
        if (rewardPointPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteRewardPointPolicies(rewardPointPolicyIndex);
    }


    @Override
    public RewardPointPolicies deleteRewardPointPolicies(RewardPointPolicies rewardPointPolicies)
    {
        if (rewardPointPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteRewardPointPolicies(rewardPointPolicies);
    }


    @Override
    public RewardPointPolicies fetchRewardPointPolicies(long rewardPointPolicyIndex)
    {
        RewardPointPolicies rewardPointPolicies = super.fetchRewardPointPolicies(rewardPointPolicyIndex);
        if (rewardPointPolicies != null && rewardPointPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return rewardPointPolicies;
    }


    @Override
    public RewardPointPolicies getRewardPointPolicies(long rewardPointPolicyIndex) throws PortalException
    {
        RewardPointPolicies rewardPointPolicies = super.getRewardPointPolicies(rewardPointPolicyIndex);
        if (rewardPointPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return rewardPointPolicies;
    }


    @Override
    public RewardPointPolicies updateRewardPointPolicies(RewardPointPolicies rewardPointPolicies)
    {
        if (rewardPointPolicies.getCompanyId() == 0)
        {
            rewardPointPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (rewardPointPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateRewardPointPolicies(rewardPointPolicies);
    }


    // List and Count Methods
    @Override
    public List<RewardPointPolicies> getRewardPointPolicieses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRewardPointPoliciesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RewardPointPolicies)
        {
            RewardPointPolicies rewardPointPolicies = (RewardPointPolicies) persistedModel;
            if (rewardPointPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof RewardPointPolicies)
        {
            ((RewardPointPolicies) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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