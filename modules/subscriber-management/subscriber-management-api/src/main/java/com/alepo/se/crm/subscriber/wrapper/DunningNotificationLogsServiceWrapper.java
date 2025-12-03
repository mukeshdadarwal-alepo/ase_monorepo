package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.DunningNotificationLogs;
import com.alepo.se.crm.subscriber.service.DunningNotificationLogsLocalService;
import com.alepo.se.crm.subscriber.service.DunningNotificationLogsLocalServiceWrapper;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class DunningNotificationLogsServiceWrapper extends DunningNotificationLogsLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "DunningNotificationLogs entity does not belong to the current company";


    public DunningNotificationLogsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(DunningNotificationLogsLocalService dunningNotificationLogsLocalService)
    {
        setWrappedService(dunningNotificationLogsLocalService);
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
    public DunningNotificationLogs addDunningNotificationLogs(DunningNotificationLogs dunningNotificationLogs) throws SystemException
    {
        dunningNotificationLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addDunningNotificationLogs(dunningNotificationLogs);
    }


    @Override
    public DunningNotificationLogs createDunningNotificationLogs(long notificationLogIndex)
    {
        DunningNotificationLogs logs = super.createDunningNotificationLogs(notificationLogIndex);
        logs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return logs;
    }


    @Override
    public DunningNotificationLogs fetchDunningNotificationLogs(long notificationLogIndex)
    {
        DunningNotificationLogs logs = super.fetchDunningNotificationLogs(notificationLogIndex);
        if (logs != null && logs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return logs;
    }


    @Override
    public DunningNotificationLogs getDunningNotificationLogs(long notificationLogIndex) throws PortalException
    {
        DunningNotificationLogs logs = super.getDunningNotificationLogs(notificationLogIndex);
        if (logs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return logs;
    }


    @Override
    public DunningNotificationLogs updateDunningNotificationLogs(DunningNotificationLogs dunningNotificationLogs)
    {
        if (dunningNotificationLogs.getCompanyId() == 0)
        {
            dunningNotificationLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (dunningNotificationLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateDunningNotificationLogs(dunningNotificationLogs);
    }


    @Override
    public DunningNotificationLogs deleteDunningNotificationLogs(long notificationLogIndex) throws PortalException
    {
        DunningNotificationLogs logs = getDunningNotificationLogs(notificationLogIndex);
        if (logs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDunningNotificationLogs(notificationLogIndex);
    }


    @Override
    public DunningNotificationLogs deleteDunningNotificationLogs(DunningNotificationLogs dunningNotificationLogs)
    {
        if (dunningNotificationLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDunningNotificationLogs(dunningNotificationLogs);
    }


    // List and Count Methods
    @Override
    public List<DunningNotificationLogs> getDunningNotificationLogses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getDunningNotificationLogsesCount()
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


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof DunningNotificationLogs)
        {
            DunningNotificationLogs logs = (DunningNotificationLogs) persistedModel;
            if (logs.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof DunningNotificationLogs)
        {
            ((DunningNotificationLogs) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }
}