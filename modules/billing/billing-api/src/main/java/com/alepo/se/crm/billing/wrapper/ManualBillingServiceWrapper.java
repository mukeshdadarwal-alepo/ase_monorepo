package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.ManualBilling;
import com.alepo.se.crm.billing.service.ManualBillingLocalService;
import com.alepo.se.crm.billing.service.ManualBillingLocalServiceWrapper;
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
public class ManualBillingServiceWrapper extends ManualBillingLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ManualBillingServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ManualBilling entity does not belong to the current company";


    public ManualBillingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ManualBillingLocalService manualBillingLocalService)
    {
        setWrappedService(manualBillingLocalService);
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


    // Custom Business Methods
    @Override
    public ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount)
            throws SystemException
    {
        ManualBilling manualBilling = super.addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount);
        manualBilling.setCompanyId(CompanyThreadLocal.getCompanyId());
        return manualBilling;
    }


    @Override
    public ManualBilling addManualBilling(long subscriberIndex, String transactionType, long loggedInUserid, String description, float amount,
            int glcode) throws SystemException
    {
        ManualBilling manualBilling = super.addManualBilling(subscriberIndex, transactionType, loggedInUserid, description, amount, glcode);
        manualBilling.setCompanyId(CompanyThreadLocal.getCompanyId());
        return manualBilling;
    }


    // CRUD Operations
    @Override
    public ManualBilling addManualBilling(ManualBilling manualBilling)
    {
        manualBilling.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addManualBilling(manualBilling);
    }


    @Override
    public ManualBilling createManualBilling(long manualBillingIndex)
    {
        ManualBilling manualBilling = super.createManualBilling(manualBillingIndex);
        manualBilling.setCompanyId(CompanyThreadLocal.getCompanyId());
        return manualBilling;
    }


    @Override
    public ManualBilling deleteManualBilling(long manualBillingIndex) throws PortalException
    {
        ManualBilling manualBilling = fetchManualBilling(manualBillingIndex);
        if (manualBilling == null)
        {
            throw new PortalException("ManualBilling with ID " + manualBillingIndex + " does not exist");
        }
        if (manualBilling.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteManualBilling(manualBillingIndex);
    }


    @Override
    public ManualBilling deleteManualBilling(ManualBilling manualBilling)
    {
        if (manualBilling.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteManualBilling(manualBilling);
    }


    @Override
    public ManualBilling fetchManualBilling(long manualBillingIndex)
    {
        ManualBilling manualBilling = super.fetchManualBilling(manualBillingIndex);
        if (manualBilling != null && manualBilling.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return manualBilling;
    }


    @Override
    public ManualBilling getManualBilling(long manualBillingIndex) throws PortalException
    {
        ManualBilling manualBilling = super.getManualBilling(manualBillingIndex);
        if (manualBilling.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return manualBilling;
    }


    @Override
    public ManualBilling updateManualBilling(ManualBilling manualBilling)
    {
        if (manualBilling.getCompanyId() == 0)
        {
            manualBilling.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (manualBilling.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateManualBilling(manualBilling);
    }


    // List and Count Methods
    @Override
    public List<ManualBilling> getManualBillings(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getManualBillingsCount()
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
        if (persistedModel instanceof ManualBilling)
        {
            ((ManualBilling) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ManualBilling)
        {
            ManualBilling manualBilling = (ManualBilling) persistedModel;
            if (manualBilling.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof ManualBilling)
        {
            ManualBilling manualBilling = (ManualBilling) persistedModel;
            if (manualBilling.getCompanyId() != CompanyThreadLocal.getCompanyId())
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