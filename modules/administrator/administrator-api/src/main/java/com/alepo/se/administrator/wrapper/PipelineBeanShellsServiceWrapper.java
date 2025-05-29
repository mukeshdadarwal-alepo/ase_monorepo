package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.PipelineBeanShells;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.PipelineBeanShellsLocalService;
import com.alepo.se.administrator.service.PipelineBeanShellsLocalServiceWrapper;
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
public class PipelineBeanShellsServiceWrapper extends PipelineBeanShellsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PipelineBeanShellsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PipelineBeanShells entity does not belong to the current company";


    public PipelineBeanShellsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PipelineBeanShellsLocalService pipelineBeanShellsLocalService)
    {
        setWrappedService(pipelineBeanShellsLocalService);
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
    public PipelineBeanShells addPipelineBeanShells(PipelineBeanShells pipelineBeanShells) throws SystemException
    {
        pipelineBeanShells.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPipelineBeanShells(pipelineBeanShells);
    }


    @Override
    public PipelineBeanShells createPipelineBeanShells(long processorIndex)
    {
        PipelineBeanShells pipelineBeanShells = super.createPipelineBeanShells(processorIndex);
        pipelineBeanShells.setCompanyId(CompanyThreadLocal.getCompanyId());
        return pipelineBeanShells;
    }


    @Override
    public PipelineBeanShells deletePipelineBeanShells(long processorIndex) throws PortalException
    {
        PipelineBeanShells pipelineBeanShells = fetchPipelineBeanShells(processorIndex);
        if (pipelineBeanShells == null)
        {
            throw new PortalException("PipelineBeanShells not found with ID: " + processorIndex);
        }
        if (pipelineBeanShells.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePipelineBeanShells(processorIndex);
    }


    @Override
    public PipelineBeanShells deletePipelineBeanShells(PipelineBeanShells pipelineBeanShells)
    {
        if (pipelineBeanShells.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePipelineBeanShells(pipelineBeanShells);
    }


    @Override
    public PipelineBeanShells fetchPipelineBeanShells(long processorIndex)
    {
        PipelineBeanShells pipelineBeanShells = super.fetchPipelineBeanShells(processorIndex);
        if (pipelineBeanShells != null && pipelineBeanShells.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch PipelineBeanShells belonging to different company");
            return null;
        }
        return pipelineBeanShells;
    }


    @Override
    public PipelineBeanShells getPipelineBeanShells(long processorIndex) throws PortalException
    {
        PipelineBeanShells pipelineBeanShells = super.getPipelineBeanShells(processorIndex);
        if (pipelineBeanShells.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return pipelineBeanShells;
    }


    @Override
    public PipelineBeanShells updatePipelineBeanShells(PipelineBeanShells pipelineBeanShells)
    {
        if (pipelineBeanShells.getCompanyId() == 0)
        {
            pipelineBeanShells.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (pipelineBeanShells.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePipelineBeanShells(pipelineBeanShells);
    }


    // List and Count methods
    @Override
    public List<PipelineBeanShells> getPipelineBeanShellses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPipelineBeanShellsesCount()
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
        if (persistedModel instanceof PipelineBeanShells)
        {
            PipelineBeanShells pipelineBeanShells = (PipelineBeanShells) persistedModel;
            if (pipelineBeanShells.getCompanyId() != CompanyThreadLocal.getCompanyId())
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