package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.NotificationObj;
import com.alepo.se.notification.service.NotificationObjLocalService;
import com.alepo.se.notification.service.NotificationObjLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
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
public class NotificationObjServiceWrapper extends NotificationObjLocalServiceWrapper
{

    public NotificationObjServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(NotificationObjLocalService notificationObjLocalService)
    {
        setWrappedService(notificationObjLocalService);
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
    public NotificationObj addNotificationObj(NotificationObj notificationObj) throws SystemException
    {
        notificationObj.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addNotificationObj(notificationObj);
    }


    @Override
    public NotificationObj createNotificationObj(long notificationId)
    {
        NotificationObj notificationObj = super.createNotificationObj(notificationId);
        notificationObj.setCompanyId(CompanyThreadLocal.getCompanyId());
        return notificationObj;
    }


    @Override
    public NotificationObj fetchNotificationObj(long notificationId)
    {
        NotificationObj notificationObj = super.fetchNotificationObj(notificationId);
        if (notificationObj != null && notificationObj.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return notificationObj;
    }


    @Override
    public NotificationObj getNotificationObj(long notificationId) throws PortalException
    {
        NotificationObj notificationObj = super.getNotificationObj(notificationId);
        if (notificationObj.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("NotificationObj does not exist for current company");
        }
        return notificationObj;
    }


    @Override
    public NotificationObj updateNotificationObj(NotificationObj notificationObj)
    {
        if (notificationObj.getCompanyId() == 0)
        {
            notificationObj.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateNotificationObj(notificationObj);
    }


    // List and Count Methods
    @Override
    public List<NotificationObj> getNotificationObjs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getNotificationObjsCount()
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
        if (persistedModel instanceof NotificationObj)
        {
            NotificationObj notificationObj = (NotificationObj) persistedModel;
            if (notificationObj.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("NotificationObj does not exist for current company");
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