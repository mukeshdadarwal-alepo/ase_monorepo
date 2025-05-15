package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalService;
import com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalServiceWrapper;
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
public class FreezeAccountPolicyServiceWrapper extends FreezeAccountPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(FreezeAccountPolicyServiceWrapper.class);


    public FreezeAccountPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(FreezeAccountPolicyLocalService freezeAccountPolicyLocalService)
    {
        setWrappedService(freezeAccountPolicyLocalService);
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
    public FreezeAccountPolicy getFreezeAccountPolicy()
    {
        // Use wrapped methods to ensure company ID restrictions
        try
        {
            List<FreezeAccountPolicy> policies = getFreezeAccountPolicies(0, getFreezeAccountPoliciesCount());
            if (policies != null && !policies.isEmpty())
            {
                return policies.get(0);
            }
        }
        catch (SystemException e)
        {
            _logger.error("Error retrieving freeze account policy", e);
        }
        return null;
    }


    @Override
    public List<FreezeAccountPolicy> getActiveFreezePolicies()
    {
        // Using persistence directly as it already handles company ID
        return super.getActiveFreezePolicies();
    }


    // Base operations with company ID handling
    @Override
    public FreezeAccountPolicy addFreezeAccountPolicy(FreezeAccountPolicy freezeAccountPolicy)
    {
        freezeAccountPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addFreezeAccountPolicy(freezeAccountPolicy);
    }


    @Override
    public FreezeAccountPolicy createFreezeAccountPolicy(long freezeAccountPolicyIndex)
    {
        FreezeAccountPolicy policy = super.createFreezeAccountPolicy(freezeAccountPolicyIndex);
        policy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return policy;
    }


    @Override
    public FreezeAccountPolicy fetchFreezeAccountPolicy(long freezeAccountPolicyIndex)
    {
        FreezeAccountPolicy policy = super.fetchFreezeAccountPolicy(freezeAccountPolicyIndex);
        if (policy != null && policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return policy;
    }


    @Override
    public FreezeAccountPolicy getFreezeAccountPolicy(long freezeAccountPolicyIndex) throws PortalException
    {
        FreezeAccountPolicy policy = super.getFreezeAccountPolicy(freezeAccountPolicyIndex);
        if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("FreezeAccountPolicy does not exist for current company");
        }
        return policy;
    }


    @Override
    public List<FreezeAccountPolicy> getFreezeAccountPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getFreezeAccountPoliciesCount()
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
        if (persistedModel instanceof FreezeAccountPolicy)
        {
            FreezeAccountPolicy policy = (FreezeAccountPolicy) persistedModel;
            if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("FreezeAccountPolicy does not exist for current company");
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