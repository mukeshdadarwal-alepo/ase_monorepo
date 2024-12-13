package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.ProvisioningTransaction;
import com.alepo.se.crm.billing.service.ProvisioningTransactionLocalService;
import com.alepo.se.crm.billing.service.ProvisioningTransactionLocalServiceWrapper;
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
public class ProvisioningTransactionServiceWrapper extends ProvisioningTransactionLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ProvisioningTransactionServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ProvisioningTransaction entity does not belong to the current company";


    public ProvisioningTransactionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ProvisioningTransactionLocalService provisioningTransactionLocalService)
    {
        setWrappedService(provisioningTransactionLocalService);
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
    public ProvisioningTransaction addProvisioningTransaction(ProvisioningTransaction provisioningTransaction)
    {
        provisioningTransaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addProvisioningTransaction(provisioningTransaction);
    }


    @Override
    public ProvisioningTransaction createProvisioningTransaction(long provisioningTransactionIndex)
    {
        ProvisioningTransaction provisioningTransaction = super.createProvisioningTransaction(provisioningTransactionIndex);
        provisioningTransaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningTransaction;
    }


    @Override
    public ProvisioningTransaction deleteProvisioningTransaction(long provisioningTransactionIndex) throws PortalException
    {
        ProvisioningTransaction provisioningTransaction = fetchProvisioningTransaction(provisioningTransactionIndex);
        if (provisioningTransaction == null)
        {
            throw new PortalException("ProvisioningTransaction with ID " + provisioningTransactionIndex + " does not exist");
        }
        if (provisioningTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningTransaction(provisioningTransactionIndex);
    }


    @Override
    public ProvisioningTransaction deleteProvisioningTransaction(ProvisioningTransaction provisioningTransaction)
    {
        if (provisioningTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningTransaction(provisioningTransaction);
    }


    @Override
    public ProvisioningTransaction fetchProvisioningTransaction(long provisioningTransactionIndex)
    {
        ProvisioningTransaction provisioningTransaction = super.fetchProvisioningTransaction(provisioningTransactionIndex);
        if (provisioningTransaction != null && provisioningTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return provisioningTransaction;
    }


    @Override
    public ProvisioningTransaction getProvisioningTransaction(long provisioningTransactionIndex) throws PortalException
    {
        ProvisioningTransaction provisioningTransaction = super.getProvisioningTransaction(provisioningTransactionIndex);
        if (provisioningTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return provisioningTransaction;
    }


    @Override
    public ProvisioningTransaction updateProvisioningTransaction(ProvisioningTransaction provisioningTransaction)
    {
        if (provisioningTransaction.getCompanyId() == 0)
        {
            provisioningTransaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (provisioningTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateProvisioningTransaction(provisioningTransaction);
    }


    // Business Methods from LocalServiceImpl
    @Override
    public List<ProvisioningTransaction> getProvisioningTransactionsWithBillIndex(Long invoiceNo) throws SystemException, AlepoRollBackException
    {
        // The method in LocalServiceImpl already handles company ID through persistence
        return super.getProvisioningTransactionsWithBillIndex(invoiceNo);
    }


    // List and Count Methods
    @Override
    public List<ProvisioningTransaction> getProvisioningTransactions(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getProvisioningTransactionsCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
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
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProvisioningTransaction)
        {
            ((ProvisioningTransaction) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProvisioningTransaction)
        {
            ProvisioningTransaction provisioningTransaction = (ProvisioningTransaction) persistedModel;
            if (provisioningTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof ProvisioningTransaction)
        {
            ProvisioningTransaction provisioningTransaction = (ProvisioningTransaction) persistedModel;
            if (provisioningTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}