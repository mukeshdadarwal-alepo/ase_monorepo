package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.StockTransferNoteDetail;
import com.alepo.se.crm.inventory.service.StockTransferNoteDetailLocalService;
import com.alepo.se.crm.inventory.service.StockTransferNoteDetailLocalServiceWrapper;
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
public class StockTransferNoteDetailServiceWrapper extends StockTransferNoteDetailLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(StockTransferNoteDetailServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "StockTransferNoteDetail entity does not belong to the current company";


    public StockTransferNoteDetailServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(StockTransferNoteDetailLocalService stockTransferNoteDetailLocalService)
    {
        setWrappedService(stockTransferNoteDetailLocalService);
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
    public StockTransferNoteDetail addStockTransferNoteDetail(StockTransferNoteDetail stockTransferNoteDetail)
    {
        stockTransferNoteDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addStockTransferNoteDetail(stockTransferNoteDetail);
    }


    @Override
    public StockTransferNoteDetail createStockTransferNoteDetail(long stockTransferNoteDetailIndex)
    {
        StockTransferNoteDetail stockTransferNoteDetail = super.createStockTransferNoteDetail(stockTransferNoteDetailIndex);
        stockTransferNoteDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferNoteDetail;
    }


    @Override
    public StockTransferNoteDetail deleteStockTransferNoteDetail(long stockTransferNoteDetailIndex) throws PortalException
    {
        StockTransferNoteDetail stockTransferNoteDetail = fetchStockTransferNoteDetail(stockTransferNoteDetailIndex);
        if (stockTransferNoteDetail == null)
        {
            throw new PortalException("StockTransferNoteDetail with index " + stockTransferNoteDetailIndex + " does not exist");
        }
        if (stockTransferNoteDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferNoteDetail(stockTransferNoteDetailIndex);
    }


    @Override
    public StockTransferNoteDetail deleteStockTransferNoteDetail(StockTransferNoteDetail stockTransferNoteDetail) throws SystemException
    {
        if (stockTransferNoteDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferNoteDetail(stockTransferNoteDetail);
    }


    @Override
    public StockTransferNoteDetail fetchStockTransferNoteDetail(long stockTransferNoteDetailIndex)
    {
        StockTransferNoteDetail stockTransferNoteDetail = super.fetchStockTransferNoteDetail(stockTransferNoteDetailIndex);
        if (stockTransferNoteDetail != null && stockTransferNoteDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return stockTransferNoteDetail;
    }


    @Override
    public StockTransferNoteDetail getStockTransferNoteDetail(long stockTransferNoteDetailIndex) throws PortalException
    {
        StockTransferNoteDetail stockTransferNoteDetail = super.getStockTransferNoteDetail(stockTransferNoteDetailIndex);
        if (stockTransferNoteDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return stockTransferNoteDetail;
    }


    @Override
    public StockTransferNoteDetail updateStockTransferNoteDetail(StockTransferNoteDetail stockTransferNoteDetail)
    {
        if (stockTransferNoteDetail.getCompanyId() == 0)
        {
            stockTransferNoteDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (stockTransferNoteDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateStockTransferNoteDetail(stockTransferNoteDetail);
    }


    // List and Count methods
    @Override
    public List<StockTransferNoteDetail> getStockTransferNoteDetails(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getStockTransferNoteDetailsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Action Dynamic Query methods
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
        if (persistedModel instanceof StockTransferNoteDetail)
        {
            StockTransferNoteDetail stockTransferNoteDetail = (StockTransferNoteDetail) persistedModel;
            if (stockTransferNoteDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof StockTransferNoteDetail)
        {
            ((StockTransferNoteDetail) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}