package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.service.StockTransferNotesLocalService;
import com.alepo.se.crm.inventory.service.StockTransferNotesLocalServiceWrapper;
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
public class StockTransferNotesServiceWrapper extends StockTransferNotesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(StockTransferNotesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "StockTransferNotes entity does not belong to the current company";


    public StockTransferNotesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(StockTransferNotesLocalService stockTransferNotesLocalService)
    {
        setWrappedService(stockTransferNotesLocalService);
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
    public StockTransferNotes addStockTransferNotes(StockTransferNotes stockTransferNotes) throws SystemException
    {
        stockTransferNotes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addStockTransferNotes(stockTransferNotes);
    }


    @Override
    public StockTransferNotes createStockTransferNotes(long noteIndex)
    {
        StockTransferNotes stockTransferNotes = super.createStockTransferNotes(noteIndex);
        stockTransferNotes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return stockTransferNotes;
    }


    @Override
    public StockTransferNotes deleteStockTransferNotes(long noteIndex) throws PortalException
    {
        StockTransferNotes stockTransferNotes = fetchStockTransferNotes(noteIndex);
        if (stockTransferNotes == null)
        {
            throw new PortalException("StockTransferNotes with noteIndex " + noteIndex + " does not exist");
        }
        if (stockTransferNotes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferNotes(noteIndex);
    }


    @Override
    public StockTransferNotes deleteStockTransferNotes(StockTransferNotes stockTransferNotes) throws SystemException
    {
        if (stockTransferNotes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferNotes(stockTransferNotes);
    }


    @Override
    public StockTransferNotes fetchStockTransferNotes(long noteIndex)
    {
        StockTransferNotes stockTransferNotes = super.fetchStockTransferNotes(noteIndex);
        if (stockTransferNotes != null && stockTransferNotes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch StockTransferNotes belonging to different company");
            return null;
        }
        return stockTransferNotes;
    }


    @Override
    public StockTransferNotes getStockTransferNotes(long noteIndex) throws PortalException
    {
        StockTransferNotes stockTransferNotes = super.getStockTransferNotes(noteIndex);
        if (stockTransferNotes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return stockTransferNotes;
    }


    @Override
    public List<StockTransferNotes> getStockTransferNoteses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getStockTransferNotesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public StockTransferNotes updateStockTransferNotes(StockTransferNotes stockTransferNotes)
    {
        if (stockTransferNotes.getCompanyId() == 0)
        {
            stockTransferNotes.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (stockTransferNotes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateStockTransferNotes(stockTransferNotes);
    }


    // Custom method from LocalServiceImpl
    @Override
    public List<StockTransferNotes> getAffiliateStocks(String affiliateName) throws SystemException
    {
        // Using the existing implementation which already handles company ID
        return super.getAffiliateStocks(affiliateName);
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof StockTransferNotes)
        {
            StockTransferNotes stockTransferNotes = (StockTransferNotes) persistedModel;
            if (stockTransferNotes.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof StockTransferNotes)
        {
            ((StockTransferNotes) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}