package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.OperationsHistoryLocalService;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceWrapper;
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
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class OperationsHistoryServiceWrapper extends OperationsHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(OperationsHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "OperationsHistory entity does not belong to the current company";


    public OperationsHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(OperationsHistoryLocalService operationsHistoryLocalService)
    {
        setWrappedService(operationsHistoryLocalService);
    }


    // Custom Implementation Methods
    @Override
    public OperationsHistory addOperationsHistory(long remoteIp, String operationComment, String source, String operatorId, long userIndex,
            String updateSummary, long operationsEventIndex) throws SystemException
    {
        OperationsHistory operationsHistory = super.addOperationsHistory(remoteIp, operationComment, source, operatorId, userIndex, updateSummary,
                operationsEventIndex);
        operationsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationsHistory;
    }


    @Override
    public OperationsHistory getByUserAndEventIndex(long userIndex, long operationsEventIndex)
    {
        // No need to modify as the underlying implementation already uses
        // CompanyThreadLocal
        return super.getByUserAndEventIndex(userIndex, operationsEventIndex);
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
    public OperationsHistory addOperationsHistory(OperationsHistory operationsHistory)
    {
        if (GetterUtil.getLong(operationsHistory.getCompanyId(), 0) == 0)
        {
            operationsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.addOperationsHistory(operationsHistory);
    }


    @Override
    public OperationsHistory createOperationsHistory(long eventLogIndex)
    {
        OperationsHistory operationsHistory = super.createOperationsHistory(eventLogIndex);
        operationsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationsHistory;
    }


    @Override
    public OperationsHistory deleteOperationsHistory(long eventLogIndex) throws PortalException
    {
        OperationsHistory operationsHistory = fetchOperationsHistory(eventLogIndex);
        if (operationsHistory == null)
        {
            throw new PortalException("OperationsHistory not found with ID: " + eventLogIndex);
        }
        if (operationsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationsHistory(eventLogIndex);
    }


    @Override
    public OperationsHistory deleteOperationsHistory(OperationsHistory operationsHistory)
    {
        if (operationsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationsHistory(operationsHistory);
    }


    @Override
    public OperationsHistory fetchOperationsHistory(long eventLogIndex)
    {
        OperationsHistory operationsHistory = super.fetchOperationsHistory(eventLogIndex);
        if (operationsHistory != null && operationsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch OperationsHistory belonging to different company");
            return null;
        }
        return operationsHistory;
    }


    @Override
    public OperationsHistory getOperationsHistory(long eventLogIndex) throws PortalException
    {
        OperationsHistory operationsHistory = super.getOperationsHistory(eventLogIndex);
        if (operationsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return operationsHistory;
    }


    @Override
    public OperationsHistory updateOperationsHistory(OperationsHistory operationsHistory)
    {
        if (operationsHistory.getCompanyId() == 0)
        {
            operationsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (operationsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateOperationsHistory(operationsHistory);
    }


    // List and Count methods
    @Override
    public List<OperationsHistory> getOperationsHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getOperationsHistoriesCount()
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
        if (persistedModel instanceof OperationsHistory)
        {
            OperationsHistory operationsHistory = (OperationsHistory) persistedModel;
            if (operationsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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