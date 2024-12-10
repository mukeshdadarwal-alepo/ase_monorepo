package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.AirtimeTransaction;
import com.alepo.se.crm.inventory.service.AirtimeTransactionLocalService;
import com.alepo.se.crm.inventory.service.AirtimeTransactionLocalServiceWrapper;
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
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class AirtimeTransactionServiceWrapper extends AirtimeTransactionLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AirtimeTransactionServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "AirtimeTransaction entity does not belong to the current company";


    public AirtimeTransactionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AirtimeTransactionLocalService airtimeTransactionLocalService)
    {
        setWrappedService(airtimeTransactionLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public AirtimeTransaction addAirtimeTransaction(AirtimeTransaction airtimeTransaction) throws SystemException
    {
        airtimeTransaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAirtimeTransaction(airtimeTransaction);
    }


    @Override
    public AirtimeTransaction createAirtimeTransaction(long airtimeTransactionIndex)
    {
        AirtimeTransaction airtimeTransaction = super.createAirtimeTransaction(airtimeTransactionIndex);
        airtimeTransaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        return airtimeTransaction;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public AirtimeTransaction deleteAirtimeTransaction(long airtimeTransactionIndex) throws PortalException
    {
        AirtimeTransaction airtimeTransaction = fetchAirtimeTransaction(airtimeTransactionIndex);
        if (airtimeTransaction == null)
        {
            throw new PortalException("AirtimeTransaction with index " + airtimeTransactionIndex + " does not exist");
        }
        if (airtimeTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirtimeTransaction(airtimeTransactionIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public AirtimeTransaction deleteAirtimeTransaction(AirtimeTransaction airtimeTransaction)
    {
        if (airtimeTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirtimeTransaction(airtimeTransaction);
    }


    @Override
    public AirtimeTransaction fetchAirtimeTransaction(long airtimeTransactionIndex)
    {
        AirtimeTransaction airtimeTransaction = super.fetchAirtimeTransaction(airtimeTransactionIndex);
        if (airtimeTransaction != null && airtimeTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch AirtimeTransaction belonging to different company");
            return null;
        }
        return airtimeTransaction;
    }


    @Override
    public AirtimeTransaction getAirtimeTransaction(long airtimeTransactionIndex) throws PortalException
    {
        AirtimeTransaction airtimeTransaction = super.getAirtimeTransaction(airtimeTransactionIndex);
        if (airtimeTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return airtimeTransaction;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public AirtimeTransaction updateAirtimeTransaction(AirtimeTransaction airtimeTransaction)
    {
        if (airtimeTransaction.getCompanyId() == 0)
        {
            airtimeTransaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (airtimeTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAirtimeTransaction(airtimeTransaction);
    }


    // List and Count methods
    @Override
    public List<AirtimeTransaction> getAirtimeTransactions(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAirtimeTransactionsCount()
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


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AirtimeTransaction)
        {
            AirtimeTransaction airtimeTransaction = (AirtimeTransaction) persistedModel;
            if (airtimeTransaction.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof AirtimeTransaction)
        {
            ((AirtimeTransaction) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}