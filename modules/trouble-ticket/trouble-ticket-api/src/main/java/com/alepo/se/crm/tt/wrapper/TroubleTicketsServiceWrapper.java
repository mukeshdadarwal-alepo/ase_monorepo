package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalService;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceWrapper;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class TroubleTicketsServiceWrapper extends TroubleTicketsLocalServiceWrapper
{

    public TroubleTicketsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TroubleTicketsLocalService troubleTicketsLocalService)
    {
        setWrappedService(troubleTicketsLocalService);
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


    // CRUD Operations with Company ID handling
    @Override
    public TroubleTickets addTroubleTickets(TroubleTickets troubleTickets) throws SystemException
    {
        troubleTickets.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTroubleTickets(troubleTickets);
    }


    @Override
    public TroubleTickets createTroubleTickets(long troubleTicketIndex)
    {
        TroubleTickets troubleTickets = super.createTroubleTickets(troubleTicketIndex);
        troubleTickets.setCompanyId(CompanyThreadLocal.getCompanyId());
        return troubleTickets;
    }


    @Override
    public TroubleTickets fetchTroubleTickets(long troubleTicketIndex)
    {
        TroubleTickets troubleTickets = super.fetchTroubleTickets(troubleTicketIndex);
        if (troubleTickets != null && troubleTickets.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return troubleTickets;
    }


    @Override
    public TroubleTickets getTroubleTickets(long troubleTicketIndex) throws PortalException
    {
        TroubleTickets troubleTickets = super.getTroubleTickets(troubleTicketIndex);
        if (troubleTickets.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TroubleTickets does not exist for current company");
        }
        return troubleTickets;
    }


    @Override
    public TroubleTickets updateTroubleTickets(TroubleTickets troubleTickets) throws SystemException
    {
        if (troubleTickets.getCompanyId() == 0)
        {
            troubleTickets.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTroubleTickets(troubleTickets);
    }


    @Override
    public List<TroubleTickets> getTroubleTicketses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTroubleTicketsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
        if (persistedModel instanceof TroubleTickets)
        {
            TroubleTickets troubleTickets = (TroubleTickets) persistedModel;
            if (troubleTickets.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TroubleTickets does not exist for current company");
            }
        }
        return persistedModel;
    }


    // Custom methods from LocalServiceImpl
    @Override
    public Integer getTroubleTicketCount(long subscriberIndex)
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
        return (int) dynamicQueryCount(query);
    }


    @Override
    public Integer getTroubleTicketCount(long subscriberIndex, int status)
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
        if (status != -1)
        {
            query.add(PropertyFactoryUtil.forName("status").eq(status));
        }
        return (int) dynamicQueryCount(query);
    }


    @Override
    public Integer getOpenTroubleTicketCountOfSubscriber(long subscriberIndex)
    {
        DynamicQuery query = dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("status").ne(99));
        return (int) dynamicQueryCount(query);
    }
}