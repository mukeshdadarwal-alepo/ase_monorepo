package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.service.StockTransferItemsLocalService;
import com.alepo.se.crm.inventory.service.StockTransferItemsLocalServiceWrapper;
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
public class StockTransferItemsServiceWrapper extends StockTransferItemsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(StockTransferItemsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "StockTransferItems entity does not belong to the current company";


    public StockTransferItemsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(StockTransferItemsLocalService stockTransferItemsLocalService)
    {
        setWrappedService(stockTransferItemsLocalService);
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
    public StockTransferItems addStockTransferItems(StockTransferItems stockTransferItems) throws SystemException
    {
        stockTransferItems.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addStockTransferItems(stockTransferItems);
    }


    @Override
    public StockTransferItems createStockTransferItems(long transferItemIndex)
    {
        StockTransferItems stockTransferItems = super.createStockTransferItems(transferItemIndex);
        stockTransferItems.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferItems;
    }


    @Override
    public StockTransferItems deleteStockTransferItems(long transferItemIndex) throws PortalException
    {
        StockTransferItems stockTransferItems = fetchStockTransferItems(transferItemIndex);
        if (stockTransferItems == null)
        {
            throw new PortalException("StockTransferItems with index " + transferItemIndex + " does not exist");
        }
        if (stockTransferItems.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferItems(transferItemIndex);
    }


    @Override
    public StockTransferItems deleteStockTransferItems(StockTransferItems stockTransferItems)
    {
        if (stockTransferItems.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferItems(stockTransferItems);
    }


    @Override
    public StockTransferItems fetchStockTransferItems(long transferItemIndex)
    {
        StockTransferItems stockTransferItems = super.fetchStockTransferItems(transferItemIndex);
        if (stockTransferItems != null && stockTransferItems.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return stockTransferItems;
    }


    @Override
    public StockTransferItems getStockTransferItems(long transferItemIndex) throws PortalException
    {
        StockTransferItems stockTransferItems = super.getStockTransferItems(transferItemIndex);
        if (stockTransferItems.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return stockTransferItems;
    }


    @Override
    public StockTransferItems updateStockTransferItems(StockTransferItems stockTransferItems)
    {
        if (stockTransferItems.getCompanyId() == 0)
        {
            stockTransferItems.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (stockTransferItems.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateStockTransferItems(stockTransferItems);
    }


    // List and Count methods
    @Override
    public List<StockTransferItems> getStockTransferItemses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getStockTransferItemsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof StockTransferItems)
        {
            StockTransferItems stockTransferItems = (StockTransferItems) persistedModel;
            if (stockTransferItems.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof StockTransferItems)
        {
            ((StockTransferItems) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    // Custom methods from LocalServiceImpl
    @Override
    public List<StockTransferItems> getByTransferNoteIndex(long noteIndex) throws SystemException
    {
        // No need to add company ID restriction as it's already handled in the
        // persistence layer
        return super.getByTransferNoteIndex(noteIndex);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}