package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.CashRegisterLedger;
import com.alepo.se.crm.billing.service.CashRegisterLedgerLocalService;
import com.alepo.se.crm.billing.service.CashRegisterLedgerLocalServiceWrapper;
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
public class CashRegisterLedgerServiceWrapper extends CashRegisterLedgerLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CashRegisterLedgerServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CashRegisterLedger entity does not belong to the current company";


    public CashRegisterLedgerServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CashRegisterLedgerLocalService cashRegisterLedgerLocalService)
    {
        setWrappedService(cashRegisterLedgerLocalService);
    }


    // Ledger Logging Method
    @Override
    public void logCashRegisterLedger(Long cashRegisterIndex, double amount, String transactionType, String remarks, String adjustmentType,
            String screenName, String operation, Integer reference, int paymentMethod, String number, double changeReturn)
            throws SystemException, PortalException
    {
        CashRegisterLedger ledger = super.createCashRegisterLedger(0L);
        ledger.setCompanyId(CompanyThreadLocal.getCompanyId());
        super.logCashRegisterLedger(cashRegisterIndex, amount, transactionType, remarks, adjustmentType, screenName, operation, reference,
                paymentMethod, number, changeReturn);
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
    public CashRegisterLedger addCashRegisterLedger(CashRegisterLedger cashRegisterLedger)
    {
        cashRegisterLedger.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCashRegisterLedger(cashRegisterLedger);
    }


    @Override
    public CashRegisterLedger createCashRegisterLedger(long ledgerIndex)
    {
        CashRegisterLedger cashRegisterLedger = super.createCashRegisterLedger(ledgerIndex);
        cashRegisterLedger.setCompanyId(CompanyThreadLocal.getCompanyId());
        return cashRegisterLedger;
    }


    @Override
    public CashRegisterLedger deleteCashRegisterLedger(long ledgerIndex) throws PortalException
    {
        CashRegisterLedger cashRegisterLedger = fetchCashRegisterLedger(ledgerIndex);
        if (cashRegisterLedger == null)
        {
            throw new PortalException("CashRegisterLedger with ID " + ledgerIndex + " does not exist");
        }
        if (cashRegisterLedger.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCashRegisterLedger(ledgerIndex);
    }


    @Override
    public CashRegisterLedger deleteCashRegisterLedger(CashRegisterLedger cashRegisterLedger)
    {
        if (cashRegisterLedger.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCashRegisterLedger(cashRegisterLedger);
    }


    @Override
    public CashRegisterLedger fetchCashRegisterLedger(long ledgerIndex)
    {
        CashRegisterLedger cashRegisterLedger = super.fetchCashRegisterLedger(ledgerIndex);
        if (cashRegisterLedger != null && cashRegisterLedger.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return cashRegisterLedger;
    }


    @Override
    public CashRegisterLedger getCashRegisterLedger(long ledgerIndex) throws PortalException
    {
        CashRegisterLedger cashRegisterLedger = super.getCashRegisterLedger(ledgerIndex);
        if (cashRegisterLedger.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return cashRegisterLedger;
    }


    @Override
    public CashRegisterLedger updateCashRegisterLedger(CashRegisterLedger cashRegisterLedger)
    {
        if (cashRegisterLedger.getCompanyId() == 0)
        {
            cashRegisterLedger.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (cashRegisterLedger.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCashRegisterLedger(cashRegisterLedger);
    }


    // List and Count Methods
    @Override
    public List<CashRegisterLedger> getCashRegisterLedgers(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getCashRegisterLedgersCount()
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
        if (persistedModel instanceof CashRegisterLedger)
        {
            ((CashRegisterLedger) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CashRegisterLedger)
        {
            CashRegisterLedger cashRegisterLedger = (CashRegisterLedger) persistedModel;
            if (cashRegisterLedger.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof CashRegisterLedger)
        {
            CashRegisterLedger cashRegisterLedger = (CashRegisterLedger) persistedModel;
            if (cashRegisterLedger.getCompanyId() != CompanyThreadLocal.getCompanyId())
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