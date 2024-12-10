package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.EventVariables;
import com.alepo.se.notification.service.EventVariablesLocalService;
import com.alepo.se.notification.service.EventVariablesLocalServiceWrapper;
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
public class EventVariablesServiceWrapper extends EventVariablesLocalServiceWrapper
{

    public EventVariablesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(EventVariablesLocalService eventVariablesLocalService)
    {
        setWrappedService(eventVariablesLocalService);
    }


    // Dynamic Query Methods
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
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    @Override
    public List<EventVariables> getEventVariableses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getEventVariablesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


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


    // CRUD Operations with Company ID handling
    @Override
    public EventVariables addEventVariables(EventVariables eventVariables)
    {
        eventVariables.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addEventVariables(eventVariables);
    }


    @Override
    public EventVariables createEventVariables(String variableName)
    {
        EventVariables eventVariables = super.createEventVariables(variableName);
        eventVariables.setCompanyId(CompanyThreadLocal.getCompanyId());
        return eventVariables;
    }


    @Override
    public EventVariables fetchEventVariables(String variableName)
    {
        EventVariables eventVariables = super.fetchEventVariables(variableName);
        if (eventVariables != null && eventVariables.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return eventVariables;
    }


    @Override
    public EventVariables getEventVariables(String variableName) throws PortalException
    {
        EventVariables eventVariables = super.getEventVariables(variableName);
        if (eventVariables.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("EventVariables does not exist for current company");
        }
        return eventVariables;
    }


    @Override
    public EventVariables updateEventVariables(EventVariables eventVariables)
    {
        if (eventVariables.getCompanyId() == 0)
        {
            eventVariables.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateEventVariables(eventVariables);
    }


    // PersistedModel methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return super.createPersistedModel(primaryKeyObj);
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof EventVariables)
        {
            EventVariables eventVariables = (EventVariables) persistedModel;
            if (eventVariables.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("EventVariables does not exist for current company");
            }
        }
        return persistedModel;
    }


    // Other methods
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}