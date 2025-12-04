package com.alepo.report.birt.wrapper;

import com.alepo.report.birt.model.Reports;
import com.alepo.report.birt.service.ReportsLocalService;
import com.alepo.report.birt.service.ReportsLocalServiceWrapper;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ReportsServiceWrapper extends ReportsLocalServiceWrapper
{

    public ReportsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ReportsLocalService reportsLocalService)
    {
        setWrappedService(reportsLocalService);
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


    // Base CRUD Operations with Company ID handling
    @Override
    public Reports addReports(Reports reports) throws SystemException
    {
        reports.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addReports(reports);
    }


    @Override
    public Reports createReports(long reportIndex)
    {
        Reports reports = super.createReports(reportIndex);
        reports.setCompanyId(CompanyThreadLocal.getCompanyId());
        return reports;
    }


    @Override
    public Reports updateReports(Reports reports)
    {
        if (reports.getCompanyId() == 0)
        {
            reports.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateReports(reports);
    }


    @Override
    public Reports fetchReports(long reportIndex)
    {
        Reports reports = super.fetchReports(reportIndex);
        if (reports != null && reports.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return reports;
    }


    @Override
    public Reports getReports(long reportIndex) throws PortalException
    {
        Reports reports = super.getReports(reportIndex);
        if (reports.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Reports does not exist for current company");
        }
        return reports;
    }


    // List Methods
    @Override
    public List<Reports> getReportses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getReportsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Reports)
        {
            Reports reports = (Reports) persistedModel;
            if (reports.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("Reports does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return super.createPersistedModel(primaryKeyObj);
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return super.deletePersistedModel(persistedModel);
    }


    // DSL Query Method
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}
