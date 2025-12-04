package com.alepo.report.birt.wrapper;

import com.alepo.report.birt.model.ReportRoleMapping;
import com.alepo.report.birt.service.ReportRoleMappingLocalService;
import com.alepo.report.birt.service.ReportRoleMappingLocalServiceWrapper;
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
public class ReportRoleMappingServiceWrapper extends ReportRoleMappingLocalServiceWrapper
{

    public ReportRoleMappingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ReportRoleMappingLocalService reportRoleMappingLocalService)
    {
        setWrappedService(reportRoleMappingLocalService);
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


    // CRUD Operations with Company ID handling
    @Override
    public ReportRoleMapping addReportRoleMapping(ReportRoleMapping reportRoleMapping) throws SystemException
    {
        reportRoleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addReportRoleMapping(reportRoleMapping);
    }


    @Override
    public ReportRoleMapping createReportRoleMapping(long mappingIndex)
    {
        ReportRoleMapping reportRoleMapping = super.createReportRoleMapping(mappingIndex);
        reportRoleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return reportRoleMapping;
    }


    @Override
    public ReportRoleMapping fetchReportRoleMapping(long mappingIndex)
    {
        ReportRoleMapping reportRoleMapping = super.fetchReportRoleMapping(mappingIndex);
        if (reportRoleMapping != null && reportRoleMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return reportRoleMapping;
    }


    @Override
    public ReportRoleMapping getReportRoleMapping(long mappingIndex) throws PortalException
    {
        ReportRoleMapping reportRoleMapping = super.getReportRoleMapping(mappingIndex);
        if (reportRoleMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("ReportRoleMapping does not exist for current company");
        }
        return reportRoleMapping;
    }


    @Override
    public List<ReportRoleMapping> getReportRoleMappings(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getReportRoleMappingsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public ReportRoleMapping updateReportRoleMapping(ReportRoleMapping reportRoleMapping)
    {
        if (reportRoleMapping.getCompanyId() == 0)
        {
            reportRoleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateReportRoleMapping(reportRoleMapping);
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ReportRoleMapping)
        {
            ReportRoleMapping reportRoleMapping = (ReportRoleMapping) persistedModel;
            if (reportRoleMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("ReportRoleMapping does not exist for current company");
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


    // Additional Methods
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}