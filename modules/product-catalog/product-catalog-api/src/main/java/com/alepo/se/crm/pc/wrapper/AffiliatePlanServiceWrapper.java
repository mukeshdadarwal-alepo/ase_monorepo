package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.AffiliatePlan;
import com.alepo.se.crm.pc.service.AffiliatePlanLocalService;
import com.alepo.se.crm.pc.service.AffiliatePlanLocalServiceWrapper;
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
public class AffiliatePlanServiceWrapper extends AffiliatePlanLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AffiliatePlanServiceWrapper.class);


    public AffiliatePlanServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AffiliatePlanLocalService affiliatePlanLocalService)
    {
        setWrappedService(affiliatePlanLocalService);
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


    // Implementation-specific methods
    @Override
    public void createAffiliatePlanMaping(long planIndex, String affiliateIndex) throws SystemException
    {
        // Company ID is handled in the createMapping method
        super.createAffiliatePlanMaping(planIndex, affiliateIndex);
    }


    @Override
    public List<AffiliatePlan> getAffiliatePlans(long planIndex) throws SystemException
    {
        // Company ID is already handled in the persistence layer
        return super.getAffiliatePlans(planIndex);
    }


    @Override
    public List<Long> getAffiliates(long planIndex) throws SystemException
    {
        // Company ID is handled through getAffiliatePlans
        return super.getAffiliates(planIndex);
    }


    @Override
    public void removeAffiliatePlanMapping(long planIndex) throws SystemException
    {
        // Company ID is handled through getAffiliatePlans
        super.removeAffiliatePlanMapping(planIndex);
    }


    // Base operation methods with company ID handling
    @Override
    public AffiliatePlan addAffiliatePlan(AffiliatePlan affiliatePlan)
    {
        affiliatePlan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAffiliatePlan(affiliatePlan);
    }


    @Override
    public AffiliatePlan createAffiliatePlan(long affiliatePlanIndex)
    {
        AffiliatePlan affiliatePlan = super.createAffiliatePlan(affiliatePlanIndex);
        affiliatePlan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliatePlan;
    }


    @Override
    public AffiliatePlan fetchAffiliatePlan(long affiliatePlanIndex)
    {
        AffiliatePlan affiliatePlan = super.fetchAffiliatePlan(affiliatePlanIndex);
        if (affiliatePlan != null && affiliatePlan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return affiliatePlan;
    }


    @Override
    public AffiliatePlan getAffiliatePlan(long affiliatePlanIndex) throws PortalException
    {
        AffiliatePlan affiliatePlan = super.getAffiliatePlan(affiliatePlanIndex);
        if (affiliatePlan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("AffiliatePlan does not exist for current company");
        }
        return affiliatePlan;
    }


    @Override
    public List<AffiliatePlan> getAffiliatePlans(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAffiliatePlansCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public AffiliatePlan updateAffiliatePlan(AffiliatePlan affiliatePlan)
    {
        if (affiliatePlan.getCompanyId() == 0)
        {
            affiliatePlan.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateAffiliatePlan(affiliatePlan);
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
        if (persistedModel instanceof AffiliatePlan)
        {
            AffiliatePlan affiliatePlan = (AffiliatePlan) persistedModel;
            if (affiliatePlan.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("AffiliatePlan does not exist for current company");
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