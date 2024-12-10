package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.service.RolloverPoliciesLocalService;
import com.alepo.se.crm.pc.service.RolloverPoliciesLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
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
public class RolloverPoliciesServiceWrapper extends RolloverPoliciesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(RolloverPoliciesServiceWrapper.class);


    public RolloverPoliciesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RolloverPoliciesLocalService rolloverPoliciesLocalService)
    {
        setWrappedService(rolloverPoliciesLocalService);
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


    // Create/Add Methods
    @Override
    public RolloverPolicies createRolloverPolicies(long rolloverPolicyIndex)
    {
        RolloverPolicies rolloverPolicies = super.createRolloverPolicies(rolloverPolicyIndex);
        rolloverPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return rolloverPolicies;
    }


    @Override
    public RolloverPolicies addRolloverPolicies(RolloverPolicies rolloverPolicies)
    {
        rolloverPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRolloverPolicies(rolloverPolicies);
    }


    // Custom Business Method
    @Override
    public RolloverPolicies findByRolloverPoliciesName(String name)
    {
        return super.findByRolloverPoliciesName(name);
    }


    // Fetch/Get Methods
    @Override
    public RolloverPolicies fetchRolloverPolicies(long rolloverPolicyIndex)
    {
        RolloverPolicies rolloverPolicies = super.fetchRolloverPolicies(rolloverPolicyIndex);
        if (rolloverPolicies != null && rolloverPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return rolloverPolicies;
    }


    @Override
    public RolloverPolicies getRolloverPolicies(long rolloverPolicyIndex) throws PortalException
    {
        RolloverPolicies rolloverPolicies = super.getRolloverPolicies(rolloverPolicyIndex);
        if (rolloverPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("RolloverPolicies does not exist for current company");
        }
        return rolloverPolicies;
    }


    @Override
    public List<RolloverPolicies> getRolloverPolicieses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRolloverPoliciesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Update Method
    @Override
    public RolloverPolicies updateRolloverPolicies(RolloverPolicies rolloverPolicies)
    {
        if (rolloverPolicies.getCompanyId() == 0)
        {
            rolloverPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateRolloverPolicies(rolloverPolicies);
    }


    // Delete Methods
    @Override
    public RolloverPolicies deleteRolloverPolicies(RolloverPolicies rolloverPolicies)
    {
        if (rolloverPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.warn("Attempt to delete RolloverPolicies from different company");
            return rolloverPolicies;
        }
        return super.deleteRolloverPolicies(rolloverPolicies);
    }


    @Override
    public RolloverPolicies deleteRolloverPolicies(long rolloverPolicyIndex) throws PortalException
    {
        RolloverPolicies rolloverPolicies = getRolloverPolicies(rolloverPolicyIndex);
        return deleteRolloverPolicies(rolloverPolicies);
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RolloverPolicies)
        {
            RolloverPolicies rolloverPolicies = (RolloverPolicies) persistedModel;
            if (rolloverPolicies.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("RolloverPolicies does not exist for current company");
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