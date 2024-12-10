package com.alepo.se.batchjob.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.service.BatchImportLogsLocalService;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceWrapper;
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
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class BatchImportLogsServiceWrapper extends BatchImportLogsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BatchImportLogsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "BatchImportLogs entity does not belong to the current company";


    public BatchImportLogsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BatchImportLogsLocalService batchImportLogsLocalService)
    {
        setWrappedService(batchImportLogsLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public BatchImportLogs addBatchImportLogs(BatchImportLogs batchImportLogs) throws SystemException
    {
        batchImportLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBatchImportLogs(batchImportLogs);
    }


    @Override
    @Transactional(enabled = false)
    public BatchImportLogs createBatchImportLogs(long batchImportLogIndex)
    {
        BatchImportLogs batchImportLogs = super.createBatchImportLogs(batchImportLogIndex);
        batchImportLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return batchImportLogs;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public BatchImportLogs deleteBatchImportLogs(long batchImportLogIndex) throws PortalException
    {
        BatchImportLogs batchImportLogs = fetchBatchImportLogs(batchImportLogIndex);
        if (batchImportLogs == null)
        {
            throw new PortalException("BatchImportLogs with index " + batchImportLogIndex + " does not exist");
        }
        if (batchImportLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBatchImportLogs(batchImportLogIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public BatchImportLogs deleteBatchImportLogs(BatchImportLogs batchImportLogs) throws SystemException
    {
        if (batchImportLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBatchImportLogs(batchImportLogs);
    }


    @Override
    public BatchImportLogs fetchBatchImportLogs(long batchImportLogIndex)
    {
        BatchImportLogs batchImportLogs = super.fetchBatchImportLogs(batchImportLogIndex);
        if (batchImportLogs != null && batchImportLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch BatchImportLogs belonging to different company");
            return null;
        }
        return batchImportLogs;
    }


    @Override
    public BatchImportLogs getBatchImportLogs(long batchImportLogIndex) throws PortalException
    {
        BatchImportLogs batchImportLogs = super.getBatchImportLogs(batchImportLogIndex);
        if (batchImportLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return batchImportLogs;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public BatchImportLogs updateBatchImportLogs(BatchImportLogs batchImportLogs)
    {
        if (batchImportLogs.getCompanyId() == 0)
        {
            batchImportLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (batchImportLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBatchImportLogs(batchImportLogs);
    }


    // List and Count methods
    @Override
    public List<BatchImportLogs> getBatchImportLogses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBatchImportLogsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BatchImportLogs)
        {
            BatchImportLogs batchImportLogs = (BatchImportLogs) persistedModel;
            if (batchImportLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BatchImportLogs)
        {
            ((BatchImportLogs) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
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
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}