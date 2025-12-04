package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.SalesReturn;
import com.alepo.se.crm.inventory.service.SalesReturnLocalService;
import com.alepo.se.crm.inventory.service.SalesReturnLocalServiceWrapper;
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
public class SalesReturnServiceWrapper extends SalesReturnLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SalesReturnServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SalesReturn entity does not belong to the current company";


    public SalesReturnServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SalesReturnLocalService salesReturnLocalService)
    {
        setWrappedService(salesReturnLocalService);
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
    public SalesReturn addSalesReturn(SalesReturn salesReturn) throws SystemException
    {
        salesReturn.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSalesReturn(salesReturn);
    }


    @Override
    public SalesReturn createSalesReturn(long returnIndex)
    {
        SalesReturn salesReturn = super.createSalesReturn(returnIndex);
        salesReturn.setCompanyId(CompanyThreadLocal.getCompanyId());
        return salesReturn;
    }


    @Override
    public SalesReturn deleteSalesReturn(long returnIndex) throws PortalException
    {
        SalesReturn salesReturn = fetchSalesReturn(returnIndex);
        if (salesReturn == null)
        {
            throw new PortalException("SalesReturn with index " + returnIndex + " does not exist");
        }
        if (salesReturn.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesReturn(returnIndex);
    }


    @Override
    public SalesReturn deleteSalesReturn(SalesReturn salesReturn) throws SystemException
    {
        if (salesReturn.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSalesReturn(salesReturn);
    }


    @Override
    public SalesReturn fetchSalesReturn(long returnIndex)
    {
        SalesReturn salesReturn = super.fetchSalesReturn(returnIndex);
        if (salesReturn != null && salesReturn.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SalesReturn belonging to different company");
            return null;
        }
        return salesReturn;
    }


    @Override
    public SalesReturn getSalesReturn(long returnIndex) throws PortalException
    {
        SalesReturn salesReturn = super.getSalesReturn(returnIndex);
        if (salesReturn.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return salesReturn;
    }


    @Override
    public SalesReturn updateSalesReturn(SalesReturn salesReturn)
    {
        if (salesReturn.getCompanyId() == 0)
        {
            salesReturn.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (salesReturn.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSalesReturn(salesReturn);
    }


    // List and Count methods
    @Override
    public List<SalesReturn> getSalesReturns(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSalesReturnsCount()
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SalesReturn)
        {
            SalesReturn salesReturn = (SalesReturn) persistedModel;
            if (salesReturn.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SalesReturn)
        {
            ((SalesReturn) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}