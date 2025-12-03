package com.alepo.se.batchjob.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.batchjob.model.BatchImportedRecords;
import com.alepo.se.batchjob.service.BatchImportedRecordsLocalService;
import com.alepo.se.batchjob.service.BatchImportedRecordsLocalServiceWrapper;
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
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class BatchImportedRecordsServiceWrapper extends BatchImportedRecordsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BatchImportedRecordsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "BatchImportedRecords entity does not belong to the current company";


    public BatchImportedRecordsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BatchImportedRecordsLocalService batchImportedRecordsLocalService)
    {
        setWrappedService(batchImportedRecordsLocalService);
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
    public BatchImportedRecords addBatchImportedRecords(BatchImportedRecords batchImportedRecords) throws SystemException
    {
        batchImportedRecords.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBatchImportedRecords(batchImportedRecords);
    }


    @Override
    public BatchImportedRecords createBatchImportedRecords(long recordIndex)
    {
        BatchImportedRecords batchImportedRecords = super.createBatchImportedRecords(recordIndex);
        batchImportedRecords.setCompanyId(CompanyThreadLocal.getCompanyId());
        return batchImportedRecords;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public BatchImportedRecords deleteBatchImportedRecords(long recordIndex) throws PortalException
    {
        BatchImportedRecords batchImportedRecords = fetchBatchImportedRecords(recordIndex);
        if (batchImportedRecords == null)
        {
            throw new PortalException("BatchImportedRecords with recordIndex " + recordIndex + " does not exist");
        }
        if (batchImportedRecords.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBatchImportedRecords(recordIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public BatchImportedRecords deleteBatchImportedRecords(BatchImportedRecords batchImportedRecords) throws SystemException
    {
        if (batchImportedRecords.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBatchImportedRecords(batchImportedRecords);
    }


    @Override
    public BatchImportedRecords fetchBatchImportedRecords(long recordIndex)
    {
        BatchImportedRecords batchImportedRecords = super.fetchBatchImportedRecords(recordIndex);
        if (batchImportedRecords != null && batchImportedRecords.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch BatchImportedRecords belonging to different company");
            return null;
        }
        return batchImportedRecords;
    }


    @Override
    public BatchImportedRecords getBatchImportedRecords(long recordIndex) throws PortalException
    {
        BatchImportedRecords batchImportedRecords = super.getBatchImportedRecords(recordIndex);
        if (batchImportedRecords.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return batchImportedRecords;
    }


    @Override
    public List<BatchImportedRecords> getBatchImportedRecordses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBatchImportedRecordsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public BatchImportedRecords updateBatchImportedRecords(BatchImportedRecords batchImportedRecords)
    {
        if (batchImportedRecords.getCompanyId() == 0)
        {
            batchImportedRecords.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (batchImportedRecords.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBatchImportedRecords(batchImportedRecords);
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BatchImportedRecords)
        {
            BatchImportedRecords batchImportedRecords = (BatchImportedRecords) persistedModel;
            if (batchImportedRecords.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof BatchImportedRecords)
        {
            ((BatchImportedRecords) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    // Actionable Dynamic Query methods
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