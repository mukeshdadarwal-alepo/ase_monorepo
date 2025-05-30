package com.alepo.se.batchjob.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.batchjob.model.BatchImportFiles;
import com.alepo.se.batchjob.service.BatchImportFilesLocalService;
import com.alepo.se.batchjob.service.BatchImportFilesLocalServiceWrapper;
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
public class BatchImportFilesServiceWrapper extends BatchImportFilesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BatchImportFilesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "BatchImportFiles does not belong to the current company";


    public BatchImportFilesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BatchImportFilesLocalService batchImportFilesLocalService)
    {
        setWrappedService(batchImportFilesLocalService);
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
    public BatchImportFiles addBatchImportFiles(BatchImportFiles batchImportFiles) throws SystemException
    {
        batchImportFiles.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBatchImportFiles(batchImportFiles);
    }


    @Override
    @Transactional(enabled = false)
    public BatchImportFiles createBatchImportFiles(long batchImportLogIndex)
    {
        BatchImportFiles batchImportFiles = super.createBatchImportFiles(batchImportLogIndex);
        batchImportFiles.setCompanyId(CompanyThreadLocal.getCompanyId());
        return batchImportFiles;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public BatchImportFiles deleteBatchImportFiles(long batchImportLogIndex) throws PortalException
    {
        BatchImportFiles batchImportFiles = fetchBatchImportFiles(batchImportLogIndex);
        if (batchImportFiles == null)
        {
            throw new PortalException("BatchImportFiles with ID " + batchImportLogIndex + " does not exist");
        }
        if (batchImportFiles.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBatchImportFiles(batchImportLogIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public BatchImportFiles deleteBatchImportFiles(BatchImportFiles batchImportFiles) throws SystemException
    {
        if (batchImportFiles.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBatchImportFiles(batchImportFiles);
    }


    @Override
    public BatchImportFiles fetchBatchImportFiles(long batchImportLogIndex)
    {
        BatchImportFiles batchImportFiles = super.fetchBatchImportFiles(batchImportLogIndex);
        if (batchImportFiles != null && batchImportFiles.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch BatchImportFiles belonging to different company");
            return null;
        }
        return batchImportFiles;
    }


    @Override
    public BatchImportFiles getBatchImportFiles(long batchImportLogIndex) throws PortalException
    {
        BatchImportFiles batchImportFiles = super.getBatchImportFiles(batchImportLogIndex);
        if (batchImportFiles.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return batchImportFiles;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public BatchImportFiles updateBatchImportFiles(BatchImportFiles batchImportFiles)
    {
        if (batchImportFiles.getCompanyId() == 0)
        {
            batchImportFiles.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (batchImportFiles.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBatchImportFiles(batchImportFiles);
    }


    // List and Count Methods
    @Override
    public List<BatchImportFiles> getBatchImportFileses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBatchImportFilesesCount()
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
        if (persistedModel instanceof BatchImportFiles)
        {
            BatchImportFiles batchImportFiles = (BatchImportFiles) persistedModel;
            if (batchImportFiles.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof BatchImportFiles)
        {
            ((BatchImportFiles) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}