package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.PipelineProcessors;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.PipelineProcessorsLocalService;
import com.alepo.se.administrator.service.PipelineProcessorsLocalServiceWrapper;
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
public class PipelineProcessorsServiceWrapper extends PipelineProcessorsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PipelineProcessorsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PipelineProcessors entity does not belong to the current company";


    public PipelineProcessorsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PipelineProcessorsLocalService pipelineProcessorsLocalService)
    {
        setWrappedService(pipelineProcessorsLocalService);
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
    public PipelineProcessors addPipelineProcessors(PipelineProcessors pipelineProcessors) throws SystemException
    {
        pipelineProcessors.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPipelineProcessors(pipelineProcessors);
    }


    @Override
    public PipelineProcessors createPipelineProcessors(long processorIndex)
    {
        PipelineProcessors pipelineProcessors = super.createPipelineProcessors(processorIndex);
        pipelineProcessors.setCompanyId(CompanyThreadLocal.getCompanyId());
        return pipelineProcessors;
    }


    @Override
    public PipelineProcessors deletePipelineProcessors(long processorIndex) throws PortalException
    {
        PipelineProcessors pipelineProcessors = fetchPipelineProcessors(processorIndex);
        if (pipelineProcessors == null)
        {
            throw new PortalException("PipelineProcessors not found with ID: " + processorIndex);
        }
        if (pipelineProcessors.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePipelineProcessors(processorIndex);
    }


    @Override
    public PipelineProcessors deletePipelineProcessors(PipelineProcessors pipelineProcessors)
    {
        if (pipelineProcessors.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePipelineProcessors(pipelineProcessors);
    }


    @Override
    public PipelineProcessors fetchPipelineProcessors(long processorIndex)
    {
        PipelineProcessors pipelineProcessors = super.fetchPipelineProcessors(processorIndex);
        if (pipelineProcessors != null && pipelineProcessors.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch PipelineProcessors belonging to different company");
            return null;
        }
        return pipelineProcessors;
    }


    @Override
    public PipelineProcessors getPipelineProcessors(long processorIndex) throws PortalException
    {
        PipelineProcessors pipelineProcessors = super.getPipelineProcessors(processorIndex);
        if (pipelineProcessors.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return pipelineProcessors;
    }


    @Override
    public PipelineProcessors updatePipelineProcessors(PipelineProcessors pipelineProcessors)
    {
        if (pipelineProcessors.getCompanyId() == 0)
        {
            pipelineProcessors.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (pipelineProcessors.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePipelineProcessors(pipelineProcessors);
    }


    // List and Count methods
    @Override
    public List<PipelineProcessors> getPipelineProcessorses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPipelineProcessorsesCount()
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PipelineProcessors)
        {
            PipelineProcessors pipelineProcessors = (PipelineProcessors) persistedModel;
            if (pipelineProcessors.getCompanyId() != CompanyThreadLocal.getCompanyId())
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