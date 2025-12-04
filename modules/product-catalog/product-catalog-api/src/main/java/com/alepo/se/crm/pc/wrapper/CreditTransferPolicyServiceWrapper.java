package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferPolicyLocalService;
import com.alepo.se.crm.pc.service.CreditTransferPolicyLocalServiceWrapper;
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
public class CreditTransferPolicyServiceWrapper extends CreditTransferPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CreditTransferPolicyServiceWrapper.class);


    public CreditTransferPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CreditTransferPolicyLocalService creditTransferPolicyLocalService)
    {
        setWrappedService(creditTransferPolicyLocalService);
    }


    // Dynamic query methods with company ID restrictions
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


    // Custom implementation methods with company ID handling
    @Override
    public CreditTransferPolicy updateCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        if (creditTransferPolicy.getCompanyId() == 0)
        {
            creditTransferPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateCreditTransferPolicy(creditTransferPolicy);
    }


    @Override
    public CreditTransferPolicy deleteCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy) throws SystemException
    {
        // Verify company ID before deletion
        if (creditTransferPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException("Cannot delete credit transfer policy from different company");
        }
        return super.deleteCreditTransferPolicy(creditTransferPolicy);
    }


    @Override
    public List<CreditTransferPolicy> getCreditTransferPolicy() throws SystemException
    {
        return dynamicQuery(dynamicQuery()); // Uses wrapped dynamic query with company ID
    }


    @Override
    public CreditTransferPolicy getGiftPolicyForTransaction(String srcPlanIndex, String destPlanIndex) throws SystemException
    {
        // Uses getGiftPolicyByGifterAndGifteePlan which already has company ID handling
        return super.getGiftPolicyForTransaction(srcPlanIndex, destPlanIndex);
    }


    @Override
    public CreditTransferPolicy getGiftPolicyByGifterAndGifteePlan(String gifterPlan, String gifteePlan) throws SystemException
    {
        // Using persistence directly as it already handles company ID
        return super.getGiftPolicyByGifterAndGifteePlan(gifterPlan, gifteePlan);
    }


    // Base operations with company ID handling
    @Override
    public CreditTransferPolicy addCreditTransferPolicy(CreditTransferPolicy creditTransferPolicy)
    {
        creditTransferPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCreditTransferPolicy(creditTransferPolicy);
    }


    @Override
    public CreditTransferPolicy createCreditTransferPolicy(long creditTransferPolicyIndex)
    {
        CreditTransferPolicy policy = super.createCreditTransferPolicy(creditTransferPolicyIndex);
        policy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return policy;
    }


    @Override
    public CreditTransferPolicy fetchCreditTransferPolicy(long creditTransferPolicyIndex)
    {
        CreditTransferPolicy policy = super.fetchCreditTransferPolicy(creditTransferPolicyIndex);
        if (policy != null && policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return policy;
    }


    @Override
    public CreditTransferPolicy getCreditTransferPolicy(long creditTransferPolicyIndex) throws PortalException
    {
        CreditTransferPolicy policy = super.getCreditTransferPolicy(creditTransferPolicyIndex);
        if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CreditTransferPolicy does not exist for current company");
        }
        return policy;
    }


    @Override
    public List<CreditTransferPolicy> getCreditTransferPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCreditTransferPoliciesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CreditTransferPolicy)
        {
            CreditTransferPolicy policy = (CreditTransferPolicy) persistedModel;
            if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("CreditTransferPolicy does not exist for current company");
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