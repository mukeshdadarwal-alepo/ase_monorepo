package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.NotificationLog;
import com.alepo.se.notification.service.NotificationLogLocalService;
import com.alepo.se.notification.service.NotificationLogLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class NotificationLogServiceWrapper extends NotificationLogLocalServiceWrapper
{

    public NotificationLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(NotificationLogLocalService notificationLogLocalService)
    {
        setWrappedService(notificationLogLocalService);
    }


    // Dynamic query methods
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


    // Base CRUD operations with company ID handling
    @Override
    public NotificationLog addNotificationLog(NotificationLog notificationLog)
    {
        notificationLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addNotificationLog(notificationLog);
    }


    @Override
    public NotificationLog createNotificationLog(long notificationLogId)
    {
        NotificationLog notificationLog = super.createNotificationLog(notificationLogId);
        notificationLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return notificationLog;
    }


    @Override
    public NotificationLog fetchNotificationLog(long notificationLogId)
    {
        NotificationLog notificationLog = super.fetchNotificationLog(notificationLogId);
        if (notificationLog != null && notificationLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return notificationLog;
    }


    @Override
    public NotificationLog getNotificationLog(long notificationLogId) throws PortalException
    {
        NotificationLog notificationLog = super.getNotificationLog(notificationLogId);
        if (notificationLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("NotificationLog does not exist for current company");
        }
        return notificationLog;
    }


    @Override
    public NotificationLog updateNotificationLog(NotificationLog notificationLog)
    {
        if (notificationLog.getCompanyId() == 0)
        {
            notificationLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateNotificationLog(notificationLog);
    }


    @Override
    public List<NotificationLog> getNotificationLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getNotificationLogsCount()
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
        if (persistedModel instanceof NotificationLog)
        {
            NotificationLog notificationLog = (NotificationLog) persistedModel;
            if (notificationLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("NotificationLog does not exist for current company");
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