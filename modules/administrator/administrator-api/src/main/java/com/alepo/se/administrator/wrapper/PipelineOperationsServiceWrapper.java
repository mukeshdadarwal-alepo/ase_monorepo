package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.PipelineOperationsLocalService;
import com.alepo.se.administrator.service.PipelineOperationsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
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
public class PipelineOperationsServiceWrapper extends PipelineOperationsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PipelineOperationsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PipelineOperations entity does not belong to the current company";


    public PipelineOperationsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PipelineOperationsLocalService pipelineOperationsLocalService)
    {
        setWrappedService(pipelineOperationsLocalService);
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


    // Custom Implementation Methods with Company ID handling
    @Override
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData)
            throws SystemException
    {
        pipelineOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.savePipelineOperations(pipelineOperations, addMode, processorData);
    }


    @Override
    public PipelineOperations savePipelineOperations(PipelineOperations pipelineOperations, boolean addMode, JSONObject processorData,
            boolean exportMode) throws SystemException
    {
        pipelineOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.savePipelineOperations(pipelineOperations, addMode, processorData, exportMode);
    }


    // CRUD Operations
    @Override
    public PipelineOperations addPipelineOperations(PipelineOperations pipelineOperations)
    {
        pipelineOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPipelineOperations(pipelineOperations);
    }


    @Override
    public PipelineOperations createPipelineOperations(long operationIndex)
    {
        PipelineOperations pipelineOperations = super.createPipelineOperations(operationIndex);
        pipelineOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return pipelineOperations;
    }


    @Override
    public PipelineOperations deletePipelineOperations(long operationIndex) throws PortalException, SystemException
    {
        PipelineOperations pipelineOperations = fetchPipelineOperations(operationIndex);
        if (pipelineOperations == null)
        {
            throw new PortalException("PipelineOperations not found with ID: " + operationIndex);
        }
        if (pipelineOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePipelineOperations(operationIndex);
    }


    @Override
    public PipelineOperations deletePipelineOperations(PipelineOperations pipelineOperations) throws SystemException
    {
        if (pipelineOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePipelineOperations(pipelineOperations);
    }


    @Override
    public PipelineOperations fetchPipelineOperations(long operationIndex)
    {
        PipelineOperations pipelineOperations = super.fetchPipelineOperations(operationIndex);
        if (pipelineOperations != null && pipelineOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch PipelineOperations belonging to different company");
            return null;
        }
        return pipelineOperations;
    }


    @Override
    public PipelineOperations getPipelineOperations(long operationIndex) throws PortalException
    {
        PipelineOperations pipelineOperations = super.getPipelineOperations(operationIndex);
        if (pipelineOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return pipelineOperations;
    }


    @Override
    public PipelineOperations updatePipelineOperations(PipelineOperations pipelineOperations)
    {
        if (pipelineOperations.getCompanyId() == 0)
        {
            pipelineOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (pipelineOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePipelineOperations(pipelineOperations);
    }


    // List and Count methods
    @Override
    public List<PipelineOperations> getPipelineOperationses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPipelineOperationsesCount()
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
        if (persistedModel instanceof PipelineOperations)
        {
            PipelineOperations pipelineOperations = (PipelineOperations) persistedModel;
            if (pipelineOperations.getCompanyId() != CompanyThreadLocal.getCompanyId())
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