package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.ChargePolicy;
import com.alepo.se.crm.pc.service.ChargePolicyLocalService;
import com.alepo.se.crm.pc.service.ChargePolicyLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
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
public class ChargePolicyServiceWrapper extends ChargePolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ChargePolicyServiceWrapper.class);


    public ChargePolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ChargePolicyLocalService chargePolicyLocalService)
    {
        setWrappedService(chargePolicyLocalService);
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


    // Base operations with company ID handling
    @Override
    public ChargePolicy addChargePolicy(ChargePolicy chargePolicy)
    {
        chargePolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addChargePolicy(chargePolicy);
    }


    @Override
    public ChargePolicy createChargePolicy(long chargePolicyIndex)
    {
        ChargePolicy chargePolicy = super.createChargePolicy(chargePolicyIndex);
        chargePolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return chargePolicy;
    }


    @Override
    public ChargePolicy fetchChargePolicy(long chargePolicyIndex)
    {
        ChargePolicy chargePolicy = super.fetchChargePolicy(chargePolicyIndex);
        if (chargePolicy != null && chargePolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return chargePolicy;
    }


    @Override
    public ChargePolicy getChargePolicy(long chargePolicyIndex) throws PortalException
    {
        ChargePolicy chargePolicy = super.getChargePolicy(chargePolicyIndex);
        if (chargePolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("ChargePolicy does not exist for current company");
        }
        return chargePolicy;
    }


    @Override
    public List<ChargePolicy> getChargePolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getChargePoliciesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public ChargePolicy updateChargePolicy(ChargePolicy chargePolicy)
    {
        if (chargePolicy.getCompanyId() == 0)
        {
            chargePolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateChargePolicy(chargePolicy);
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
        if (persistedModel instanceof ChargePolicy)
        {
            ChargePolicy chargePolicy = (ChargePolicy) persistedModel;
            if (chargePolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("ChargePolicy does not exist for current company");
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