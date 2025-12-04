package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.PackageAdvisorActivityLog;
import com.alepo.se.crm.pc.service.PackageAdvisorActivityLogLocalService;
import com.alepo.se.crm.pc.service.PackageAdvisorActivityLogLocalServiceWrapper;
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
public class PackageAdvisorActivityLogServiceWrapper extends PackageAdvisorActivityLogLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PackageAdvisorActivityLogServiceWrapper.class);


    public PackageAdvisorActivityLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PackageAdvisorActivityLogLocalService packageAdvisorActivityLogLocalService)
    {
        setWrappedService(packageAdvisorActivityLogLocalService);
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


    // ActionableDynamicQuery Methods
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


    // CRUD Operations with Company ID handling
    @Override
    public PackageAdvisorActivityLog addPackageAdvisorActivityLog(PackageAdvisorActivityLog packageAdvisorActivityLog) throws SystemException
    {
        packageAdvisorActivityLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    @Override
    public PackageAdvisorActivityLog createPackageAdvisorActivityLog(long packageAdvisorActivityLogID)
    {
        PackageAdvisorActivityLog log = super.createPackageAdvisorActivityLog(packageAdvisorActivityLogID);
        log.setCompanyId(CompanyThreadLocal.getCompanyId());
        return log;
    }


    @Override
    public PackageAdvisorActivityLog fetchPackageAdvisorActivityLog(long packageAdvisorActivityLogID)
    {
        PackageAdvisorActivityLog log = super.fetchPackageAdvisorActivityLog(packageAdvisorActivityLogID);
        if (log != null && log.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return log;
    }


    @Override
    public PackageAdvisorActivityLog getPackageAdvisorActivityLog(long packageAdvisorActivityLogID) throws PortalException
    {
        PackageAdvisorActivityLog log = super.getPackageAdvisorActivityLog(packageAdvisorActivityLogID);
        if (log.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("PackageAdvisorActivityLog does not exist for current company");
        }
        return log;
    }


    @Override
    public List<PackageAdvisorActivityLog> getPackageAdvisorActivityLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPackageAdvisorActivityLogsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public PackageAdvisorActivityLog updatePackageAdvisorActivityLog(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        if (packageAdvisorActivityLog.getCompanyId() == 0)
        {
            packageAdvisorActivityLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PackageAdvisorActivityLog)
        {
            PackageAdvisorActivityLog log = (PackageAdvisorActivityLog) persistedModel;
            if (log.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("PackageAdvisorActivityLog does not exist for current company");
            }
        }
        return persistedModel;
    }


    // DSL Query method - no company ID restriction needed as it's handled at the
    // persistence level
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}