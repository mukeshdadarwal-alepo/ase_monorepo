package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.InstalmentCharge;
import com.alepo.se.crm.billing.service.InstalmentChargeLocalService;
import com.alepo.se.crm.billing.service.InstalmentChargeLocalServiceWrapper;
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
public class InstalmentChargeServiceWrapper extends InstalmentChargeLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(InstalmentChargeServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "InstalmentCharge entity does not belong to the current company";


    public InstalmentChargeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(InstalmentChargeLocalService instalmentChargeLocalService)
    {
        setWrappedService(instalmentChargeLocalService);
    }


    // Balance Setup Fee Business Method
    @Override
    public List<InstalmentCharge> getBalanceSetupFee(long subscriberIndex, long productIndex, long serviceOptionIndex, int chargeType)
            throws PortalException, SystemException
    {
        return super.getBalanceSetupFee(subscriberIndex, productIndex, serviceOptionIndex, chargeType);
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
    public InstalmentCharge addInstalmentCharge(InstalmentCharge instalmentCharge)
    {
        instalmentCharge.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addInstalmentCharge(instalmentCharge);
    }


    @Override
    public InstalmentCharge createInstalmentCharge(long instalmentChargeIndex)
    {
        InstalmentCharge instalmentCharge = super.createInstalmentCharge(instalmentChargeIndex);
        instalmentCharge.setCompanyId(CompanyThreadLocal.getCompanyId());
        return instalmentCharge;
    }


    @Override
    public InstalmentCharge deleteInstalmentCharge(long instalmentChargeIndex) throws PortalException
    {
        InstalmentCharge instalmentCharge = fetchInstalmentCharge(instalmentChargeIndex);
        if (instalmentCharge == null)
        {
            throw new PortalException("InstalmentCharge with ID " + instalmentChargeIndex + " does not exist");
        }
        if (instalmentCharge.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInstalmentCharge(instalmentChargeIndex);
    }


    @Override
    public InstalmentCharge deleteInstalmentCharge(InstalmentCharge instalmentCharge)
    {
        if (instalmentCharge.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInstalmentCharge(instalmentCharge);
    }


    @Override
    public InstalmentCharge fetchInstalmentCharge(long instalmentChargeIndex)
    {
        InstalmentCharge instalmentCharge = super.fetchInstalmentCharge(instalmentChargeIndex);
        if (instalmentCharge != null && instalmentCharge.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return instalmentCharge;
    }


    @Override
    public InstalmentCharge getInstalmentCharge(long instalmentChargeIndex) throws PortalException
    {
        InstalmentCharge instalmentCharge = super.getInstalmentCharge(instalmentChargeIndex);
        if (instalmentCharge.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return instalmentCharge;
    }


    @Override
    public InstalmentCharge updateInstalmentCharge(InstalmentCharge instalmentCharge)
    {
        if (instalmentCharge.getCompanyId() == 0)
        {
            instalmentCharge.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (instalmentCharge.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateInstalmentCharge(instalmentCharge);
    }


    // List and Count Methods
    @Override
    public List<InstalmentCharge> getInstalmentCharges(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getInstalmentChargesCount()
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
        if (persistedModel instanceof InstalmentCharge)
        {
            ((InstalmentCharge) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof InstalmentCharge)
        {
            InstalmentCharge instalmentCharge = (InstalmentCharge) persistedModel;
            if (instalmentCharge.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof InstalmentCharge)
        {
            InstalmentCharge instalmentCharge = (InstalmentCharge) persistedModel;
            if (instalmentCharge.getCompanyId() != CompanyThreadLocal.getCompanyId())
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