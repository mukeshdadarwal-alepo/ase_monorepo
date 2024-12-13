package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.RefillHistoryLog;
import com.alepo.se.crm.subscriber.service.RefillHistoryLogLocalService;
import com.alepo.se.crm.subscriber.service.RefillHistoryLogLocalServiceWrapper;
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
public class RefillHistoryLogServiceWrapper extends RefillHistoryLogLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(RefillHistoryLogServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "RefillHistoryLog entity does not belong to the current company";


    public RefillHistoryLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RefillHistoryLogLocalService refillHistoryLogLocalService)
    {
        setWrappedService(refillHistoryLogLocalService);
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
    public RefillHistoryLog addRefillHistoryLog(RefillHistoryLog refillHistoryLog) throws SystemException
    {
        refillHistoryLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRefillHistoryLog(refillHistoryLog);
    }


    @Override
    public RefillHistoryLog createRefillHistoryLog(long refillhistoryindex)
    {
        RefillHistoryLog refillHistoryLog = super.createRefillHistoryLog(refillhistoryindex);
        refillHistoryLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return refillHistoryLog;
    }


    @Override
    public RefillHistoryLog deleteRefillHistoryLog(long refillhistoryindex) throws PortalException
    {
        RefillHistoryLog refillHistoryLog = fetchRefillHistoryLog(refillhistoryindex);
        if (refillHistoryLog == null)
        {
            throw new PortalException("RefillHistoryLog with ID " + refillhistoryindex + " does not exist");
        }
        if (refillHistoryLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteRefillHistoryLog(refillhistoryindex);
    }


    @Override
    public RefillHistoryLog deleteRefillHistoryLog(RefillHistoryLog refillHistoryLog) throws SystemException
    {
        if (refillHistoryLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteRefillHistoryLog(refillHistoryLog);
    }


    @Override
    public RefillHistoryLog fetchRefillHistoryLog(long refillhistoryindex)
    {
        RefillHistoryLog refillHistoryLog = super.fetchRefillHistoryLog(refillhistoryindex);
        if (refillHistoryLog != null && refillHistoryLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch RefillHistoryLog belonging to different company");
            return null;
        }
        return refillHistoryLog;
    }


    @Override
    public RefillHistoryLog getRefillHistoryLog(long refillhistoryindex) throws PortalException
    {
        RefillHistoryLog refillHistoryLog = super.getRefillHistoryLog(refillhistoryindex);
        if (refillHistoryLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return refillHistoryLog;
    }


    @Override
    public RefillHistoryLog updateRefillHistoryLog(RefillHistoryLog refillHistoryLog)
    {
        if (refillHistoryLog.getCompanyId() == 0)
        {
            refillHistoryLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (refillHistoryLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateRefillHistoryLog(refillHistoryLog);
    }


    // List and Count Methods
    @Override
    public List<RefillHistoryLog> getRefillHistoryLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRefillHistoryLogsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query Methods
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
        if (persistedModel instanceof RefillHistoryLog)
        {
            RefillHistoryLog refillHistoryLog = (RefillHistoryLog) persistedModel;
            if (refillHistoryLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof RefillHistoryLog)
        {
            ((RefillHistoryLog) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}