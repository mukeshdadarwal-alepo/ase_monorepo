package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalService;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceWrapper;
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
public class BankInstancesServiceWrapper extends BankInstancesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BankInstancesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "BankInstances entity does not belong to the current company";


    public BankInstancesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BankInstancesLocalService bankInstancesLocalService)
    {
        setWrappedService(bankInstancesLocalService);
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
    public BankInstances addBankInstances(BankInstances bankInstances) throws SystemException
    {
        bankInstances.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBankInstances(bankInstances);
    }


    @Override
    public BankInstances createBankInstances(long bankInstanceIndex)
    {
        BankInstances bankInstances = super.createBankInstances(bankInstanceIndex);
        bankInstances.setCompanyId(CompanyThreadLocal.getCompanyId());
        return bankInstances;
    }


    @Override
    public BankInstances deleteBankInstances(long bankInstanceIndex) throws PortalException
    {
        BankInstances bankInstances = fetchBankInstances(bankInstanceIndex);
        if (bankInstances == null)
        {
            throw new PortalException("BankInstances with index " + bankInstanceIndex + " does not exist");
        }
        if (bankInstances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBankInstances(bankInstanceIndex);
    }


    @Override
    public BankInstances deleteBankInstances(BankInstances bankInstances)
    {
        if (bankInstances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBankInstances(bankInstances);
    }


    @Override
    public BankInstances fetchBankInstances(long bankInstanceIndex)
    {
        BankInstances bankInstances = super.fetchBankInstances(bankInstanceIndex);
        if (bankInstances != null && bankInstances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch BankInstances belonging to different company");
            return null;
        }
        return bankInstances;
    }


    @Override
    public BankInstances getBankInstances(long bankInstanceIndex) throws PortalException
    {
        BankInstances bankInstances = super.getBankInstances(bankInstanceIndex);
        if (bankInstances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return bankInstances;
    }


    @Override
    public BankInstances updateBankInstances(BankInstances bankInstances)
    {
        if (bankInstances.getCompanyId() == 0)
        {
            bankInstances.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (bankInstances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBankInstances(bankInstances);
    }


    // List and Count methods
    @Override
    public List<BankInstances> getBankInstanceses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBankInstancesesCount()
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
        if (persistedModel instanceof BankInstances)
        {
            BankInstances bankInstances = (BankInstances) persistedModel;
            if (bankInstances.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof BankInstances)
        {
            ((BankInstances) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}