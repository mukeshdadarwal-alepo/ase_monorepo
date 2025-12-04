package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.subscriber.model.FinancialTransactions;
import com.alepo.se.crm.subscriber.service.FinancialTransactionsLocalService;
import com.alepo.se.crm.subscriber.service.FinancialTransactionsLocalServiceWrapper;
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
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class FinancialTransactionsServiceWrapper extends FinancialTransactionsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(FinancialTransactionsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "FinancialTransactions entity does not belong to the current company";


    public FinancialTransactionsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(FinancialTransactionsLocalService financialTransactionsLocalService)
    {
        setWrappedService(financialTransactionsLocalService);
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
    public FinancialTransactions addFinancialTransactions(FinancialTransactions financialTransactions) throws SystemException
    {
        financialTransactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addFinancialTransactions(financialTransactions);
    }


    @Override
    public void addFinancialTransactions(Date createDate, long operationEventIndex, double total, long transactionType, long subscriberIndex,
            String performBy, double balance, double totalInPreferredCurrency, String remark, long referenceNumber)
            throws SystemException, NoSuchOperationsEventException
    {
        super.addFinancialTransactions(createDate, operationEventIndex, total, transactionType, subscriberIndex, performBy, balance,
                totalInPreferredCurrency, remark, referenceNumber);
    }


    @Override
    public FinancialTransactions createFinancialTransactions(long financialTransactionIndex)
    {
        FinancialTransactions transactions = super.createFinancialTransactions(financialTransactionIndex);
        transactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return transactions;
    }


    @Override
    public FinancialTransactions fetchFinancialTransactions(long financialTransactionIndex)
    {
        FinancialTransactions transactions = super.fetchFinancialTransactions(financialTransactionIndex);
        if (transactions != null && transactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch FinancialTransactions belonging to different company");
            return null;
        }
        return transactions;
    }


    @Override
    public FinancialTransactions getFinancialTransactions(long financialTransactionIndex) throws PortalException
    {
        FinancialTransactions transactions = super.getFinancialTransactions(financialTransactionIndex);
        if (transactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return transactions;
    }


    @Override
    public FinancialTransactions deleteFinancialTransactions(long financialTransactionIndex) throws PortalException
    {
        FinancialTransactions transactions = fetchFinancialTransactions(financialTransactionIndex);
        if (transactions == null)
        {
            throw new PortalException("FinancialTransactions with index " + financialTransactionIndex + " does not exist");
        }
        if (transactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteFinancialTransactions(financialTransactionIndex);
    }


    @Override
    public FinancialTransactions updateFinancialTransactions(FinancialTransactions financialTransactions)
    {
        if (financialTransactions.getCompanyId() == 0)
        {
            financialTransactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (financialTransactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateFinancialTransactions(financialTransactions);
    }


    // List and Count methods
    @Override
    public List<FinancialTransactions> getFinancialTransactionses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getFinancialTransactionsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query methods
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
        if (persistedModel instanceof FinancialTransactions)
        {
            FinancialTransactions transactions = (FinancialTransactions) persistedModel;
            if (transactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof FinancialTransactions)
        {
            ((FinancialTransactions) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}