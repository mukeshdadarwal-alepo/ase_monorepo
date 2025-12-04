package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.TroubleTicketsHistory;
import com.alepo.se.crm.tt.service.TroubleTicketsHistoryLocalService;
import com.alepo.se.crm.tt.service.TroubleTicketsHistoryLocalServiceWrapper;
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
public class TroubleTicketsHistoryServiceWrapper extends TroubleTicketsHistoryLocalServiceWrapper
{

    public TroubleTicketsHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TroubleTicketsHistoryLocalService troubleTicketsHistoryLocalService)
    {
        setWrappedService(troubleTicketsHistoryLocalService);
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
    public TroubleTicketsHistory addTroubleTicketsHistory(TroubleTicketsHistory troubleTicketsHistory) throws SystemException
    {
        troubleTicketsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTroubleTicketsHistory(troubleTicketsHistory);
    }


    @Override
    public TroubleTicketsHistory createTroubleTicketsHistory(long troubleTicketIndex)
    {
        TroubleTicketsHistory troubleTicketsHistory = super.createTroubleTicketsHistory(troubleTicketIndex);
        troubleTicketsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return troubleTicketsHistory;
    }


    @Override
    public TroubleTicketsHistory fetchTroubleTicketsHistory(long troubleTicketIndex)
    {
        TroubleTicketsHistory troubleTicketsHistory = super.fetchTroubleTicketsHistory(troubleTicketIndex);
        if (troubleTicketsHistory != null && troubleTicketsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return troubleTicketsHistory;
    }


    @Override
    public TroubleTicketsHistory getTroubleTicketsHistory(long troubleTicketIndex) throws PortalException
    {
        TroubleTicketsHistory troubleTicketsHistory = super.getTroubleTicketsHistory(troubleTicketIndex);
        if (troubleTicketsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("TroubleTicketsHistory does not exist for current company");
        }
        return troubleTicketsHistory;
    }


    @Override
    public List<TroubleTicketsHistory> getTroubleTicketsHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTroubleTicketsHistoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public TroubleTicketsHistory updateTroubleTicketsHistory(TroubleTicketsHistory troubleTicketsHistory)
    {
        if (troubleTicketsHistory.getCompanyId() == 0)
        {
            troubleTicketsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateTroubleTicketsHistory(troubleTicketsHistory);
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TroubleTicketsHistory)
        {
            TroubleTicketsHistory troubleTicketsHistory = (TroubleTicketsHistory) persistedModel;
            if (troubleTicketsHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("TroubleTicketsHistory does not exist for current company");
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