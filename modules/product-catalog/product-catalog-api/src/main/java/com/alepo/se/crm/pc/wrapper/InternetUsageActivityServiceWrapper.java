package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.InternetUsageActivity;
import com.alepo.se.crm.pc.service.InternetUsageActivityLocalService;
import com.alepo.se.crm.pc.service.InternetUsageActivityLocalServiceWrapper;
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
public class InternetUsageActivityServiceWrapper extends InternetUsageActivityLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(InternetUsageActivityServiceWrapper.class);


    public InternetUsageActivityServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(InternetUsageActivityLocalService internetUsageActivityLocalService)
    {
        setWrappedService(internetUsageActivityLocalService);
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
    public InternetUsageActivity addInternetUsageActivity(InternetUsageActivity internetUsageActivity)
    {
        internetUsageActivity.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addInternetUsageActivity(internetUsageActivity);
    }


    @Override
    public InternetUsageActivity createInternetUsageActivity(long activityID)
    {
        InternetUsageActivity activity = super.createInternetUsageActivity(activityID);
        activity.setCompanyId(CompanyThreadLocal.getCompanyId());
        return activity;
    }


    @Override
    public InternetUsageActivity fetchInternetUsageActivity(long activityID)
    {
        InternetUsageActivity activity = super.fetchInternetUsageActivity(activityID);
        if (activity != null && activity.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return activity;
    }


    @Override
    public InternetUsageActivity getInternetUsageActivity(long activityID) throws PortalException
    {
        InternetUsageActivity activity = super.getInternetUsageActivity(activityID);
        if (activity.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("InternetUsageActivity does not exist for current company");
        }
        return activity;
    }


    @Override
    public List<InternetUsageActivity> getInternetUsageActivities(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getInternetUsageActivitiesCount()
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
        if (persistedModel instanceof InternetUsageActivity)
        {
            InternetUsageActivity activity = (InternetUsageActivity) persistedModel;
            if (activity.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("InternetUsageActivity does not exist for current company");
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
