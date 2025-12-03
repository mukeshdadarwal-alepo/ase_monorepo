package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TicketHierarchy;
import com.alepo.se.crm.tt.service.TicketHierarchyLocalService;
import com.alepo.se.crm.tt.service.TicketHierarchyLocalServiceWrapper;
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
public class TicketHierarchyServiceWrapper extends TicketHierarchyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TicketHierarchyServiceWrapper.class);


    public TicketHierarchyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TicketHierarchyLocalService ticketHierarchyLocalService)
    {
        setWrappedService(ticketHierarchyLocalService);
    }


    // Dynamic Query methods with company ID restrictions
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


    // Handle company ID in basic operations
    @Override
    public TicketHierarchy addTicketHierarchy(TicketHierarchy ticketHierarchy) throws SystemException
    {
        ticketHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTicketHierarchy(ticketHierarchy);
    }


    @Override
    public TicketHierarchy createTicketHierarchy(long ticketIndex)
    {
        TicketHierarchy ticketHierarchy = super.createTicketHierarchy(ticketIndex);
        ticketHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ticketHierarchy;
    }


    @Override
    public TicketHierarchy getTicketHierarchy(long ticketIndex) throws PortalException
    {
        TicketHierarchy ticketHierarchy = super.getTicketHierarchy(ticketIndex);
        if (ticketHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TicketHierarchy does not exist for current company");
        }
        return ticketHierarchy;
    }


    @Override
    public TicketHierarchy fetchTicketHierarchy(long ticketIndex)
    {
        TicketHierarchy ticketHierarchy = super.fetchTicketHierarchy(ticketIndex);
        if (ticketHierarchy != null && ticketHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return ticketHierarchy;
    }


    @Override
    public TicketHierarchy updateTicketHierarchy(TicketHierarchy ticketHierarchy)
    {
        if (ticketHierarchy.getCompanyId() == 0)
        {
            ticketHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTicketHierarchy(ticketHierarchy);
    }


    // Handle company ID in list operations
    @Override
    public List<TicketHierarchy> getTicketHierarchies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTicketHierarchiesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Handle company ID in actionable dynamic queries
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


    // Handle company ID in persisted model operations
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TicketHierarchy)
        {
            TicketHierarchy ticketHierarchy = (TicketHierarchy) persistedModel;
            if (ticketHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TicketHierarchy does not exist for current company");
            }
        }
        return persistedModel;
    }


    // DSL Query delegation
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}