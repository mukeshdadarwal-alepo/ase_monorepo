package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.ExternalTransactionLog;
import com.alepo.se.crm.provisioning.service.ExternalTransactionLogLocalService;
import com.alepo.se.crm.provisioning.service.ExternalTransactionLogLocalServiceWrapper;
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
public class ExternalTransactionLogServiceWrapper extends ExternalTransactionLogLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ExternalTransactionLogServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ExternalTransactionLog entity does not belong to the current company";


    public ExternalTransactionLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ExternalTransactionLogLocalService externalTransactionLogLocalService)
    {
        setWrappedService(externalTransactionLogLocalService);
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
    public ExternalTransactionLog addExternalTransactionLog(ExternalTransactionLog externalTransactionLog) throws SystemException
    {
        externalTransactionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addExternalTransactionLog(externalTransactionLog);
    }


    @Override
    public ExternalTransactionLog createExternalTransactionLog(int transactionLogIndex)
    {
        ExternalTransactionLog log = super.createExternalTransactionLog(transactionLogIndex);
        log.setCompanyId(CompanyThreadLocal.getCompanyId());
        return log;
    }


    @Override
    public ExternalTransactionLog deleteExternalTransactionLog(int transactionLogIndex) throws PortalException
    {
        ExternalTransactionLog log = fetchExternalTransactionLog(transactionLogIndex);
        if (log == null)
        {
            throw new PortalException("ExternalTransactionLog with index " + transactionLogIndex + " does not exist");
        }
        if (log.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteExternalTransactionLog(transactionLogIndex);
    }


    @Override
    public ExternalTransactionLog deleteExternalTransactionLog(ExternalTransactionLog externalTransactionLog) throws SystemException
    {
        if (externalTransactionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteExternalTransactionLog(externalTransactionLog);
    }


    @Override
    public ExternalTransactionLog fetchExternalTransactionLog(int transactionLogIndex)
    {
        ExternalTransactionLog log = super.fetchExternalTransactionLog(transactionLogIndex);
        if (log != null && log.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ExternalTransactionLog belonging to different company");
            return null;
        }
        return log;
    }


    @Override
    public ExternalTransactionLog getExternalTransactionLog(int transactionLogIndex) throws PortalException
    {
        ExternalTransactionLog log = super.getExternalTransactionLog(transactionLogIndex);
        if (log.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return log;
    }


    @Override
    public ExternalTransactionLog updateExternalTransactionLog(ExternalTransactionLog externalTransactionLog)
    {
        if (externalTransactionLog.getCompanyId() == 0)
        {
            externalTransactionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (externalTransactionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateExternalTransactionLog(externalTransactionLog);
    }


    // List and Count methods
    @Override
    public List<ExternalTransactionLog> getExternalTransactionLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getExternalTransactionLogsCount()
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
        if (persistedModel instanceof ExternalTransactionLog)
        {
            ExternalTransactionLog log = (ExternalTransactionLog) persistedModel;
            if (log.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ExternalTransactionLog)
        {
            ((ExternalTransactionLog) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}