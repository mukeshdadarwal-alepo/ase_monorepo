package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.CashRegisterAudit;
import com.alepo.se.crm.billing.service.CashRegisterAuditLocalService;
import com.alepo.se.crm.billing.service.CashRegisterAuditLocalServiceWrapper;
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
public class CashRegisterAuditServiceWrapper extends CashRegisterAuditLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CashRegisterAuditServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CashRegisterAudit entity does not belong to the current company";


    public CashRegisterAuditServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CashRegisterAuditLocalService cashRegisterAuditLocalService)
    {
        setWrappedService(cashRegisterAuditLocalService);
    }


    // Custom Business Method
    @Override
    public CashRegisterAudit getByCashRegisterIdAndStatus(String cashRegisterId, int status) throws SystemException
    {
        return super.getByCashRegisterIdAndStatus(cashRegisterId, status);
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
    public CashRegisterAudit addCashRegisterAudit(CashRegisterAudit cashRegisterAudit)
    {
        cashRegisterAudit.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCashRegisterAudit(cashRegisterAudit);
    }


    @Override
    public CashRegisterAudit createCashRegisterAudit(long auditIndex)
    {
        CashRegisterAudit cashRegisterAudit = super.createCashRegisterAudit(auditIndex);
        cashRegisterAudit.setCompanyId(CompanyThreadLocal.getCompanyId());
        return cashRegisterAudit;
    }


    @Override
    public CashRegisterAudit deleteCashRegisterAudit(long auditIndex) throws PortalException
    {
        CashRegisterAudit cashRegisterAudit = fetchCashRegisterAudit(auditIndex);
        if (cashRegisterAudit == null)
        {
            throw new PortalException("CashRegisterAudit with ID " + auditIndex + " does not exist");
        }
        if (cashRegisterAudit.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCashRegisterAudit(auditIndex);
    }


    @Override
    public CashRegisterAudit deleteCashRegisterAudit(CashRegisterAudit cashRegisterAudit)
    {
        if (cashRegisterAudit.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCashRegisterAudit(cashRegisterAudit);
    }


    @Override
    public CashRegisterAudit fetchCashRegisterAudit(long auditIndex)
    {
        CashRegisterAudit cashRegisterAudit = super.fetchCashRegisterAudit(auditIndex);
        if (cashRegisterAudit != null && cashRegisterAudit.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return cashRegisterAudit;
    }


    @Override
    public CashRegisterAudit getCashRegisterAudit(long auditIndex) throws PortalException
    {
        CashRegisterAudit cashRegisterAudit = super.getCashRegisterAudit(auditIndex);
        if (cashRegisterAudit.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return cashRegisterAudit;
    }


    @Override
    public CashRegisterAudit updateCashRegisterAudit(CashRegisterAudit cashRegisterAudit)
    {
        if (cashRegisterAudit.getCompanyId() == 0)
        {
            cashRegisterAudit.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (cashRegisterAudit.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCashRegisterAudit(cashRegisterAudit);
    }


    // List and Count Methods
    @Override
    public List<CashRegisterAudit> getCashRegisterAudits(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getCashRegisterAuditsCount()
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
        if (persistedModel instanceof CashRegisterAudit)
        {
            ((CashRegisterAudit) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CashRegisterAudit)
        {
            CashRegisterAudit cashRegisterAudit = (CashRegisterAudit) persistedModel;
            if (cashRegisterAudit.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof CashRegisterAudit)
        {
            CashRegisterAudit cashRegisterAudit = (CashRegisterAudit) persistedModel;
            if (cashRegisterAudit.getCompanyId() != CompanyThreadLocal.getCompanyId())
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