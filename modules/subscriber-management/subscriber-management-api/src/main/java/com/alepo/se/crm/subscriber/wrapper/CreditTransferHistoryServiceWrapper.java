package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.CreditTransferHistory;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalService;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceWrapper;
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
public class CreditTransferHistoryServiceWrapper extends CreditTransferHistoryLocalServiceWrapper
{

    public CreditTransferHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CreditTransferHistoryLocalService creditTransferHistoryLocalService)
    {
        setWrappedService(creditTransferHistoryLocalService);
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
    public CreditTransferHistory addCreditTransferHistory(CreditTransferHistory creditTransferHistory) throws SystemException
    {
        creditTransferHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCreditTransferHistory(creditTransferHistory);
    }


    @Override
    public CreditTransferHistory createCreditTransferHistory(long historyIndex)
    {
        CreditTransferHistory creditTransferHistory = super.createCreditTransferHistory(historyIndex);
        creditTransferHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return creditTransferHistory;
    }


    @Override
    public CreditTransferHistory deleteCreditTransferHistory(long historyIndex) throws PortalException
    {
        CreditTransferHistory creditTransferHistory = fetchCreditTransferHistory(historyIndex);
        if (creditTransferHistory == null)
        {
            throw new PortalException("CreditTransferHistory with ID " + historyIndex + " does not exist");
        }
        if (creditTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CreditTransferHistory does not belong to the current company");
        }
        return super.deleteCreditTransferHistory(historyIndex);
    }


    @Override
    public CreditTransferHistory fetchCreditTransferHistory(long historyIndex)
    {
        CreditTransferHistory creditTransferHistory = super.fetchCreditTransferHistory(historyIndex);
        if (creditTransferHistory != null && creditTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return creditTransferHistory;
    }


    @Override
    public CreditTransferHistory getCreditTransferHistory(long historyIndex) throws PortalException
    {
        CreditTransferHistory creditTransferHistory = super.getCreditTransferHistory(historyIndex);
        if (creditTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CreditTransferHistory does not belong to the current company");
        }
        return creditTransferHistory;
    }


    @Override
    public List<CreditTransferHistory> getCreditTransferHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCreditTransferHistoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public CreditTransferHistory updateCreditTransferHistory(CreditTransferHistory creditTransferHistory)
    {
        if (creditTransferHistory.getCompanyId() == 0)
        {
            creditTransferHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (creditTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException("CreditTransferHistory does not belong to the current company");
        }
        return super.updateCreditTransferHistory(creditTransferHistory);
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
        if (persistedModel instanceof CreditTransferHistory)
        {
            CreditTransferHistory creditTransferHistory = (CreditTransferHistory) persistedModel;
            if (creditTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("CreditTransferHistory does not belong to the current company");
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