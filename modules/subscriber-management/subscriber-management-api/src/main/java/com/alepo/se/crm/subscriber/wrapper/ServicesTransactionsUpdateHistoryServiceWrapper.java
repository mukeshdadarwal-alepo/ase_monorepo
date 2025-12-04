package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalService;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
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
public class ServicesTransactionsUpdateHistoryServiceWrapper extends ServicesTransactionsUpdateHistoryLocalServiceWrapper
{

    public ServicesTransactionsUpdateHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServicesTransactionsUpdateHistoryLocalService service)
    {
        setWrappedService(service);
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
    public ServicesTransactionsUpdateHistory addServicesTransactionsUpdateHistory(ServicesTransactionsUpdateHistory history) throws SystemException
    {
        history.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServicesTransactionsUpdateHistory(history);
    }


    @Override
    public ServicesTransactionsUpdateHistory createServicesTransactionsUpdateHistory(long historyIndex)
    {
        ServicesTransactionsUpdateHistory history = super.createServicesTransactionsUpdateHistory(historyIndex);
        history.setCompanyId(CompanyThreadLocal.getCompanyId());
        return history;
    }


    @Override
    public ServicesTransactionsUpdateHistory updateServicesTransactionsUpdateHistory(ServicesTransactionsUpdateHistory history)
    {
        if (history.getCompanyId() == 0)
        {
            history.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateServicesTransactionsUpdateHistory(history);
    }


    @Override
    public ServicesTransactionsUpdateHistory fetchServicesTransactionsUpdateHistory(long historyIndex)
    {
        ServicesTransactionsUpdateHistory history = super.fetchServicesTransactionsUpdateHistory(historyIndex);
        if (history != null && history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return history;
    }


    @Override
    public ServicesTransactionsUpdateHistory getServicesTransactionsUpdateHistory(long historyIndex) throws PortalException
    {
        ServicesTransactionsUpdateHistory history = super.getServicesTransactionsUpdateHistory(historyIndex);
        if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("ServicesTransactionsUpdateHistory does not exist for current company");
        }
        return history;
    }


    // List and Count methods
    @Override
    public List<ServicesTransactionsUpdateHistory> getServicesTransactionsUpdateHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServicesTransactionsUpdateHistoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Custom method from LocalServiceImpl
    @Override
    public ServicesTransactionsUpdateHistory getTransactionHistoryFromDB(ServicesTransactionsUpdateHistory history) throws SystemException
    {
        DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
        query.add(RestrictionsFactoryUtil.eq("serviceTransactionIndex", history.getServiceTransactionIndex()));
        query.addOrder(OrderFactoryUtil.desc("historyIndex"));
        List<ServicesTransactionsUpdateHistory> results = dynamicQuery(query, 0, 1);
        return results.get(0);
    }


    @Override
    public ServicesTransactions createServicesTransactionsUpdateHistory(ServicesTransactions transaction)
    {
        transaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.createServicesTransactionsUpdateHistory(transaction);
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
        if (persistedModel instanceof ServicesTransactionsUpdateHistory)
        {
            ServicesTransactionsUpdateHistory history = (ServicesTransactionsUpdateHistory) persistedModel;
            if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("ServicesTransactionsUpdateHistory does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServicesTransactionsUpdateHistory)
        {
            ((ServicesTransactionsUpdateHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}