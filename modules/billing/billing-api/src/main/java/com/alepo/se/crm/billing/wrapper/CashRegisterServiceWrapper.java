package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.service.CashRegisterLocalService;
import com.alepo.se.crm.billing.service.CashRegisterLocalServiceWrapper;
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
public class CashRegisterServiceWrapper extends CashRegisterLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CashRegisterServiceWrapper.class);


    public CashRegisterServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CashRegisterLocalService cashRegisterLocalService)
    {
        setWrappedService(cashRegisterLocalService);
    }


    // Dynamic query methods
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
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    // Basic operations with company ID handling
    @Override
    public CashRegister addCashRegister(CashRegister cashRegister)
    {
        cashRegister.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCashRegister(cashRegister);
    }


    @Override
    public CashRegister createCashRegister(long cashRegisterIndex)
    {
        CashRegister cashRegister = super.createCashRegister(cashRegisterIndex);
        cashRegister.setCompanyId(CompanyThreadLocal.getCompanyId());
        return cashRegister;
    }


    @Override
    public CashRegister fetchCashRegister(long cashRegisterIndex)
    {
        CashRegister cashRegister = super.fetchCashRegister(cashRegisterIndex);
        if (cashRegister != null && cashRegister.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return cashRegister;
    }


    @Override
    public CashRegister getCashRegister(long cashRegisterIndex) throws PortalException
    {
        CashRegister cashRegister = super.getCashRegister(cashRegisterIndex);
        if (cashRegister.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CashRegister does not exist for current company");
        }
        return cashRegister;
    }


    // Custom method from LocalServiceImpl
    @Override
    public CashRegister getCashRegisterAsignee(String screenName) throws PortalException, SystemException
    {
        return super.getCashRegisterAsignee(screenName);
    }


    // Override delete method to handle AlepoRollBackException
    @Override
    public CashRegister deleteCashRegister(CashRegister cashRegister) throws SystemException, AlepoRollBackException
    {
        if (cashRegister.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException("Cannot delete CashRegister from different company");
        }
        return super.deleteCashRegister(cashRegister);
    }


    @Override
    public List<CashRegister> getCashRegisters(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCashRegistersCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CashRegister)
        {
            CashRegister cashRegister = (CashRegister) persistedModel;
            if (cashRegister.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("CashRegister does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public CashRegister updateCashRegister(CashRegister cashRegister)
    {
        if (cashRegister.getCompanyId() == 0)
        {
            cashRegister.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateCashRegister(cashRegister);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}