package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.BillingStatistics;
import com.alepo.se.crm.billing.service.BillingStatisticsLocalService;
import com.alepo.se.crm.billing.service.BillingStatisticsLocalServiceWrapper;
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
public class BillingStatisticsServiceWrapper extends BillingStatisticsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BillingStatisticsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "BillingStatistics entity does not belong to the current company";


    public BillingStatisticsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BillingStatisticsLocalService billingStatisticsLocalService)
    {
        setWrappedService(billingStatisticsLocalService);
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
    public BillingStatistics addBillingStatistics(BillingStatistics billingStatistics)
    {
        billingStatistics.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBillingStatistics(billingStatistics);
    }


    @Override
    public BillingStatistics createBillingStatistics(long billingStatisticsIndex)
    {
        BillingStatistics billingStatistics = super.createBillingStatistics(billingStatisticsIndex);
        billingStatistics.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billingStatistics;
    }


    @Override
    public BillingStatistics deleteBillingStatistics(long billingStatisticsIndex) throws PortalException
    {
        BillingStatistics billingStatistics = fetchBillingStatistics(billingStatisticsIndex);
        if (billingStatistics == null)
        {
            throw new PortalException("BillingStatistics with ID " + billingStatisticsIndex + " does not exist");
        }
        if (billingStatistics.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillingStatistics(billingStatisticsIndex);
    }


    @Override
    public BillingStatistics deleteBillingStatistics(BillingStatistics billingStatistics)
    {
        if (billingStatistics.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillingStatistics(billingStatistics);
    }


    @Override
    public BillingStatistics fetchBillingStatistics(long billingStatisticsIndex)
    {
        BillingStatistics billingStatistics = super.fetchBillingStatistics(billingStatisticsIndex);
        if (billingStatistics != null && billingStatistics.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return billingStatistics;
    }


    @Override
    public BillingStatistics getBillingStatistics(long billingStatisticsIndex) throws PortalException
    {
        BillingStatistics billingStatistics = super.getBillingStatistics(billingStatisticsIndex);
        if (billingStatistics.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return billingStatistics;
    }


    @Override
    public BillingStatistics updateBillingStatistics(BillingStatistics billingStatistics)
    {
        if (billingStatistics.getCompanyId() == 0)
        {
            billingStatistics.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (billingStatistics.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBillingStatistics(billingStatistics);
    }


    // List and Count Methods
    @Override
    public List<BillingStatistics> getBillingStatisticses(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getBillingStatisticsesCount()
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
        if (persistedModel instanceof BillingStatistics)
        {
            ((BillingStatistics) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BillingStatistics)
        {
            BillingStatistics billingStatistics = (BillingStatistics) persistedModel;
            if (billingStatistics.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof BillingStatistics)
        {
            BillingStatistics billingStatistics = (BillingStatistics) persistedModel;
            if (billingStatistics.getCompanyId() != CompanyThreadLocal.getCompanyId())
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