package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.SalesReturnDetail;
import com.alepo.se.crm.inventory.service.SalesReturnDetailLocalService;
import com.alepo.se.crm.inventory.service.SalesReturnDetailLocalServiceWrapper;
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
public class SalesReturnDetailServiceWrapper extends SalesReturnDetailLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SalesReturnDetailServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SalesReturnDetail entity does not belong to the current company";


    public SalesReturnDetailServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SalesReturnDetailLocalService salesReturnDetailLocalService)
    {
        setWrappedService(salesReturnDetailLocalService);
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
    public SalesReturnDetail addSalesReturnDetail(SalesReturnDetail salesReturnDetail) throws SystemException
    {
        salesReturnDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSalesReturnDetail(salesReturnDetail);
    }


    @Override
    public SalesReturnDetail createSalesReturnDetail(long returnDetailIndex)
    {
        SalesReturnDetail salesReturnDetail = super.createSalesReturnDetail(returnDetailIndex);
        salesReturnDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesReturnDetail;
    }


    @Override
    public SalesReturnDetail deleteSalesReturnDetail(long returnDetailIndex) throws PortalException
    {
        SalesReturnDetail salesReturnDetail = fetchSalesReturnDetail(returnDetailIndex);
        if (salesReturnDetail == null)
        {
            throw new PortalException("SalesReturnDetail with index " + returnDetailIndex + " does not exist");
        }
        if (salesReturnDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesReturnDetail(returnDetailIndex);
    }


    @Override
    public SalesReturnDetail deleteSalesReturnDetail(SalesReturnDetail salesReturnDetail)
    {
        if (salesReturnDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesReturnDetail(salesReturnDetail);
    }


    @Override
    public SalesReturnDetail fetchSalesReturnDetail(long returnDetailIndex)
    {
        SalesReturnDetail salesReturnDetail = super.fetchSalesReturnDetail(returnDetailIndex);
        if (salesReturnDetail != null && salesReturnDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SalesReturnDetail belonging to different company");
            return null;
        }
        return salesReturnDetail;
    }


    @Override
    public SalesReturnDetail getSalesReturnDetail(long returnDetailIndex) throws PortalException
    {
        SalesReturnDetail salesReturnDetail = super.getSalesReturnDetail(returnDetailIndex);
        if (salesReturnDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return salesReturnDetail;
    }


    @Override
    public SalesReturnDetail updateSalesReturnDetail(SalesReturnDetail salesReturnDetail)
    {
        if (salesReturnDetail.getCompanyId() == 0)
        {
            salesReturnDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (salesReturnDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSalesReturnDetail(salesReturnDetail);
    }


    // Custom Methods
    @Override
    public SalesReturnDetail getByDispatchOrderItemIndex(long dispatchOrderItemIndex)
    {
        // The base implementation already handles company ID restriction through
        // persistence
        return super.getByDispatchOrderItemIndex(dispatchOrderItemIndex);
    }


    // List and Count Methods
    @Override
    public List<SalesReturnDetail> getSalesReturnDetails(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSalesReturnDetailsCount()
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
        if (persistedModel instanceof SalesReturnDetail)
        {
            SalesReturnDetail salesReturnDetail = (SalesReturnDetail) persistedModel;
            if (salesReturnDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SalesReturnDetail)
        {
            ((SalesReturnDetail) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}