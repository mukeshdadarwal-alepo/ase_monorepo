package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.service.EventTypeLocalService;
import com.alepo.se.notification.service.EventTypeLocalServiceWrapper;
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
public class EventTypeServiceWrapper extends EventTypeLocalServiceWrapper
{

    public EventTypeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(EventTypeLocalService eventTypeLocalService)
    {
        setWrappedService(eventTypeLocalService);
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
    public EventType addEventType(EventType eventType)
    {
        eventType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addEventType(eventType);
    }


    @Override
    public EventType createEventType(int eventtypeid)
    {
        EventType eventType = super.createEventType(eventtypeid);
        eventType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return eventType;
    }


    @Override
    public EventType fetchEventType(int eventtypeid)
    {
        EventType eventType = super.fetchEventType(eventtypeid);
        if (eventType != null && eventType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return eventType;
    }


    @Override
    public EventType getEventType(int eventtypeid) throws PortalException
    {
        EventType eventType = super.getEventType(eventtypeid);
        if (eventType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("EventType does not exist for current company");
        }
        return eventType;
    }


    @Override
    public EventType updateEventType(EventType eventType)
    {
        if (eventType.getCompanyId() == 0)
        {
            eventType.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateEventType(eventType);
    }


    // List Operations
    @Override
    public List<EventType> getEventTypes(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getEventTypesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query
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


    // PersistedModel Operations
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof EventType)
        {
            EventType eventType = (EventType) persistedModel;
            if (eventType.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("EventType does not exist for current company");
            }
        }
        return persistedModel;
    }


    // DSL Query
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}