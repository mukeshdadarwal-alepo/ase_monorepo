package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalService;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class BillingPolicyServiceWrapper extends BillingPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BillingPolicyServiceWrapper.class);


    public BillingPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BillingPolicyLocalService billingPolicyLocalService)
    {
        setWrappedService(billingPolicyLocalService);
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
    public BillingPolicy addBillingPolicy(BillingPolicy billingPolicy) throws SystemException, AlepoRollBackException, NumberFormatException
    {
        billingPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBillingPolicy(billingPolicy);
    }


    @Override
    public BillingPolicy getBillingPolicy(String billingPolicyName) throws SystemException
    {
        try
        {
            DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("billingPolicyName").eq(billingPolicyName));
            List<BillingPolicy> results = dynamicQuery(query);
            if (results != null && !results.isEmpty())
            {
                return results.get(0);
            }
            return null;
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    @Override
    public void isBillingPolicyAssociateWithSubscriber(Long billingPolicyIndex) throws SystemException, AlepoRollBackException
    {
        super.isBillingPolicyAssociateWithSubscriber(billingPolicyIndex);
    }


    @Override
    public ArrayList<BillingPolicy> getActiveBillingPolicies() throws SystemException
    {
        ArrayList<BillingPolicy> activeBillingPolicies = new ArrayList<>();
        List<BillingPolicy> allPolicies = dynamicQuery(dynamicQuery());
        for (BillingPolicy policy : allPolicies)
        {
            if (policy.getIsActive() && !policy.getIsWithdrawn())
            {
                activeBillingPolicies.add(policy);
            }
        }
        return activeBillingPolicies;
    }


    @Override
    public List<BillingPolicy> getBillingPolicyByTaxType(int taxTypeIndex) throws SystemException, NoSuchBillingPolicyException
    {
        return super.getBillingPolicyByTaxType(taxTypeIndex);
    }


    // Base operations with company ID handling
    @Override
    public BillingPolicy createBillingPolicy(long billingPolicyIndex)
    {
        BillingPolicy billingPolicy = super.createBillingPolicy(billingPolicyIndex);
        billingPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billingPolicy;
    }


    @Override
    public BillingPolicy fetchBillingPolicy(long billingPolicyIndex)
    {
        BillingPolicy billingPolicy = super.fetchBillingPolicy(billingPolicyIndex);
        if (billingPolicy != null && billingPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return billingPolicy;
    }


    @Override
    public BillingPolicy getBillingPolicy(long billingPolicyIndex) throws PortalException
    {
        BillingPolicy billingPolicy = super.getBillingPolicy(billingPolicyIndex);
        if (billingPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("BillingPolicy does not exist for current company");
        }
        return billingPolicy;
    }


    @Override
    public List<BillingPolicy> getBillingPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBillingPoliciesCount()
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


    // Pass-through methods that don't need company ID handling
    @Override
    public Date getEndDate(long accountIndex, ServiceOptions serviceOption, Date startDate, Date dateStamp) throws PortalException, SystemException
    {
        return super.getEndDate(accountIndex, serviceOption, startDate, dateStamp);
    }


    @Override
    public double getProrateCoefficient(long billingPolicyIndex, Date servicEndDate, long serviceOptionIndex) throws PortalException, SystemException
    {
        return super.getProrateCoefficient(billingPolicyIndex, servicEndDate, serviceOptionIndex);
    }


    @Override
    public boolean hasAdvancePaymentPromotionType(BillingPolicy billingPolicy)
    {
        return super.hasAdvancePaymentPromotionType(billingPolicy);
    }


    @Override
    public FreezeAccountPolicy fetchFreezeAccountPolicy(long billingPolicyIndex)
    {
        return super.fetchFreezeAccountPolicy(billingPolicyIndex);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BillingPolicy)
        {
            BillingPolicy billingPolicy = (BillingPolicy) persistedModel;
            if (billingPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("BillingPolicy does not exist for current company");
            }
        }
        return persistedModel;
    }
}