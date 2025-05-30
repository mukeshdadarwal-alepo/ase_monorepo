package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.PackageAdvisorLog;
import com.alepo.se.crm.pc.service.PackageAdvisorLogLocalService;
import com.alepo.se.crm.pc.service.PackageAdvisorLogLocalServiceWrapper;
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
public class PackageAdvisorLogServiceWrapper extends PackageAdvisorLogLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PackageAdvisorLogServiceWrapper.class);


    public PackageAdvisorLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PackageAdvisorLogLocalService packageAdvisorLogLocalService)
    {
        setWrappedService(packageAdvisorLogLocalService);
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
    public PackageAdvisorLog createPackageAdvisorLog(long packageAdvisorLogIndex)
    {
        PackageAdvisorLog packageAdvisorLog = super.createPackageAdvisorLog(packageAdvisorLogIndex);
        packageAdvisorLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return packageAdvisorLog;
    }


    @Override
    public PackageAdvisorLog addPackageAdvisorLog(PackageAdvisorLog packageAdvisorLog) throws SystemException
    {
        packageAdvisorLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPackageAdvisorLog(packageAdvisorLog);
    }


    // Fetch/Get Methods
    @Override
    public PackageAdvisorLog fetchPackageAdvisorLog(long packageAdvisorLogIndex)
    {
        PackageAdvisorLog packageAdvisorLog = super.fetchPackageAdvisorLog(packageAdvisorLogIndex);
        if (packageAdvisorLog != null && packageAdvisorLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return packageAdvisorLog;
    }


    @Override
    public PackageAdvisorLog getPackageAdvisorLog(long packageAdvisorLogIndex) throws PortalException
    {
        PackageAdvisorLog packageAdvisorLog = super.getPackageAdvisorLog(packageAdvisorLogIndex);
        if (packageAdvisorLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("PackageAdvisorLog does not exist for current company");
        }
        return packageAdvisorLog;
    }


    @Override
    public List<PackageAdvisorLog> getPackageAdvisorLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPackageAdvisorLogsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Update Method
    @Override
    public PackageAdvisorLog updatePackageAdvisorLog(PackageAdvisorLog packageAdvisorLog)
    {
        if (packageAdvisorLog.getCompanyId() == 0)
        {
            packageAdvisorLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePackageAdvisorLog(packageAdvisorLog);
    }


    // Delete Methods
    @Override
    public PackageAdvisorLog deletePackageAdvisorLog(PackageAdvisorLog packageAdvisorLog)
    {
        if (packageAdvisorLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.warn("Attempt to delete PackageAdvisorLog from different company");
            return packageAdvisorLog;
        }
        return super.deletePackageAdvisorLog(packageAdvisorLog);
    }


    @Override
    public PackageAdvisorLog deletePackageAdvisorLog(long packageAdvisorLogIndex) throws PortalException
    {
        PackageAdvisorLog packageAdvisorLog = getPackageAdvisorLog(packageAdvisorLogIndex);
        return deletePackageAdvisorLog(packageAdvisorLog);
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
        if (persistedModel instanceof PackageAdvisorLog)
        {
            PackageAdvisorLog packageAdvisorLog = (PackageAdvisorLog) persistedModel;
            if (packageAdvisorLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("PackageAdvisorLog does not exist for current company");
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