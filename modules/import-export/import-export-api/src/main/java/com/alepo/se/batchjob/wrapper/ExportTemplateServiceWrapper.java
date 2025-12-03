package com.alepo.se.batchjob.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.batchjob.model.ExportTemplate;
import com.alepo.se.batchjob.service.ExportTemplateLocalService;
import com.alepo.se.batchjob.service.ExportTemplateLocalServiceWrapper;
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
public class ExportTemplateServiceWrapper extends ExportTemplateLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ExportTemplateServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ExportTemplate entity does not belong to the current company";


    public ExportTemplateServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ExportTemplateLocalService exportTemplateLocalService)
    {
        setWrappedService(exportTemplateLocalService);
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


    // CRUD Operations
    @Override
    public ExportTemplate addExportTemplate(ExportTemplate exportTemplate) throws SystemException
    {
        exportTemplate.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addExportTemplate(exportTemplate);
    }


    @Override
    public ExportTemplate createExportTemplate(long templateIndex)
    {
        ExportTemplate exportTemplate = super.createExportTemplate(templateIndex);
        exportTemplate.setCompanyId(CompanyThreadLocal.getCompanyId());
        return exportTemplate;
    }


    @Override
    public ExportTemplate deleteExportTemplate(long templateIndex) throws PortalException
    {
        ExportTemplate exportTemplate = fetchExportTemplate(templateIndex);
        if (exportTemplate == null)
        {
            throw new PortalException("ExportTemplate with index " + templateIndex + " does not exist");
        }
        if (exportTemplate.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteExportTemplate(templateIndex);
    }


    @Override
    public ExportTemplate deleteExportTemplate(ExportTemplate exportTemplate) throws SystemException
    {
        if (exportTemplate.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteExportTemplate(exportTemplate);
    }


    @Override
    public ExportTemplate fetchExportTemplate(long templateIndex)
    {
        ExportTemplate exportTemplate = super.fetchExportTemplate(templateIndex);
        if (exportTemplate != null && exportTemplate.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ExportTemplate belonging to different company");
            return null;
        }
        return exportTemplate;
    }


    @Override
    public ExportTemplate getExportTemplate(long templateIndex) throws PortalException
    {
        ExportTemplate exportTemplate = super.getExportTemplate(templateIndex);
        if (exportTemplate.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return exportTemplate;
    }


    @Override
    public ExportTemplate updateExportTemplate(ExportTemplate exportTemplate)
    {
        if (exportTemplate.getCompanyId() == 0)
        {
            exportTemplate.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (exportTemplate.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateExportTemplate(exportTemplate);
    }


    // List and Count methods
    @Override
    public List<ExportTemplate> getExportTemplates(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getExportTemplatesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // ActionableDynamicQuery methods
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


    // Persisted Model methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ExportTemplate)
        {
            ((ExportTemplate) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ExportTemplate)
        {
            ExportTemplate exportTemplate = (ExportTemplate) persistedModel;
            if (exportTemplate.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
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