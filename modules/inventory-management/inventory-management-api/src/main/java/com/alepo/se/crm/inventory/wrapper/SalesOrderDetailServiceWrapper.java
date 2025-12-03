package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.SalesOrderDetailLocalService;
import com.alepo.se.crm.inventory.service.SalesOrderDetailLocalServiceWrapper;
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
public class SalesOrderDetailServiceWrapper extends SalesOrderDetailLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SalesOrderDetailServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SalesOrderDetail entity does not belong to the current company";


    public SalesOrderDetailServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SalesOrderDetailLocalService salesOrderDetailLocalService)
    {
        setWrappedService(salesOrderDetailLocalService);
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
    public SalesOrderDetail addSalesOrderDetail(SalesOrderDetail salesOrderDetail) throws SystemException
    {
        salesOrderDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSalesOrderDetail(salesOrderDetail);
    }


    @Override
    public SalesOrderDetail createSalesOrderDetail(long salesOrderDetailIndex)
    {
        SalesOrderDetail salesOrderDetail = super.createSalesOrderDetail(salesOrderDetailIndex);
        salesOrderDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesOrderDetail;
    }


    @Override
    public SalesOrderDetail deleteSalesOrderDetail(long salesOrderDetailIndex) throws PortalException
    {
        SalesOrderDetail salesOrderDetail = fetchSalesOrderDetail(salesOrderDetailIndex);
        if (salesOrderDetail == null)
        {
            throw new NoSuchSalesOrderDetailException("SalesOrderDetail with index " + salesOrderDetailIndex + " does not exist");
        }
        if (salesOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesOrderDetail(salesOrderDetailIndex);
    }


    @Override
    public SalesOrderDetail deleteSalesOrderDetail(SalesOrderDetail salesOrderDetail)
    {
        if (salesOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesOrderDetail(salesOrderDetail);
    }


    @Override
    public SalesOrderDetail fetchSalesOrderDetail(long salesOrderDetailIndex)
    {
        SalesOrderDetail salesOrderDetail = super.fetchSalesOrderDetail(salesOrderDetailIndex);
        if (salesOrderDetail != null && salesOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return salesOrderDetail;
    }


    @Override
    public SalesOrderDetail getSalesOrderDetail(long salesOrderDetailIndex) throws PortalException
    {
        SalesOrderDetail salesOrderDetail = super.getSalesOrderDetail(salesOrderDetailIndex);
        if (salesOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return salesOrderDetail;
    }


    @Override
    public SalesOrderDetail updateSalesOrderDetail(SalesOrderDetail salesOrderDetail)
    {
        if (salesOrderDetail.getCompanyId() == 0)
        {
            salesOrderDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (salesOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSalesOrderDetail(salesOrderDetail);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public List<SalesOrderDetail> getUnDispatchedOrderDetailForSystemUser(Long affiliateIndex, Long systemUserIndex)
    {
        return super.getUnDispatchedOrderDetailForSystemUser(affiliateIndex, systemUserIndex);
    }


    @Override
    public List<SalesOrderDetail> getSalesOrderDetailBySalesOrderIndex(Long salesOrderIndex)
    {
        return super.getSalesOrderDetailBySalesOrderIndex(salesOrderIndex);
    }


    @Override
    public SalesOrderDetail getSalesOrderDetailBySalesOrderIndexAndSerialNumber(Long salesOrderIndex, String serialNumber)
    {
        return super.getSalesOrderDetailBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber);
    }


    // List and Count Methods
    @Override
    public List<SalesOrderDetail> getSalesOrderDetails(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSalesOrderDetailsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SalesOrderDetail)
        {
            SalesOrderDetail salesOrderDetail = (SalesOrderDetail) persistedModel;
            if (salesOrderDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SalesOrderDetail)
        {
            ((SalesOrderDetail) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}