package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.AirtimeTransferHistory;
import com.alepo.se.crm.subscriber.service.AirtimeTransferHistoryLocalService;
import com.alepo.se.crm.subscriber.service.AirtimeTransferHistoryLocalServiceWrapper;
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
public class AirtimeTransferHistoryServiceWrapper extends AirtimeTransferHistoryLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "AirtimeTransferHistory entity does not belong to the current company";


    public AirtimeTransferHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AirtimeTransferHistoryLocalService airtimeTransferHistoryLocalService)
    {
        setWrappedService(airtimeTransferHistoryLocalService);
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
    public AirtimeTransferHistory addAirtimeTransferHistory(AirtimeTransferHistory airtimeTransferHistory) throws SystemException
    {
        airtimeTransferHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAirtimeTransferHistory(airtimeTransferHistory);
    }


    @Override
    public AirtimeTransferHistory createAirtimeTransferHistory(long historyIndex)
    {
        AirtimeTransferHistory airtimeTransferHistory = super.createAirtimeTransferHistory(historyIndex);
        airtimeTransferHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return airtimeTransferHistory;
    }


    @Override
    public AirtimeTransferHistory deleteAirtimeTransferHistory(long historyIndex) throws PortalException
    {
        AirtimeTransferHistory airtimeTransferHistory = fetchAirtimeTransferHistory(historyIndex);
        if (airtimeTransferHistory == null)
        {
            throw new PortalException("AirtimeTransferHistory with index " + historyIndex + " does not exist");
        }
        if (airtimeTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirtimeTransferHistory(historyIndex);
    }


    @Override
    public AirtimeTransferHistory deleteAirtimeTransferHistory(AirtimeTransferHistory airtimeTransferHistory)
    {
        if (airtimeTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirtimeTransferHistory(airtimeTransferHistory);
    }


    @Override
    public AirtimeTransferHistory fetchAirtimeTransferHistory(long historyIndex)
    {
        AirtimeTransferHistory airtimeTransferHistory = super.fetchAirtimeTransferHistory(historyIndex);
        if (airtimeTransferHistory != null && airtimeTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return airtimeTransferHistory;
    }


    @Override
    public AirtimeTransferHistory getAirtimeTransferHistory(long historyIndex) throws PortalException
    {
        AirtimeTransferHistory airtimeTransferHistory = super.getAirtimeTransferHistory(historyIndex);
        if (airtimeTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return airtimeTransferHistory;
    }


    @Override
    public AirtimeTransferHistory updateAirtimeTransferHistory(AirtimeTransferHistory airtimeTransferHistory)
    {
        if (airtimeTransferHistory.getCompanyId() == 0)
        {
            airtimeTransferHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (airtimeTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAirtimeTransferHistory(airtimeTransferHistory);
    }


    // List and Count Methods
    @Override
    public List<AirtimeTransferHistory> getAirtimeTransferHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAirtimeTransferHistoriesCount()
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
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AirtimeTransferHistory)
        {
            ((AirtimeTransferHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AirtimeTransferHistory)
        {
            AirtimeTransferHistory airtimeTransferHistory = (AirtimeTransferHistory) persistedModel;
            if (airtimeTransferHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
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