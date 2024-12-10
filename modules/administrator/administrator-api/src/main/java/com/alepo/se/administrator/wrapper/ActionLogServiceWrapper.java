package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.ActionLogLocalService;
import com.alepo.se.administrator.service.ActionLogLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class ActionLogServiceWrapper extends ActionLogLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ActionLogServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ActionLog entity does not belong to the current company";


    public ActionLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ActionLogLocalService actionLogLocalService)
    {
        setWrappedService(actionLogLocalService);
    }


    // Custom Implementation Methods
    @Override
    public ActionLog addActionLog(String screenName, int operation, Object obj) throws Exception
    {
        ActionLog actionLog = super.addActionLog(screenName, operation, obj);
        if (actionLog != null)
        {
            actionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return actionLog;
    }


    @Override
    public List<ActionLog> getActionLogByTableNameRecordId(String tableName, String recordId) throws SystemException
    {
        DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("tableName").eq(tableName))
                .add(PropertyFactoryUtil.forName("recordId").eq(recordId)).addOrder(OrderFactoryUtil.desc("actionTime"));
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(query));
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
    public ActionLog addActionLog(ActionLog actionLog)
    {
        actionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addActionLog(actionLog);
    }


    @Override
    public ActionLog createActionLog(long actionLogIndex)
    {
        ActionLog actionLog = super.createActionLog(actionLogIndex);
        actionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return actionLog;
    }


    @Override
    public ActionLog deleteActionLog(long actionLogIndex) throws PortalException
    {
        ActionLog actionLog = fetchActionLog(actionLogIndex);
        if (actionLog == null)
        {
            throw new PortalException("ActionLog not found with ID: " + actionLogIndex);
        }
        if (actionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteActionLog(actionLogIndex);
    }


    @Override
    public ActionLog deleteActionLog(ActionLog actionLog)
    {
        if (actionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteActionLog(actionLog);
    }


    @Override
    public ActionLog fetchActionLog(long actionLogIndex)
    {
        ActionLog actionLog = super.fetchActionLog(actionLogIndex);
        if (actionLog != null && actionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ActionLog belonging to different company");
            return null;
        }
        return actionLog;
    }


    @Override
    public ActionLog getActionLog(long actionLogIndex) throws PortalException
    {
        ActionLog actionLog = super.getActionLog(actionLogIndex);
        if (actionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return actionLog;
    }


    @Override
    public ActionLog updateActionLog(ActionLog actionLog)
    {
        if (actionLog.getCompanyId() == 0)
        {
            actionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (actionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateActionLog(actionLog);
    }


    // List and Count methods
    @Override
    public List<ActionLog> getActionLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getActionLogsCount()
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
        if (persistedModel instanceof ActionLog)
        {
            ActionLog actionLog = (ActionLog) persistedModel;
            if (actionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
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