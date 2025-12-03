package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.UsageActivityRange;
import com.alepo.se.crm.pc.service.UsageActivityRangeLocalService;
import com.alepo.se.crm.pc.service.UsageActivityRangeLocalServiceWrapper;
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
public class UsageActivityRangeServiceWrapper extends UsageActivityRangeLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(UsageActivityRangeServiceWrapper.class);


    public UsageActivityRangeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(UsageActivityRangeLocalService usageActivityRangeLocalService)
    {
        setWrappedService(usageActivityRangeLocalService);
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
    public UsageActivityRange createUsageActivityRange(long activityRangeID)
    {
        UsageActivityRange usageActivityRange = super.createUsageActivityRange(activityRangeID);
        usageActivityRange.setCompanyId(CompanyThreadLocal.getCompanyId());
        return usageActivityRange;
    }


    @Override
    public UsageActivityRange addUsageActivityRange(UsageActivityRange usageActivityRange) throws SystemException
    {
        usageActivityRange.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addUsageActivityRange(usageActivityRange);
    }


    // Fetch/Get Methods
    @Override
    public UsageActivityRange fetchUsageActivityRange(long activityRangeID)
    {
        UsageActivityRange usageActivityRange = super.fetchUsageActivityRange(activityRangeID);
        if (usageActivityRange != null && usageActivityRange.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return usageActivityRange;
    }


    @Override
    public UsageActivityRange getUsageActivityRange(long activityRangeID) throws PortalException
    {
        UsageActivityRange usageActivityRange = super.getUsageActivityRange(activityRangeID);
        if (usageActivityRange.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("UsageActivityRange does not exist for current company");
        }
        return usageActivityRange;
    }


    @Override
    public List<UsageActivityRange> getUsageActivityRanges(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getUsageActivityRangesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Update Method
    @Override
    public UsageActivityRange updateUsageActivityRange(UsageActivityRange usageActivityRange)
    {
        if (usageActivityRange.getCompanyId() == 0)
        {
            usageActivityRange.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateUsageActivityRange(usageActivityRange);
    }


    // Delete Methods
    @Override
    public UsageActivityRange deleteUsageActivityRange(UsageActivityRange usageActivityRange)
    {
        if (usageActivityRange.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.warn("Attempt to delete UsageActivityRange from different company");
            return usageActivityRange;
        }
        return super.deleteUsageActivityRange(usageActivityRange);
    }


    @Override
    public UsageActivityRange deleteUsageActivityRange(long activityRangeID) throws PortalException
    {
        UsageActivityRange usageActivityRange = getUsageActivityRange(activityRangeID);
        return deleteUsageActivityRange(usageActivityRange);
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UsageActivityRange)
        {
            UsageActivityRange usageActivityRange = (UsageActivityRange) persistedModel;
            if (usageActivityRange.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("UsageActivityRange does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        // DSL queries are typically company-aware by default
        return super.dslQuery(dslQuery);
    }
}