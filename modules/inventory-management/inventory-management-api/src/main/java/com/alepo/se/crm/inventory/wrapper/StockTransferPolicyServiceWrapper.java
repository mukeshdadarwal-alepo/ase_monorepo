package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalService;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceWrapper;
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
public class StockTransferPolicyServiceWrapper extends StockTransferPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(StockTransferPolicyServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "StockTransferPolicy entity does not belong to the current company";


    public StockTransferPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(StockTransferPolicyLocalService stockTransferPolicyLocalService)
    {
        setWrappedService(stockTransferPolicyLocalService);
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
    public StockTransferPolicy addStockTransferPolicy(StockTransferPolicy stockTransferPolicy) throws SystemException
    {
        stockTransferPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addStockTransferPolicy(stockTransferPolicy);
    }


    @Override
    public StockTransferPolicy createStockTransferPolicy(long policyIndex)
    {
        StockTransferPolicy policy = super.createStockTransferPolicy(policyIndex);
        policy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return policy;
    }


    @Override
    public StockTransferPolicy deleteStockTransferPolicy(long policyIndex) throws PortalException
    {
        StockTransferPolicy policy = super.getStockTransferPolicy(policyIndex);
        if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferPolicy(policyIndex);
    }


    @Override
    public StockTransferPolicy deleteStockTransferPolicy(StockTransferPolicy stockTransferPolicy)
    {
        if (stockTransferPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteStockTransferPolicy(stockTransferPolicy);
    }


    @Override
    public StockTransferPolicy fetchStockTransferPolicy(long policyIndex)
    {
        StockTransferPolicy policy = super.fetchStockTransferPolicy(policyIndex);
        if (policy != null && policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return policy;
    }


    @Override
    public StockTransferPolicy getStockTransferPolicy(long policyIndex) throws PortalException
    {
        StockTransferPolicy policy = super.getStockTransferPolicy(policyIndex);
        if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return policy;
    }


    @Override
    public StockTransferPolicy updateStockTransferPolicy(StockTransferPolicy stockTransferPolicy)
    {
        if (stockTransferPolicy.getCompanyId() == 0)
        {
            stockTransferPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (stockTransferPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateStockTransferPolicy(stockTransferPolicy);
    }


    // List and Count methods
    @Override
    public List<StockTransferPolicy> getStockTransferPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getStockTransferPoliciesCount()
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
        if (persistedModel instanceof StockTransferPolicy)
        {
            StockTransferPolicy policy = (StockTransferPolicy) persistedModel;
            if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof StockTransferPolicy)
        {
            ((StockTransferPolicy) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}