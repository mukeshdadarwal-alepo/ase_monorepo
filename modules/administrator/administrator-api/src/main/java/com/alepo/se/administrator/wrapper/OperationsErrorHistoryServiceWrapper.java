package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.OperationsErrorHistory;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.OperationsErrorHistoryLocalService;
import com.alepo.se.administrator.service.OperationsErrorHistoryLocalServiceWrapper;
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
public class OperationsErrorHistoryServiceWrapper extends OperationsErrorHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(OperationsErrorHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "OperationsErrorHistory entity does not belong to the current company";


    public OperationsErrorHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(OperationsErrorHistoryLocalService operationsErrorHistoryLocalService)
    {
        setWrappedService(operationsErrorHistoryLocalService);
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
    public OperationsErrorHistory addOperationsErrorHistory(OperationsErrorHistory operationsErrorHistory)
    {
        if (GetterUtil.getLong(operationsErrorHistory.getCompanyId(), 0) == 0)
        {
            operationsErrorHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.addOperationsErrorHistory(operationsErrorHistory);
    }


    @Override
    public OperationsErrorHistory createOperationsErrorHistory(long eventLogIndex)
    {
        OperationsErrorHistory operationsErrorHistory = super.createOperationsErrorHistory(eventLogIndex);
        operationsErrorHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return operationsErrorHistory;
    }


    @Override
    public OperationsErrorHistory deleteOperationsErrorHistory(long eventLogIndex) throws PortalException
    {
        OperationsErrorHistory operationsErrorHistory = fetchOperationsErrorHistory(eventLogIndex);
        if (operationsErrorHistory == null)
        {
            throw new PortalException("OperationsErrorHistory not found with ID: " + eventLogIndex);
        }
        if (operationsErrorHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationsErrorHistory(eventLogIndex);
    }


    @Override
    public OperationsErrorHistory deleteOperationsErrorHistory(OperationsErrorHistory operationsErrorHistory)
    {
        if (operationsErrorHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteOperationsErrorHistory(operationsErrorHistory);
    }


    @Override
    public OperationsErrorHistory fetchOperationsErrorHistory(long eventLogIndex)
    {
        OperationsErrorHistory operationsErrorHistory = super.fetchOperationsErrorHistory(eventLogIndex);
        if (operationsErrorHistory != null && operationsErrorHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch OperationsErrorHistory belonging to different company");
            return null;
        }
        return operationsErrorHistory;
    }


    @Override
    public OperationsErrorHistory getOperationsErrorHistory(long eventLogIndex) throws PortalException
    {
        OperationsErrorHistory operationsErrorHistory = super.getOperationsErrorHistory(eventLogIndex);
        if (operationsErrorHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return operationsErrorHistory;
    }


    @Override
    public OperationsErrorHistory updateOperationsErrorHistory(OperationsErrorHistory operationsErrorHistory)
    {
        if (operationsErrorHistory.getCompanyId() == 0)
        {
            operationsErrorHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (operationsErrorHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateOperationsErrorHistory(operationsErrorHistory);
    }


    // List and Count methods
    @Override
    public List<OperationsErrorHistory> getOperationsErrorHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getOperationsErrorHistoriesCount()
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
        if (persistedModel instanceof OperationsErrorHistory)
        {
            OperationsErrorHistory operationsErrorHistory = (OperationsErrorHistory) persistedModel;
            if (operationsErrorHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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