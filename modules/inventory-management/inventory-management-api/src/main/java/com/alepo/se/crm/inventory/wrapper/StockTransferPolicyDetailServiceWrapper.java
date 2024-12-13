package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalService;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalServiceWrapper;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;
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
public class StockTransferPolicyDetailServiceWrapper extends StockTransferPolicyDetailLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(StockTransferPolicyDetailServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "StockTransferPolicyDetail does not belong to the current company";


    public StockTransferPolicyDetailServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(StockTransferPolicyDetailLocalService stockTransferPolicyDetailLocalService)
    {
        setWrappedService(stockTransferPolicyDetailLocalService);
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
    public StockTransferPolicyDetail addStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        stockTransferPolicyDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addStockTransferPolicyDetail(stockTransferPolicyDetail);
    }


    @Override
    public StockTransferPolicyDetail createStockTransferPolicyDetail(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        StockTransferPolicyDetail detail = super.createStockTransferPolicyDetail(stockTransferPolicyDetailPK);
        detail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return detail;
    }


    @Override
    public StockTransferPolicyDetail fetchStockTransferPolicyDetail(StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        StockTransferPolicyDetail detail = super.fetchStockTransferPolicyDetail(stockTransferPolicyDetailPK);
        if (detail != null && detail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return detail;
    }


    @Override
    public StockTransferPolicyDetail getStockTransferPolicyDetail(StockTransferPolicyDetailPK stockTransferPolicyDetailPK) throws PortalException
    {
        StockTransferPolicyDetail detail = super.getStockTransferPolicyDetail(stockTransferPolicyDetailPK);
        if (detail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return detail;
    }


    @Override
    public StockTransferPolicyDetail updateStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        if (stockTransferPolicyDetail.getCompanyId() == 0)
        {
            stockTransferPolicyDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (stockTransferPolicyDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateStockTransferPolicyDetail(stockTransferPolicyDetail);
    }


    @Override
    public List<StockTransferPolicyDetail> getStockTransferPolicyDetails(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getStockTransferPolicyDetailsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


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


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof StockTransferPolicyDetail)
        {
            StockTransferPolicyDetail detail = (StockTransferPolicyDetail) persistedModel;
            if (detail.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof StockTransferPolicyDetail)
        {
            ((StockTransferPolicyDetail) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}