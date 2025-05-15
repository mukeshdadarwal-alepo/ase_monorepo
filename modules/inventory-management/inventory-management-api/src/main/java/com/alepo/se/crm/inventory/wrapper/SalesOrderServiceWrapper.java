package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.service.SalesOrderLocalService;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceWrapper;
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
public class SalesOrderServiceWrapper extends SalesOrderLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SalesOrderServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SalesOrder entity does not belong to the current company";


    public SalesOrderServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SalesOrderLocalService salesOrderLocalService)
    {
        setWrappedService(salesOrderLocalService);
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


    // Custom Service Methods
    @Override
    public SalesOrder getUnDispatchedOrderByAffiliateAndSystemUser(Long affiliateIndex, Long systemUserIndex)
            throws NoSuchSalesOrderException, SystemException
    {
        return super.getUnDispatchedOrderByAffiliateAndSystemUser(affiliateIndex, systemUserIndex);
    }


    // CRUD Operations
    @Override
    public SalesOrder addSalesOrder(SalesOrder salesOrder) throws SystemException
    {
        salesOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSalesOrder(salesOrder);
    }


    @Override
    public SalesOrder createSalesOrder(long salesOrderIndex)
    {
        SalesOrder salesOrder = super.createSalesOrder(salesOrderIndex);
        salesOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesOrder;
    }


    @Override
    public SalesOrder deleteSalesOrder(long salesOrderIndex) throws PortalException
    {
        SalesOrder salesOrder = fetchSalesOrder(salesOrderIndex);
        if (salesOrder == null)
        {
            throw new PortalException("SalesOrder with index " + salesOrderIndex + " does not exist");
        }
        if (salesOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesOrder(salesOrderIndex);
    }


    @Override
    public SalesOrder deleteSalesOrder(SalesOrder salesOrder) throws SystemException
    {
        if (salesOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesOrder(salesOrder);
    }


    @Override
    public SalesOrder fetchSalesOrder(long salesOrderIndex)
    {
        SalesOrder salesOrder = super.fetchSalesOrder(salesOrderIndex);
        if (salesOrder != null && salesOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SalesOrder belonging to different company");
            return null;
        }
        return salesOrder;
    }


    @Override
    public SalesOrder getSalesOrder(long salesOrderIndex) throws PortalException
    {
        SalesOrder salesOrder = super.getSalesOrder(salesOrderIndex);
        if (salesOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return salesOrder;
    }


    @Override
    public SalesOrder updateSalesOrder(SalesOrder salesOrder)
    {
        if (salesOrder.getCompanyId() == 0)
        {
            salesOrder.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (salesOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSalesOrder(salesOrder);
    }


    // List and Count methods
    @Override
    public List<SalesOrder> getSalesOrders(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSalesOrdersCount()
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
        if (persistedModel instanceof SalesOrder)
        {
            SalesOrder salesOrder = (SalesOrder) persistedModel;
            if (salesOrder.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SalesOrder)
        {
            ((SalesOrder) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}